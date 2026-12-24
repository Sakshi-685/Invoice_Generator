package com.invoicegenerator.service;

import com.invoicegenerator.dto.InvoiceItemRequest;
import com.invoicegenerator.dto.InvoiceRequest;
import com.invoicegenerator.dto.InvoiceResponse;
import com.invoicegenerator.entity.Invoice;
import com.invoicegenerator.entity.InvoiceItem;
import com.invoicegenerator.entity.User;
import com.invoicegenerator.repository.InvoiceRepository;
import com.invoicegenerator.repository.UserRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final UserRepository userRepository;

    public InvoiceService(InvoiceRepository invoiceRepository, UserRepository userRepository) {
        this.invoiceRepository = invoiceRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<InvoiceResponse> list(Long userId) {
        return invoiceRepository.findAllByUserIdOrderByUpdatedAtDesc(userId).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public InvoiceResponse get(Long id, Long userId) { return toResponse(findOwned(id, userId)); }

    public InvoiceResponse create(InvoiceRequest request, Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        Invoice invoice = new Invoice();
        invoice.setUser(user);
        apply(invoice, request);
        return toResponse(invoiceRepository.save(invoice));
    }

    public InvoiceResponse update(Long id, InvoiceRequest request, Long userId) {
        Invoice invoice = findOwned(id, userId);
        apply(invoice, request);
        return toResponse(invoice);
    }

    public void delete(Long id, Long userId) { invoiceRepository.delete(findOwned(id, userId)); }

    private Invoice findOwned(Long id, Long userId) {
        return invoiceRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Invoice not found."));
    }

    private void apply(Invoice invoice, InvoiceRequest request) {
        invoice.setCompanyName(request.companyName().trim());
        invoice.setCompanyAddress(trimToNull(request.companyAddress()));
        invoice.setCustomerName(request.customerName().trim());
        invoice.setCustomerAddress(trimToNull(request.customerAddress()));
        invoice.setInvoiceNumber(request.invoiceNumber().trim());
        invoice.setInvoiceDate(request.invoiceDate());
        invoice.replaceItems(request.items().stream().map(this::toItem).toList());
    }

    private InvoiceItem toItem(InvoiceItemRequest request) {
        InvoiceItem item = new InvoiceItem();
        item.setItemName(request.itemName().trim());
        item.setItemDescription(trimToNull(request.itemDescription()));
        item.setQuantity(request.quantity());
        item.setPrice(request.price().setScale(2, RoundingMode.HALF_UP));
        return item;
    }

    private InvoiceResponse toResponse(Invoice invoice) {
        List<InvoiceResponse.Item> items = invoice.getItems().stream().map(item -> {
            BigDecimal total = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())).setScale(2, RoundingMode.HALF_UP);
            return new InvoiceResponse.Item(item.getItemName(), item.getItemDescription(), item.getQuantity(), item.getPrice(), total);
        }).toList();
        BigDecimal total = items.stream().map(InvoiceResponse.Item::total).reduce(BigDecimal.ZERO, BigDecimal::add);
        return new InvoiceResponse(invoice.getId(), invoice.getCompanyName(), invoice.getCompanyAddress(), invoice.getCustomerName(), invoice.getCustomerAddress(), invoice.getInvoiceNumber(), invoice.getInvoiceDate(), items, total);
    }

    private String trimToNull(String value) { return value == null || value.isBlank() ? null : value.trim(); }
}

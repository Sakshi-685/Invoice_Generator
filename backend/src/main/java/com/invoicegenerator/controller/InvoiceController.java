package com.invoicegenerator.controller;

import com.invoicegenerator.dto.InvoiceRequest;
import com.invoicegenerator.dto.InvoiceResponse;
import com.invoicegenerator.security.UserPrincipal;
import com.invoicegenerator.service.InvoiceService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {
    private final InvoiceService invoiceService;
    public InvoiceController(InvoiceService invoiceService) { this.invoiceService = invoiceService; }
    @GetMapping public List<InvoiceResponse> list(@AuthenticationPrincipal UserPrincipal user) { return invoiceService.list(user.getId()); }
    @GetMapping("/{id}") public InvoiceResponse get(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal user) { return invoiceService.get(id, user.getId()); }
    @PostMapping public ResponseEntity<InvoiceResponse> create(@Valid @RequestBody InvoiceRequest request, @AuthenticationPrincipal UserPrincipal user) { return ResponseEntity.status(HttpStatus.CREATED).body(invoiceService.create(request, user.getId())); }
    @PutMapping("/{id}") public InvoiceResponse update(@PathVariable Long id, @Valid @RequestBody InvoiceRequest request, @AuthenticationPrincipal UserPrincipal user) { return invoiceService.update(id, request, user.getId()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id, @AuthenticationPrincipal UserPrincipal user) { invoiceService.delete(id, user.getId()); return ResponseEntity.noContent().build(); }
}

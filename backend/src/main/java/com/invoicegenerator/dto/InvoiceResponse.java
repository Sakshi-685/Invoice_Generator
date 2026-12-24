package com.invoicegenerator.dto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
public record InvoiceResponse(Long id, String companyName, String companyAddress, String customerName, String customerAddress, String invoiceNumber, LocalDate invoiceDate, List<Item> items, BigDecimal total) {
    public record Item(String itemName, String itemDescription, Integer quantity, BigDecimal price, BigDecimal total) {}
}

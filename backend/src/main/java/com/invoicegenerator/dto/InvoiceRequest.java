package com.invoicegenerator.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;
public record InvoiceRequest(@NotBlank @Size(max = 100) String companyName, @Size(max = 500) String companyAddress, @NotBlank @Size(max = 100) String customerName, @Size(max = 500) String customerAddress, @NotBlank @Size(max = 100) String invoiceNumber, @NotNull LocalDate invoiceDate, @NotEmpty List<@Valid InvoiceItemRequest> items) {}

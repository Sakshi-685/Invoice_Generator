package com.invoicegenerator.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoices")
public class Invoice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100) private String companyName;
    @Column(length = 500) private String companyAddress;
    @Column(nullable = false, length = 100) private String customerName;
    @Column(length = 500) private String customerAddress;
    @Column(nullable = false, length = 100) private String invoiceNumber;
    @Column(nullable = false) private LocalDate invoiceDate;
    @Column(nullable = false, updatable = false) private LocalDateTime createdAt;
    @Column(nullable = false) private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceItem> items = new ArrayList<>();

    @jakarta.persistence.PrePersist void onCreate() { createdAt = updatedAt = LocalDateTime.now(); }
    @jakarta.persistence.PreUpdate void onUpdate() { updatedAt = LocalDateTime.now(); }
    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String value) { companyName = value; }
    public String getCompanyAddress() { return companyAddress; }
    public void setCompanyAddress(String value) { companyAddress = value; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String value) { customerName = value; }
    public String getCustomerAddress() { return customerAddress; }
    public void setCustomerAddress(String value) { customerAddress = value; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String value) { invoiceNumber = value; }
    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate value) { invoiceDate = value; }
    public List<InvoiceItem> getItems() { return items; }
    public void replaceItems(List<InvoiceItem> values) { items.clear(); values.forEach(item -> { item.setInvoice(this); items.add(item); }); }
}

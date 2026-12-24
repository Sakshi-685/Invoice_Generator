package com.invoicegenerator.repository;

import com.invoicegenerator.entity.Invoice;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findAllByUserIdOrderByUpdatedAtDesc(Long userId);
    Optional<Invoice> findByIdAndUserId(Long id, Long userId);
}

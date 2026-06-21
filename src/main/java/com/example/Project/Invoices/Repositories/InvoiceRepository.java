package com.example.Project.Invoices.Repositories;

import com.example.Project.Invoices.Entities.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice,Long> {
}

package com.example.TranThinh.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TranThinh.entities.Invoice;

@Repository
public interface IInvoiceRepository extends JpaRepository<Invoice, Long> {
}
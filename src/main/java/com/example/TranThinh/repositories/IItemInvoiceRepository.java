package com.example.TranThinh.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TranThinh.entities.ItemInvoice;

@Repository
public interface IItemInvoiceRepository extends
        JpaRepository<ItemInvoice, Long> {
}

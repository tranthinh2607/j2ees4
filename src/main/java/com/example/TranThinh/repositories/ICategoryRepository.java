package com.example.TranThinh.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TranThinh.entities.Category;

@Repository
public interface ICategoryRepository extends
        JpaRepository<Category, Long> {
}

package com.musahalilecer.financeservice.repository;

import com.musahalilecer.financeservice.model.FinanceProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinanceProductRepository extends JpaRepository<FinanceProduct, Long> {
}

package com.marcioviniciuss.springcurso.repositories;

import com.marcioviniciuss.springcurso.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}

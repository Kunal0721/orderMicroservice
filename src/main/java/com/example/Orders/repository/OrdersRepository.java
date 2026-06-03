package com.example.Orders.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Orders.entity.Orders;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {

}

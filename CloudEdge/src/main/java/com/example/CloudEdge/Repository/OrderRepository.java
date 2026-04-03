package com.example.CloudEdge.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CloudEdge.OrderEntity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{

}

package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderRequestDto;
import com.example.ecommerce.model.Order;

import java.util.List;

public interface OrderService {

    Order saveOrder(OrderRequestDto orderRequestDto);

    List<Order> getAllOrders();

    Order getOrderById(int id);

    Order updateOrder(int id, Order updatedOrder);

    String deleteOrder(int id);
}
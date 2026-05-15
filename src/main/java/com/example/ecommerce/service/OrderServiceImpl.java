package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderRequestDto;
import com.example.ecommerce.enums.OrderStatus;
import com.example.ecommerce.exception.OrderAlreadyExistsException;
import com.example.ecommerce.exception.OrderNotFoundException;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;

    // Constructor Injection
    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Create Order

    @Override
    public Order saveOrder(OrderRequestDto orderRequestDto) {

        Order order = new Order();

        String generatedOrderId = "ORD-" +
                LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        order.setOrderId(generatedOrderId);
        order.setStatus(OrderStatus.PLACED);
        order.setOrderedDate(LocalDateTime.now());
        order.setAmount(orderRequestDto.getAmount());


        return orderRepository.save(order);
    }
    // Get All Orders

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order By Id

    @Override
    public Order getOrderById(int id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id : " + id));
    }

    // Update Order

    @Override
    public Order updateOrder(int id, Order updatedOrder) {

        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id : " + id));


        existingOrder.setAmount(updatedOrder.getAmount());
        existingOrder.setStatus(updatedOrder.getStatus());
        existingOrder.setPayment(updatedOrder.getPayment());

        return orderRepository.save(existingOrder);
    }

    // Delete Order

    @Override
    public String deleteOrder(int id) {

        if (!orderRepository.existsById(id)) {

            throw new OrderNotFoundException("Order not found with id : " + id);
        }

        orderRepository.deleteById(id);

        return "Order Deleted Successfully";
    }
}
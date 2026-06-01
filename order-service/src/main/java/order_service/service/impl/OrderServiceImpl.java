package order_service.service.impl;

import lombok.RequiredArgsConstructor;
import order_service.dto.request.OrderRequestDTO;
import order_service.dto.response.OrderResponseDTO;
import order_service.dto.response.UserResponseDTO;
import order_service.entity.Order;
import order_service.enums.OrderStatus;
import order_service.exception.ResourceNotFoundException;
import order_service.feign.UserServiceClient;
import order_service.mapper.OrderMapper;
import order_service.repository.OrderRepository;
import order_service.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserServiceClient userServiceClient;
    @Override
    public OrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO) {

        UserResponseDTO user = userServiceClient.getByUserId(orderRequestDTO.getUserId());

        Order order = OrderMapper.toEntity(orderRequestDTO);

        Order savedOrder = orderRepository.save(order);

        return OrderMapper.toResponseDTO(savedOrder);
    }

    @Override
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(OrderMapper::toResponseDTO)
                .toList();
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id : " + id
                        )
                );

        return OrderMapper.toResponseDTO(order);
    }

    @Override
    public List<OrderResponseDTO> getOrderByUserId(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(OrderMapper::toResponseDTO)
                .toList();
    }

    @Override
    public OrderResponseDTO updateOrder(Long id, OrderRequestDTO orderRequestDTO) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id : " + id
                        )
                );

        existingOrder.setUserId(orderRequestDTO.getUserId());
        existingOrder.setProductName(orderRequestDTO.getProductName());
        existingOrder.setQuantity(orderRequestDTO.getQuantity());
        existingOrder.setPrice(orderRequestDTO.getPrice());
        existingOrder.setOrderStatus(OrderStatus.CONFIRMED);

        Order updatedOrder = orderRepository.save(existingOrder);

        return OrderMapper.toResponseDTO(updatedOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id : " + id
                        )
                );

        orderRepository.delete(order);
    }
}

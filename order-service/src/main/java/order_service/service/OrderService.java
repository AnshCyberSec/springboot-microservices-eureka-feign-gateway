package order_service.service;

import order_service.dto.request.OrderRequestDTO;
import order_service.dto.response.OrderResponseDTO;

import java.util.List;

public interface OrderService {
    OrderResponseDTO createOrder(OrderRequestDTO orderRequestDTO);

    List<OrderResponseDTO> getAllOrders();

    OrderResponseDTO getOrderById(Long id);

    List<OrderResponseDTO> getOrderByUserId(Long userId);

    OrderResponseDTO updateOrder(Long id,OrderRequestDTO orderRequestDTO);

    void deleteOrder(Long id);
}

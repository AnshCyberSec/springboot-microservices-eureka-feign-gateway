package order_service.mapper;

import order_service.dto.request.OrderRequestDTO;
import order_service.dto.response.OrderResponseDTO;
import order_service.entity.Order;
import order_service.enums.OrderStatus;

public class OrderMapper {

    public static Order toEntity(OrderRequestDTO orderRequestDTO){
        return Order.builder()
                .userId(orderRequestDTO.getUserId())
                .productName(orderRequestDTO.getProductName())
                .quantity(orderRequestDTO.getQuantity())
                .price(orderRequestDTO.getPrice())
                .orderStatus(OrderStatus.PLACED)
                .build();
    }


    public static OrderResponseDTO toResponseDTO(Order order){
        return OrderResponseDTO.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .price(order.getPrice())
                .orderStatus(order.getOrderStatus().name())
                .build();
    }
}

package order_service.dto.response;

import lombok.*;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {
    private Long id;

    private Long userId;

    private String productName;

    private Integer quantity;

    private Double price;

    private String orderStatus;
}

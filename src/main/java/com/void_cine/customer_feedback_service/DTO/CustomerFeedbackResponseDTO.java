package com.void_cine.customer_feedback_service.DTO;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerFeedbackResponseDTO {
    private Long id;
    private String customerName;
    private String email;
    private String comments;
    private Integer rating;
    private String status;
    private Long lostItemReferenceId;
    private LocalDateTime createdAt;
}

package com.void_cine.customer_feedback_service.Model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "customer_feedbacks")

public class CustomerFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(nullable = false)
    private String email;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String comments;

    @Column(nullable = false)
    private Integer rating; 

    @Column(nullable = false)
    private String status; // PENDIENTE, REVISADO, PROCESANDO_HALLAZGO

    @Column(name = "lost_item_reference_id")
    private Long lostItemReferenceId; 

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}

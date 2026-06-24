package com.void_cine.customer_feedback_service.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.void_cine.customer_feedback_service.DTO.CustomerFeedbackDTO;
import com.void_cine.customer_feedback_service.Model.CustomerFeedback;
import com.void_cine.customer_feedback_service.Repository.CustomerFeedbackRepository;

@Service
public class CustomerFeedbackService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerFeedbackService.class);

    private final CustomerFeedbackRepository repository;
    private final WebClient webClient;

    public CustomerFeedbackService(CustomerFeedbackRepository repository, WebClient webClient) {
        this.repository = repository;
        this.webClient = webClient;
    }

    private boolean verificarHallazgosActivos() {
        logger.info("Conectando de forma síncrona con Lost_Found_Item_Service via WebClient...");
        try {
            Object[] items = webClient.get()
                    .uri("/api/lost-items")
                    .retrieve()
                    .bodyToMono(Object[].class)
                    .block();
            
            logger.info("Conexión con Lost_Found_Item_Service exitosa.");
            return items != null && items.length > 0;
            
        } catch (WebClientResponseException.NotFound e) {
            logger.error("El recurso /api/lost-items no fue localizado en el servicio remoto.");
            return false;
        } catch (Exception e) {
            logger.error("Error al conectar con Lost_Found_Item_Service: {}", e.getMessage());
            throw new RuntimeException("Servicio de objetos perdidos no disponible de momento.");
        }
    }

    public CustomerFeedback create(CustomerFeedbackDTO dto) {
        logger.info("Procesando negocio para el cliente: {}", dto.getCustomerName());

        CustomerFeedback feedback = new CustomerFeedback();
        feedback.setCustomerName(dto.getCustomerName());
        feedback.setEmail(dto.getEmail());
        feedback.setComments(dto.getComments());
        feedback.setRating(dto.getRating());
        feedback.setStatus("PENDIENTE");
        feedback.setCreatedAt(LocalDateTime.now());

        if (dto.getRating() <= 2 && (dto.getComments().toLowerCase().contains("perdi") || dto.getComments().toLowerCase().contains("objeto"))) {
            logger.warn("Mala experiencia detectada. Consultando al módulo compañero...");
            if (verificarHallazgosActivos()) {
                feedback.setStatus("PROCESANDO_HALLAZGO");
                feedback.setLostItemReferenceId(1L); // Vinculación simulada
                logger.info("Estado actualizado a PROCESANDO_HALLAZGO.");
            }
        }

        return repository.save(feedback);
    }

    public List<CustomerFeedback> listarTodos() {
        return repository.findAll();
    }

    public Optional<CustomerFeedback> buscarPorId(Long id) {
        return repository.findById(id);
    }
}
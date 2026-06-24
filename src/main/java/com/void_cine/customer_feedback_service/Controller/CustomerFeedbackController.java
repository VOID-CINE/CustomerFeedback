package com.void_cine.customer_feedback_service.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.void_cine.customer_feedback_service.DTO.CustomerFeedbackDTO;
import com.void_cine.customer_feedback_service.Model.CustomerFeedback;
import com.void_cine.customer_feedback_service.Service.CustomerFeedbackService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/api/customer-feedbacks")
@Tag(name = "Customer Feedback API", description = "Módulo de gestión de reclamos, sugerencias y calificaciones acoplado a objetos perdidos")
public class CustomerFeedbackController {

    private static final Logger logger = LoggerFactory.getLogger(CustomerFeedbackController.class);
    
    private final CustomerFeedbackService service;

    public CustomerFeedbackController(CustomerFeedbackService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todas las sugerencias y reclamos", description = "Retorna la colección completa de opiniones registradas por los clientes")
    @ResponseBody // Permite enviar la lista directa simulando el comportamiento de tu LostItemController
    public List<CustomerFeedback> obtenerTodos() {
        logger.info("Petición HTTP GET recibida para listar todas las opiniones.");
        List<CustomerFeedback> lista = service.listarTodos();
        logger.info("Respuesta enviada con {} registros encontrados.", lista.size());
        return lista;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una opinión por ID")
    @ApiResponse(responseCode = "200", description = "Opinión encontrada exitosamente")
    @ApiResponse(responseCode = "404", description = "El ID del feedback no existe")
    public ResponseEntity<CustomerFeedback> obtenerPorId(@PathVariable Long id) {
        logger.info("Petición HTTP GET recibida para buscar la opinión con ID: {}", id);
        return service.buscarPorId(id)
                .map(feedback -> {
                    logger.info("Opinión encontrada exitosamente para el ID: {}", id);
                    return ResponseEntity.ok(feedback);
                })
                .orElseGet(() -> {
                    logger.error("No se encontró ningún registro para el ID: {}", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    @Operation(summary = "Registrar una sugerencia o reclamo", description = "Recibe los datos y analiza mediante WebClient si aplica vinculación con Objetos Perdidos")
    @ApiResponse(responseCode = "201", description = "Opinión registrada de forma exitosa")
    public ResponseEntity<CustomerFeedback> crear(@Valid @RequestBody CustomerFeedbackDTO dto) {
        logger.info("Petición HTTP POST recibida para registrar feedback del cliente: {}", dto.getCustomerName());
        CustomerFeedback nuevoFeedback = service.create(dto);
        logger.info("Respuesta HTTP 201 Created enviada para el cliente: {}", dto.getCustomerName());
        return new ResponseEntity<>(nuevoFeedback, HttpStatus.CREATED);
    }
}

package com.void_cine.customer_feedback_service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.reactive.function.client.WebClient;
import com.void_cine.customer_feedback_service.Model.CustomerFeedback;
import com.void_cine.customer_feedback_service.Repository.CustomerFeedbackRepository;
import com.void_cine.customer_feedback_service.Service.CustomerFeedbackService;

@SpringBootTest
class CustomerFeedbackServiceApplicationTests {

    @Mock
    private CustomerFeedbackRepository customerFeedbackRepository;

    @Mock
    private WebClient webClient;

    @InjectMocks
    private CustomerFeedbackService customerFeedbackService;

    @Test
    public void testListarTodos_DebeRetornarListaDeOpiniones() {
        CustomerFeedback feedback = new CustomerFeedback();
        feedback.setId(1L);
        feedback.setCustomerName("Diego");
        when(customerFeedbackRepository.findAll()).thenReturn(List.of(feedback));

        List<CustomerFeedback> resultado = customerFeedbackService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(customerFeedbackRepository, times(1)).findAll();
    }
}
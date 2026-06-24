package com.void_cine.customer_feedback_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.void_cine.customer_feedback_service.Model.CustomerFeedback;

@Repository
public interface CustomerFeedbackRepository  extends JpaRepository<CustomerFeedback, Long>{

}

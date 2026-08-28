package com.example.payment_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.payment_service.dto.PaymentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

     //@GetMapping("/{orderId}")
      //public String processPayment(@PathVariable Long orderId) 
     //{
    	
//    	  throws InterruptedException {
//
//    	        Thread.sleep(10000);// 10 sec waiting time
    	
    //	System.out.println("Payment Service called");

      //  return "Payment processed successfully for order: " + orderId;
    	@GetMapping("/{orderId}")
        public ResponseEntity<PaymentResponse> getPaymentByOrderId(@PathVariable("orderId") Long orderId) {
            PaymentResponse response = new PaymentResponse();
            response.setPaymentId(5001L);
            response.setOrderId(orderId);
            response.setAmount(55000.0);
            response.setStatus("SUCCESS");

            return ResponseEntity.ok(response);
 
}
   // }
}


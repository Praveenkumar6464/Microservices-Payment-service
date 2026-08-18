package com.example.payment_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @GetMapping("/{orderId}")
    public String processPayment(@PathVariable Long orderId) 
   {
    	
//    	  throws InterruptedException {
//
//    	        Thread.sleep(10000);// 10 sec waiting time
    	
    	System.out.println("Payment Service called");

        return "Payment processed successfully for order: " + orderId;
 
}
   // }
}


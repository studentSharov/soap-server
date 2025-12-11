package com.example.soapserver.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    
    @GetMapping("/")
    public String home() {
        return "SOAP Server is running!<br>" +
               "<a href='/ws/products.wsdl'>Product WSDL</a><br>" +
               "<a href='/ws/orders.wsdl'>Order WSDL</a>";
    }
    
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
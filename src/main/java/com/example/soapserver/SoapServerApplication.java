package com.example.soapserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoapServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoapServerApplication.class, args);
        System.out.println("SOAP Server started at: http://localhost:8080");
        System.out.println("Product WSDL: http://localhost:8080/ws/products.wsdl");
        System.out.println("Order WSDL: http://localhost:8080/ws/orders.wsdl");
    }
}
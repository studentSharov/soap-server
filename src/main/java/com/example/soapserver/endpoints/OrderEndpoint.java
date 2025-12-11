package com.example.soapserver.endpoints;

import com.example.soapserver.models.Order;
import com.example.soapserver.models.OrderStatus;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Endpoint
public class OrderEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/soapserver/orders";
    
    private List<Order> orders = new ArrayList<>();
    private AtomicInteger orderIdCounter = new AtomicInteger(1);
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    public OrderEndpoint() {
        // Initialize with sample data
        Order order1 = new Order();
        order1.setOrderId(orderIdCounter.getAndIncrement());
        order1.setProductId(1);
        order1.setQuantity(2);
        order1.setCustomerName("John Doe");
        order1.setOrderDate(LocalDateTime.now().minusDays(5));
        order1.setTotalAmount(1999.98);
        order1.setStatus(OrderStatus.COMPLETED);
        orders.add(order1);
        
        Order order2 = new Order();
        order2.setOrderId(orderIdCounter.getAndIncrement());
        order2.setProductId(3);
        order2.setQuantity(1);
        order2.setCustomerName("Jane Smith");
        order2.setOrderDate(LocalDateTime.now().minusDays(2));
        order2.setTotalAmount(15.99);
        order2.setStatus(OrderStatus.PROCESSING);
        orders.add(order2);
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createOrderRequest")
    @ResponsePayload
    public CreateOrderResponse createOrder(@RequestPayload CreateOrderRequest request) {
        CreateOrderResponse response = new CreateOrderResponse();
        
        Order order = new Order();
        order.setOrderId(orderIdCounter.getAndIncrement());
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setCustomerName(request.getCustomerName());
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(calculateTotal(request.getProductId(), request.getQuantity()));
        order.setStatus(OrderStatus.PENDING);
        
        orders.add(order);
        
        response.setOrderId(order.getOrderId());
        response.setSuccess(true);
        response.setMessage("Order created successfully");
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getOrderDetailsRequest")
    @ResponsePayload
    public GetOrderDetailsResponse getOrderDetails(@RequestPayload GetOrderDetailsRequest request) {
        GetOrderDetailsResponse response = new GetOrderDetailsResponse();
        
        Order foundOrder = orders.stream()
            .filter(o -> o.getOrderId() == request.getOrderId())
            .findFirst()
            .orElse(null);
            
        response.setOrder(foundOrder);
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateOrderStatusRequest")
    @ResponsePayload
    public UpdateOrderStatusResponse updateOrderStatus(@RequestPayload UpdateOrderStatusRequest request) {
        UpdateOrderStatusResponse response = new UpdateOrderStatusResponse();
        
        Order order = orders.stream()
            .filter(o -> o.getOrderId() == request.getOrderId())
            .findFirst()
            .orElse(null);
            
        if (order == null) {
            response.setSuccess(false);
            response.setMessage("Order not found");
        } else {
            order.setStatus(request.getStatus());
            response.setSuccess(true);
            response.setMessage("Order status updated successfully");
        }
        
        return response;
    }
    
    private double calculateTotal(int productId, int quantity) {
        double price = 0;
        switch (productId) {
            case 1: price = 999.99; break;
            case 2: price = 25.50; break;
            case 3: price = 15.99; break;
            case 4: price = 89.99; break;
            default: price = 10.00;
        }
        return price * quantity;
    }
    
    // Request/Response classes
    
    public static class CreateOrderRequest {
        private int productId;
        private int quantity;
        private String customerName;
        
        public int getProductId() {
            return productId;
        }
        
        public void setProductId(int productId) {
            this.productId = productId;
        }
        
        public int getQuantity() {
            return quantity;
        }
        
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
        
        public String getCustomerName() {
            return customerName;
        }
        
        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }
    }
    
    public static class CreateOrderResponse {
        private int orderId;
        private boolean success;
        private String message;
        
        public int getOrderId() {
            return orderId;
        }
        
        public void setOrderId(int orderId) {
            this.orderId = orderId;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public void setSuccess(boolean success) {
            this.success = success;
        }
        
        public String getMessage() {
            return message;
        }
        
        public void setMessage(String message) {
            this.message = message;
        }
    }
    
    public static class GetOrderDetailsRequest {
        private int orderId;
        
        public int getOrderId() {
            return orderId;
        }
        
        public void setOrderId(int orderId) {
            this.orderId = orderId;
        }
    }
    
    public static class GetOrderDetailsResponse {
        private Order order;
        
        public Order getOrder() {
            return order;
        }
        
        public void setOrder(Order order) {
            this.order = order;
        }
    }
    
    public static class UpdateOrderStatusRequest {
        private int orderId;
        private OrderStatus status;
        
        public int getOrderId() {
            return orderId;
        }
        
        public void setOrderId(int orderId) {
            this.orderId = orderId;
        }
        
        public OrderStatus getStatus() {
            return status;
        }
        
        public void setStatus(OrderStatus status) {
            this.status = status;
        }
    }
    
    public static class UpdateOrderStatusResponse {
        private boolean success;
        private String message;
        
        public boolean isSuccess() {
            return success;
        }
        
        public void setSuccess(boolean success) {
            this.success = success;
        }
        
        public String getMessage() {
            return message;
        }
        
        public void setMessage(String message) {
            this.message = message;
        }
    }
}
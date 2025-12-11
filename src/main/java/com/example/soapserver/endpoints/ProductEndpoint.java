package com.example.soapserver.endpoints;

import com.example.soapserver.models.Product;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import java.util.ArrayList;
import java.util.List;

@Endpoint
public class ProductEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/soapserver/products";
    
    private List<Product> products = new ArrayList<>();
    
    public ProductEndpoint() {
        products.add(new Product(1, "Laptop", 999.99, 10, "Electronics"));
        products.add(new Product(2, "Mouse", 25.50, 50, "Electronics"));
        products.add(new Product(3, "Book", 15.99, 100, "Books"));
        products.add(new Product(4, "Chair", 89.99, 20, "Furniture"));
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllProductsRequest")
    @ResponsePayload
    public GetAllProductsResponse getAllProducts(@RequestPayload GetAllProductsRequest request) {
        GetAllProductsResponse response = new GetAllProductsResponse();
        response.getProducts().addAll(products);
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getProductByIdRequest")
    @ResponsePayload
    public GetProductByIdResponse getProductById(@RequestPayload GetProductByIdRequest request) {
        GetProductByIdResponse response = new GetProductByIdResponse();
        
        Product foundProduct = products.stream()
            .filter(p -> p.getId() == request.getId())
            .findFirst()
            .orElse(null);
            
        response.setProduct(foundProduct);
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addProductRequest")
    @ResponsePayload
    public AddProductResponse addProduct(@RequestPayload AddProductRequest request) {
        AddProductResponse response = new AddProductResponse();
        
        Product newProduct = request.getProduct();
        boolean exists = products.stream()
            .anyMatch(p -> p.getId() == newProduct.getId());
            
        if (exists) {
            response.setSuccess(false);
            response.setMessage("Product with ID " + newProduct.getId() + " already exists");
        } else {
            products.add(newProduct);
            response.setSuccess(true);
            response.setMessage("Product added successfully");
        }
        
        return response;
    }
    
    // Request/Response classes
    public static class GetAllProductsRequest {}
    
    public static class GetAllProductsResponse {
        private List<Product> products = new ArrayList<>();
        
        public List<Product> getProducts() {
            return products;
        }
        
        public void setProducts(List<Product> products) {
            this.products = products;
        }
    }
    
    public static class GetProductByIdRequest {
        private int id;
        
        public int getId() {
            return id;
        }
        
        public void setId(int id) {
            this.id = id;
        }
    }
    
    public static class GetProductByIdResponse {
        private Product product;
        
        public Product getProduct() {
            return product;
        }
        
        public void setProduct(Product product) {
            this.product = product;
        }
    }
    
    public static class AddProductRequest {
        private Product product;
        
        public Product getProduct() {
            return product;
        }
        
        public void setProduct(Product product) {
            this.product = product;
        }
    }
    
    public static class AddProductResponse {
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
package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Order.OrderCreateDto;
import com.example.lab_3.DTO.Order.OrderResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.Order;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    private final Map<Long, Order> orders = new HashMap<>();
    private OrderResponseDto toDto(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setId(order.getId());
        dto.setProductName(order.getProductName());
        dto.setQuantity(order.getQuantity());
        dto.setStatus(order.getStatus());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getOrderByStatus(@RequestParam(value="status", required = false) String status) {
        return ResponseEntity.ok(orders.values().stream()
                .filter(t -> status == null || Objects.equals(t.getStatus().toLowerCase(), status.toLowerCase()))
                .map(this::toDto)
                .toList());
    }
    @PostMapping
    public ResponseEntity<OrderResponseDto> addOrder(@Valid @RequestBody OrderCreateDto dto) {
        Order order = new Order();
        order.setId(IdGenerator.nextId());
        order.setProductName(dto.getProductName());
        order.setQuantity(dto.getQuantity());
        order.setStatus(dto.getStatus());
        orders.put(order.getId(), order);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(order));
    }
    @DeleteMapping
    public ResponseEntity<OrderResponseDto> deleteOrderById(@RequestParam long id) {
        Order order = orders.get(id);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        orders.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(order));
    }
    @PutMapping
    public ResponseEntity<OrderResponseDto> updateOrder(@RequestParam long id, @RequestBody Map<String, Object> dto){
        Order order = orders.get(id);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        order.setStatus(dto.get("status").toString());
        return ResponseEntity.ok(toDto(order));
    }
}

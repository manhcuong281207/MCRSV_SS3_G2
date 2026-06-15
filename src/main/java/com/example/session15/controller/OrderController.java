package com.example.session15.controller;

import com.example.session15.model.dto.request.OrderStatusUpdateDTO;
import com.example.session15.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // STAFF + ADMIN
    @GetMapping
    public Object findAll() {
        return orderService.findAll();
    }

    // STAFF
    @PutMapping("/{id}/status")
    public Object updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody OrderStatusUpdateDTO req
    ) {
        return orderService.updateStatus(id, req.getStatus());
    }
}

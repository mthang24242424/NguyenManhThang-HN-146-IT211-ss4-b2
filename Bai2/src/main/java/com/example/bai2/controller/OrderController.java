package com.example.bai2.controller;

import com.example.bai2.model.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
POST

- Mục đích: Tạo mới một tài nguyên trong hệ thống, server sẽ tự sinh ID hoặc định danh.
- Idempotent: Không idempotent → gọi nhiều lần sẽ tạo nhiều bản ghi khác nhau.
- Khi nào dùng: Khi client gửi dữ liệu để tạo mới (ví dụ: tạo đơn hàng, tạo user).

PUT

- Mục đích: Cập nhật hoặc thay thế toàn bộ một tài nguyên đã tồn tại.
- Idempotent: Idempotent → gọi nhiều lần với cùng dữ liệu sẽ cho cùng một kết quả
(tài nguyên được ghi đè).
- Khi nào dùng: Khi client muốn cập nhật một tài nguyên đã có
(ví dụ: sửa thông tin đơn hàng với ID cụ thể).

* */

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @PostMapping
    public Order createOrder(@RequestBody Order o){
        Order order = new Order(
                o.getProductId(),
                o.getCustomerName(),
                o.getQuantity(),
                o.getProductId()
        );
        return order;
    }
}

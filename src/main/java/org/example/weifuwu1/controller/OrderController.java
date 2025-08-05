package org.example.weifuwu1.controller;

import org.example.weifuwu1.entity.Order;
import org.example.weifuwu1.mapper.OrderMapper;
import org.example.weifuwu1.vo.OrderVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private RestTemplate restTemplate;

    @PostConstruct
    public void initRestTemplate() {
        this.restTemplate = new RestTemplate();
    }

    @PostMapping("/ded")
    public ResponseEntity<String> deductProduct(@RequestBody OrderVO request) {
        // 1. 调用商品服务扣减库存
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    "http://localhost:8081/api/products/" + request.getProductId() + "/deduct/" + request.getQuantity(),
                    null, String.class
            );

            if (!response.getStatusCode().is2xxSuccessful()) {
                return ResponseEntity.status(500).body("库存扣减失败：" + response.getBody());
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("调用商品服务失败：" + e.getMessage());
        }
        return ResponseEntity.ok("库存扣减成功");
    }
    @PostMapping("/save")
    public ResponseEntity<String> createOrder(@RequestBody Order request) {
        // 2. 保存订单
        Order order = new Order();
        order.setProduct_name(request.getProduct_name());
        order.setId(request.getId());
        order.setOrder_name(request.getOrder_name());
        order.setQuantity(request.getQuantity());
        //order.setCreateTime(LocalDateTime.now());
        orderMapper.insert(order);
        return ResponseEntity.ok("订单创建成功，ID: " + order.getId());
    }


}

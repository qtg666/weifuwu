package org.example.weifuwu2.service;

import org.example.weifuwu2.entity.Product;
import org.example.weifuwu2.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;

    public Product getProductById(BigInteger id) {
        return productMapper.findById(id);
    }

    public boolean deductStock(BigInteger id, BigInteger quantity) {
        return productMapper.updateStock(id, quantity) > 0;
    }
}

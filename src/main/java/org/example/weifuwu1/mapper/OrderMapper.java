package org.example.weifuwu1.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.weifuwu1.entity.Order;

@Mapper
public interface OrderMapper {
    void insert(Order order);
}
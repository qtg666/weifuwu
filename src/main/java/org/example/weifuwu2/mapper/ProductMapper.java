package org.example.weifuwu2.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.weifuwu2.entity.Product;

import java.math.BigInteger;

@Mapper
public interface ProductMapper {
    Product findById(BigInteger id);
    int updateStock(@Param("id") BigInteger id, @Param("quantity") BigInteger quantity);
}

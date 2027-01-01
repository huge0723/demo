package com.example.demo.mapper.postgres;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PostgresTestMapper {

    @Select("SELECT 'POSTGRES CONNECTED'")
    String testConnection();
}
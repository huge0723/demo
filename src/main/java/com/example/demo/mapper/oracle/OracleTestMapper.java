package com.example.demo.mapper.oracle;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OracleTestMapper {

    @Select("SELECT 'ORACLE CONNECTED' FROM DUAL")
    String testConnection();
}
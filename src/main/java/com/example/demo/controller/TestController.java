package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.mapper.oracle.OracleTestMapper;
import com.example.demo.mapper.postgres.PostgresTestMapper;

@RequestMapping("/api/test")
@RestController
public class TestController {

    private final OracleTestMapper oracleMapper;
    private final PostgresTestMapper postgresMapper;

    public TestController(OracleTestMapper oracleMapper, PostgresTestMapper postgresMapper) {
        this.oracleMapper = oracleMapper;
        this.postgresMapper = postgresMapper;
    }

    @GetMapping("/oracle")
    public String oracleTest() {
        return oracleMapper.testConnection();
    }

    @GetMapping("/postgres")
    public String postgresTest() {
        return postgresMapper.testConnection();
    }

    @GetMapping("/all")
    public Map<String, String> allTest() {
        Map<String, String> result = new HashMap<>();

        result.put("oracle", oracleMapper.testConnection());
        result.put("postgres", postgresMapper.testConnection());

        return result;
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot!";
    }

    @GetMapping("/info")
    public String info() {
        return "Spring Boot API is working!";
    }
    
    
}
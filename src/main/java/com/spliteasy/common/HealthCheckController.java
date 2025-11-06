package com.spliteasy.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthCheckController {
    
    @Autowired
    private DataSource dataSource;
    
    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "OK");
        response.put("timestamp", LocalDateTime.now());
        response.put("message", "SplitEasy API is running!");
        response.put("version", "1.0.0");
        
        // 데이터베이스 연결 테스트
        try (Connection conn = dataSource.getConnection()) {
            response.put("database", "Connected to Aiven MySQL!");
            response.put("dbUrl", conn.getMetaData().getURL());
            response.put("dbConnection", "SUCCESS ✅");
        } catch (Exception e) {
            response.put("database", "Connection failed!");
            response.put("error", e.getMessage());
            response.put("dbConnection", "FAILED ❌");
        }
        
        return response;
    }
}
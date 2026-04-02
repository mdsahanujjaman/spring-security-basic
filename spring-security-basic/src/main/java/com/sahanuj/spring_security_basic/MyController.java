package com.sahanuj.spring_security_basic;

import org.springframework.web.bind.annotation.*;

@RestController
public class MyController {

    @GetMapping("/public")
    public String publicApi() {
        return """
                <html>
                <body style='text-align:center;font-family:Arial;background:#e0ffe0;padding:50px'>
                    <h1 style='color:green;'>Public API</h1>
                    <p>No authentication required ✅</p>
                    <a href='/'>Back to Home</a>
                </body>
                </html>
                """;
    }

    @GetMapping("/secure")
    public String secureApi() {
        return """
                <html>
                <body style='text-align:center;font-family:Arial;background:#ffe0e0;padding:50px'>
                    <h1 style='color:red;'>Secure API</h1>
                    <p>You are successfully authenticated 🔐</p>
                    <a href='/'>Back to Home</a>
                </body>
                </html>
                """;
    }
}
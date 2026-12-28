package com.josemanuelriu.pedidos;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;

@RestController
public class HolaController {

    @GetMapping("/hola")
    public Map<String, String> saludar() {
        return Map.of("mensaje", "Hola desde Spring Boot");
    }
}

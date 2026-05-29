package com.espe.academiasmart.controllers;

import com.espe.academiasmart.ai.PublicidadAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicidadController {

    private final PublicidadAIService publicidadAIService;

    public PublicidadController(PublicidadAIService publicidadAIService) {
        this.publicidadAIService = publicidadAIService;
    }

    @GetMapping("/api/edusmart/publicidad")
    public String obtenerPublicidad(
            @RequestParam String tema,
            @RequestParam String audiencia
    ) {
        return publicidadAIService.crearPublicidad(tema, audiencia);
    }
}

package com.adivina.adivina_la_palabra_back.controller;

import com.adivina.adivina_la_palabra_back.service.JuegoService;
import org.springframework.web.bind.annotation.CrossOrigin ;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.adivina.adivina_la_palabra_back.dto.PalabraRequest;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class JuegoController {

    private final JuegoService juegoService = new JuegoService();
    private static final String PALABRA_SECRETA = "REACT";

    @GetMapping("/api/juego/comprobar/{palabra}")
    public String comprobar(@PathVariable String palabra) {


        palabra = palabra.toUpperCase();

        if (palabra.equals(PALABRA_SECRETA)) {
            return "🎉 ¡Has acertado!";
        }

        StringBuilder resultado = new StringBuilder();

        for (char letra : palabra.toCharArray()) {
            if (PALABRA_SECRETA.indexOf(letra) >= 0) {
                resultado.append("🟢 ").append(letra).append(" está en la palabra<br>");
            } else {
                resultado.append("🔴 ").append(letra).append(" no está en la palabra<br>");
            }
        }

        return resultado.toString();
    }

    @PostMapping("/api/juego/comprobar")
    public String comprobarPost(@RequestBody PalabraRequest request) {

        String palabra = request.getPalabra().toUpperCase();

        if (palabra.equals(PALABRA_SECRETA)) {
            return "🎉 ¡Has acertado!";
        }else{
            return " ❌ Intentalo de nuevo " ;
        }

    }
}



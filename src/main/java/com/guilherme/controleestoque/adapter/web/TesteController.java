package com.guilherme.controleestoque.adapter.input.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TesteController {

    @GetMapping("/teste")
    public String testarAplicacao() {
        return "Controle de estoque funcionando!";
    }
}
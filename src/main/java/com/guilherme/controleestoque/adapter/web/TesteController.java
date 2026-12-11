package ControleDeEstoque.src.main.java.com.guilherme.controleestoque.adapter.web;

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

//adapter web, como uma requisição entra/trabalha
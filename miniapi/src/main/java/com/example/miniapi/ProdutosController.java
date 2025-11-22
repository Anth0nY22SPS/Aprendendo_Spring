package com.example.miniapi;

import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class ProdutosController {
    
    @GetMapping("/produtos")
    public String lerNome(){
        return "ola";
    }


}

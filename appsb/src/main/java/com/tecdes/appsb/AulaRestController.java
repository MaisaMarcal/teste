package com.tecdes.appsb;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;




@RestController // Retorna um conteudo de dados puros 
public class AulaRestController {
    @GetMapping("texto")
    public String retornaUmTexto(){
        return "Olá, este conteudo é um texto puro retornado pelo RestController.";

    }
    @GetMapping("/json")
    public Map<String, Object> retornaJson(){
        Map<String, Object> dados = new HashMap<>();
        dados.put("UserId","101");
        dados.put("UserName","João Silva");
        dados.put("UserAge", 25);
        return dados;


    }
}

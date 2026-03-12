package com.tecdes.appsb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller//retorna um conteudo HTML
public class AulaController {
    //Metodo de recepção da requisição
    @GetMapping("/")//localhost:8088/
  
    
    public String saudacao(){
        return "index.html";

    }

}
 
package com.example.Primeiro_projeto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class Wellcome {

    @GetMapping
    public String mensagem(){
        return "Seja bem vindo ao meu primeiro projeto Spring!";
    }

    @GetMapping("/aluno")
    public String aluno(){
        return "Seja bem vindo  aluno!";

    }
    @GetMapping("/dev")
    public String dev(){
        return "Seja bem vindo dev!";
    }

@GetMapping("/pessoal" )
    public String pessoal(){
        return "Seja bem vindo Gerson Miranda!";
    }


}

package com.adip.fido2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
    	System.out.println("------> ¡ENTRANDO A LA RUTA DE REGISTRO! <------");
        return "register";
    }
    
    @PostMapping("/webauthn/register/finish")
    @ResponseBody
    public String finishRegistration(@RequestBody String credentialJson) {
        // Por ahora, solo imprimimos en la consola de Eclipse para ver que llegó
        System.out.println("¡Datos de huella recibidos!: " + credentialJson);
        return "Servidor: He recibido los datos de tu dispositivo correctamente.";
    }
}

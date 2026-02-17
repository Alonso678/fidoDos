package com.adip.fido2.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import com.adip.fido2.model.Authenticator;

import com.adip.fido2.repository.AuthenticatorRepository;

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
    
    @Autowired
    private AuthenticatorRepository authenticatorRepository;

    @PostMapping("/webauthn/register/finish")
    @ResponseBody
    public String finishRegistration(@RequestBody Map<String, Object> data) {
        try {
            // 1. Extraer los datos del JSON recibido
            String credentialId = (String) data.get("id");
            @SuppressWarnings("unchecked")
			Map<String, Object> response = (Map<String, Object>) data.get("response");
            String attestationObject = (String) response.get("attestationObject");

            // 2. Crear el objeto para la DB
            Authenticator auth = new Authenticator();
            auth.setUsername("usuario@ejemplo.com"); // Aquí usarías el usuario real logueado
            auth.setCredentialId(credentialId);
            auth.setPublicKey(attestationObject); // En un flujo real, aquí se extrae la CBOR public key

            // 3. Guardar en PostgreSQL
            authenticatorRepository.save(auth);

            System.out.println("✅ ¡Huella guardada en la base de datos para: " + auth.getUsername());
            return "Éxito: Tu huella ha sido vinculada y guardada en la base de datos.";
            
        } catch (Exception e) {
            return "Error al procesar los datos: " + e.getMessage();
        }
    }
}

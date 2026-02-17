package com.adip.fido2.service;

import org.springframework.stereotype.Service;
import com.webauthn4j.data.client.challenge.DefaultChallenge;
import java.util.Base64;

@Service
public class Fido2Service {
    
    // Este método simula la creación del desafío que pide el navegador
    public String getRegistrationOptions() {
        // En una implementación real, esto vendría de la librería WebAuthn4j
        // Por ahora, devolvemos un desafío simple en Base64 para activar el sensor
        return Base64.getEncoder().encodeToString(new DefaultChallenge().getValue());
    }
}

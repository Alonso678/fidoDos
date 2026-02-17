package com.adip.fido2.model;

import javax.persistence.*;

@Entity
public class Authenticator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    
    @Column(columnDefinition = "TEXT")
    private String credentialId; // El ID que genera el lector

    @Column(columnDefinition = "TEXT")
    private String publicKey; // La llave para validar firmas futuras

    private Long signCount; // Contador de seguridad

    // Getters y Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getCredentialId() { return credentialId; }
    public void setCredentialId(String credentialId) { this.credentialId = credentialId; }
    public String getPublicKey() { return publicKey; }
    public void setPublicKey(String publicKey) { this.publicKey = publicKey; }
}

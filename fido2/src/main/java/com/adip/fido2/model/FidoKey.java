package com.adip.fido2.model;

import javax.persistence.*;

@Entity
@Table(name = "fido2_keys")
public class FidoKey {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private Usuario usuario;

	@Lob
	private byte[] credentialId;

	@Lob
	private byte[] publicKey;

	private long counter;

	// Getters y Setters
	public byte[] getCredentialId() {
		return credentialId;
	}

	public void setCredentialId(byte[] credentialId) {
		this.credentialId = credentialId;
	}

	public byte[] getPublicKey() {
		return publicKey;
	}

	public void setPublicKey(byte[] publicKey) {
		this.publicKey = publicKey;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public long getCounter() {
		return counter;
	}

	public void setCounter(long counter) {
		this.counter = counter;
	}

}

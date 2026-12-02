package com.fatec.conta_digital.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "accounts")
public class Account {

	@Id
	@Column(nullable = false, length = 11, updatable = false)
	private String cpf;

	@Column(nullable = false, length = 150)
	private String fullName;

	@Column(nullable = false, length = 254)
	private String email;

	protected Account() {
	}

	public Account(String cpf, String fullName, String email) {
		setCpf(cpf);
		setFullName(fullName);
		setEmail(email);
	}

	public String getCpf() {
		return cpf;
	}

	public String getFullName() {
		return fullName;
	}

	public String getEmail() {
		return email;
	}

	public void update(String fullName, String email) {
		setFullName(fullName);
		setEmail(email);
	}

	private void setCpf(String cpf) {
		this.cpf = requireText(cpf, "CPF");
		if (!this.cpf.matches("\\d{11}")) {
			throw new IllegalArgumentException("CPF deve conter 11 dígitos.");
		}
	}

	private void setFullName(String fullName) {
		this.fullName = requireText(fullName, "Nome completo");
		if (this.fullName.length() > 150) {
			throw new IllegalArgumentException("Nome completo deve ter no máximo 150 caracteres.");
		}
	}

	private void setEmail(String email) {
		this.email = requireText(email, "E-mail");
		if (this.email.length() > 254) {
			throw new IllegalArgumentException("E-mail deve ter no máximo 254 caracteres.");
		}
	}

	private static String requireText(String value, String fieldName) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " é obrigatório.");
		}
		return value.trim();
	}
}

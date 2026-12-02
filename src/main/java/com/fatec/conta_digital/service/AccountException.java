package com.fatec.conta_digital.service;

public class AccountException extends RuntimeException {

	public enum Type {
		INVALID_DATA,
		DUPLICATE_CPF,
		NOT_FOUND
	}

	private final Type type;

	public AccountException(Type type, String message) {
		super(message);
		this.type = type;
	}

	public Type getType() {
		return type;
	}
}

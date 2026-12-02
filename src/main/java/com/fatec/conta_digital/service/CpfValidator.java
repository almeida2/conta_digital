package com.fatec.conta_digital.service;

import java.util.regex.Pattern;

final class CpfValidator {

	private static final Pattern CPF_FORMAT = Pattern.compile(
			"(\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2})");

	private CpfValidator() {
	}

	static String normalize(String value) {
		if (value == null) {
			throw invalidCpf();
		}
		String cpf = value.trim();
		if (!CPF_FORMAT.matcher(cpf).matches()) {
			throw invalidCpf();
		}

		String digits = cpf.replaceAll("\\D", "");
		if (digits.chars().distinct().count() == 1
				|| calculateDigit(digits, 9) != Character.getNumericValue(digits.charAt(9))
				|| calculateDigit(digits, 10) != Character.getNumericValue(digits.charAt(10))) {
			throw invalidCpf();
		}
		return digits;
	}

	private static int calculateDigit(String cpf, int length) {
		int sum = 0;
		for (int index = 0; index < length; index++) {
			sum += Character.getNumericValue(cpf.charAt(index)) * (length + 1 - index);
		}
		int remainder = (sum * 10) % 11;
		return remainder == 10 ? 0 : remainder;
	}

	private static AccountException invalidCpf() {
		return new AccountException(AccountException.Type.INVALID_DATA, "CPF inválido.");
	}
}

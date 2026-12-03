package com.fatec.conta_digital.service;

import java.time.Instant;

public record ApiResponse<T>(
		int status,
		boolean success,
		String message,
		T data,
		Instant timestamp) {

	public static <T> ApiResponse<T> success(int status, String message, T data) {
		return new ApiResponse<>(status, true, message, data, Instant.now());
	}

	public static ApiResponse<Void> error(int status, String message) {
		return new ApiResponse<>(status, false, message, null, Instant.now());
	}
}

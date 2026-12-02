package com.fatec.conta_digital.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateAccountRequest(
		@NotBlank(message = "Nome completo é obrigatório.")
		@Size(max = 150, message = "Nome completo deve ter no máximo 150 caracteres.")
		String fullName,

		@NotBlank(message = "E-mail é obrigatório.")
		@Email(message = "Formato de e-mail inválido.")
		@Size(max = 254, message = "E-mail deve ter no máximo 254 caracteres.")
		String email,

		@NotBlank(message = "Confirmação de e-mail é obrigatória.")
		String confirmEmail) {
}

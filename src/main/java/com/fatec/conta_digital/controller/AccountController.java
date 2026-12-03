package com.fatec.conta_digital.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.conta_digital.model.CreateAccountRequest;
import com.fatec.conta_digital.model.UpdateAccountRequest;
import com.fatec.conta_digital.service.AccountResponse;
import com.fatec.conta_digital.service.AccountService;
import com.fatec.conta_digital.service.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/contas")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@PostMapping
	public ResponseEntity<ApiResponse<AccountResponse>> create(
			@Valid @RequestBody CreateAccountRequest request) {
		AccountResponse account = accountService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(
				ApiResponse.success(HttpStatus.CREATED.value(),
						"Conta cadastrada. Prossiga para o login.", account));
	}

	@GetMapping("/{cpf}")
	public ResponseEntity<ApiResponse<AccountResponse>> findByCpf(@PathVariable String cpf) {
		AccountResponse account = accountService.findByCpf(cpf);
		return ResponseEntity.ok(ApiResponse.success(
				HttpStatus.OK.value(), "Conta encontrada.", account));
	}

	@PutMapping("/{cpf}")
	public ResponseEntity<ApiResponse<AccountResponse>> update(
			@PathVariable String cpf,
			@Valid @RequestBody UpdateAccountRequest request) {
		AccountResponse account = accountService.update(cpf, request);
		return ResponseEntity.ok(ApiResponse.success(
				HttpStatus.OK.value(), "Dados da conta atualizados.", account));
	}

	@DeleteMapping("/{cpf}")
	public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String cpf) {
		accountService.delete(cpf);
		return ResponseEntity.ok(ApiResponse.success(
				HttpStatus.OK.value(), "Conta removida.", null));
	}
}

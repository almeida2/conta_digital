package com.fatec.conta_digital.service;

import com.fatec.conta_digital.model.AccountResponse;
import com.fatec.conta_digital.model.CreateAccountRequest;
import com.fatec.conta_digital.model.UpdateAccountRequest;

public interface AccountService {

	AccountResponse create(CreateAccountRequest request);

	AccountResponse findByCpf(String cpf);

	AccountResponse update(String cpf, UpdateAccountRequest request);

	void delete(String cpf);
}

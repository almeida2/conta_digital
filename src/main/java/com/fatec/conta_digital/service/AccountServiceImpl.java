package com.fatec.conta_digital.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fatec.conta_digital.model.Account;
import com.fatec.conta_digital.model.AccountResponse;
import com.fatec.conta_digital.model.CreateAccountRequest;
import com.fatec.conta_digital.model.UpdateAccountRequest;
import com.fatec.conta_digital.repository.AccountRepository;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;

	public AccountServiceImpl(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	@Override
	public AccountResponse create(CreateAccountRequest request) {
		validateAccountFields(request.fullName(), request.email(), request.confirmEmail());
		String cpf = CpfValidator.normalize(request.cpf());
		if (accountRepository.existsById(cpf)) {
			throw new AccountException(AccountException.Type.DUPLICATE_CPF, "CPF já está em uso.");
		}

		return toResponse(accountRepository.save(new Account(cpf, request.fullName(), request.email())));
	}

	@Override
	@Transactional(readOnly = true)
	public AccountResponse findByCpf(String cpf) {
		return toResponse(findAccount(cpf));
	}

	@Override
	public AccountResponse update(String cpf, UpdateAccountRequest request) {
		validateAccountFields(request.fullName(), request.email(), request.confirmEmail());
		Account account = findAccount(cpf);
		account.update(request.fullName(), request.email());
		return toResponse(accountRepository.save(account));
	}

	@Override
	public void delete(String cpf) {
		accountRepository.delete(findAccount(cpf));
	}

	private Account findAccount(String cpfValue) {
		String cpf = CpfValidator.normalize(cpfValue);
		return accountRepository.findById(cpf)
				.orElseThrow(() -> new AccountException(
						AccountException.Type.NOT_FOUND, "Conta de usuário não encontrada."));
	}

	private static void validateAccountFields(String fullName, String email, String confirmEmail) {
		if (fullName == null || fullName.isBlank()) {
			throw new AccountException(AccountException.Type.INVALID_DATA, "Nome completo é obrigatório.");
		}
		if (email == null || email.isBlank()) {
			throw new AccountException(AccountException.Type.INVALID_DATA, "E-mail é obrigatório.");
		}
		if (confirmEmail == null || confirmEmail.isBlank()) {
			throw new AccountException(AccountException.Type.INVALID_DATA, "Confirmação de e-mail é obrigatória.");
		}
		if (!email.equals(confirmEmail)) {
			throw new AccountException(
					AccountException.Type.INVALID_DATA, "Os endereços de e-mail informados não coincidem.");
		}
	}

	private static AccountResponse toResponse(Account account) {
		return new AccountResponse(account.getFullName(), account.getCpf(), account.getEmail());
	}
}

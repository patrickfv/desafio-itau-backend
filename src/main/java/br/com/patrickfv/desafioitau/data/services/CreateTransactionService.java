package br.com.patrickfv.desafioitau.data.services;

import br.com.patrickfv.desafioitau.data.contratcs.CreateTransactionRepository;
import br.com.patrickfv.desafioitau.data.models.TransactionModel;
import br.com.patrickfv.desafioitau.domain.usecases.CreateTransaction;
import java.util.Date;

public class CreateTransactionService implements CreateTransaction {
    private CreateTransactionRepository repo;
    public CreateTransactionService(CreateTransactionRepository repository) {
        this.repo = repository;
    }

    public void load(float value, Date date) {
        TransactionModel transaction = repo.create(value, date);
    }
}

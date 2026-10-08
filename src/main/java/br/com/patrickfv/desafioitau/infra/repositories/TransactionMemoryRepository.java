package br.com.patrickfv.desafioitau.infra.repositories;

import br.com.patrickfv.desafioitau.data.contratcs.CreateTransactionRepository;
import br.com.patrickfv.desafioitau.data.models.TransactionModel;
import java.util.ArrayList;
import java.util.Date;

public class TransactionMemoryRepository implements CreateTransactionRepository {
    private static TransactionMemoryRepository INSTANCE;
    private ArrayList<TransactionModel> datas;

    public static TransactionMemoryRepository getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new TransactionMemoryRepository();
        }
        return INSTANCE;
    }

    private TransactionMemoryRepository() {
        this.datas = new ArrayList<>();
    }

    public TransactionModel create(float value, Date date) {
        TransactionModel transaction = new TransactionModel(date, value);
        this.datas.add(transaction);
        return transaction;
    }

    public void deleteAll() {
        this.datas.clear();
    }
}

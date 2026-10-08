package br.com.patrickfv.desafioitau.data.contratcs;

import br.com.patrickfv.desafioitau.data.models.TransactionModel;
import java.util.Date;

public interface CreateTransactionRepository {
    TransactionModel create(float value, Date date);
}

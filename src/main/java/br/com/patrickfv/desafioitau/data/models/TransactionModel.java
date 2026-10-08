package br.com.patrickfv.desafioitau.data.models;

import br.com.patrickfv.desafioitau.domain.entities.Transaction;

import java.util.Date;
import java.time.Instant;

public class TransactionModel extends Transaction {
    public TransactionModel(Date date, float value) {
        super(date, value);
    }

    @Override
    public String toString() {
        Date date = super.getDate();
        return Instant.ofEpochMilli(date.getTime()).toString();
    }
}

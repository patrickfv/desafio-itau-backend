package br.com.patrickfv.desafioitau.domain.entities;

import java.util.Date;

public class Transaction {
    private Date date;
    private float value;

    public Transaction(Date date, float value) {
        this.date = date;
        this.value = value;
    }

    public Date getDate() {
        return this.date;
    }

    public float getValue() {
        return this.value;
    }
}

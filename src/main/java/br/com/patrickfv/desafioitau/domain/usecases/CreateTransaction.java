package br.com.patrickfv.desafioitau.domain.usecases;

import java.util.Date;

public interface CreateTransaction {
    void load(float value, Date date);
}

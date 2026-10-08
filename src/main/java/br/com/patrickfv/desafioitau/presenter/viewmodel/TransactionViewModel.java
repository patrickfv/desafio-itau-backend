package br.com.patrickfv.desafioitau.presenter.viewmodel;

import java.util.Objects;

public class TransactionViewModel {
    private float valor;
    private String dataHora;

    TransactionViewModel() {}

    TransactionViewModel(float valor, String dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public float getValor() {
        return this.valor;
    }

    public String getDataHora() {
        return this.dataHora;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    @Override
    public String toString() {
        return "TransactionViewModel{" + "valor=" + this.valor + ", dataHora=" + this.dataHora + '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.valor, this.dataHora) ;
    }
}

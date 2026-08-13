package banco;

import cadastro.Pessoa;

public class Conta {

    //atributos
    private Pessoa titular;
    private int agencia, numeroConta;
    private float saldo;

    //construtor
    public Conta(Pessoa titular, int agencia, int numeroConta) {
        this.titular = titular;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        saldo = 0;
    }

    public float adicionarSaldo (float valor) {
        saldo += valor; //mesma coisa que saldo = saldo + valor;
        return saldo;
    }

    public void retirarSaldo (float valor) {
        saldo -= valor; //por ser void não precisa do return saldo;
    }

    public Pessoa getTitular() {
        return titular;
    }

    public void setTitular (Pessoa titular) {
        this.titular = titular;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia (int Agencia) {
        this.agencia = agencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta (int NumeroConta) {
        this.numeroConta = numeroConta;
    }

}


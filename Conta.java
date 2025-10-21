public class Conta {
    private int numero;
    private double saldo;
    private String titular;
    private Investimento investimento;

    public Conta(int numero, double saldo, String titular, Investimento investimento) {
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
        this.investimento = investimento;
    }
    public void deposita(double valor) {
        this.saldo += valor;
    }
    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public Investimento getInvestimento() {
        return investimento;
    }
    public void setInvestimento(Investimento investimento) {
        this.investimento = investimento;
    }

}

public class RealizaInvestimento {

    public void realiza(Conta conta, double valor) {
        if (valor > conta.getSaldo()) {
            System.out.println("Saldo insuficiente");
             }else{
            double retorno = conta.getInvestimento().calcularRetorno(valor);

            conta.deposita(retorno);
            System.out.println("Investimento gerou lucro de: R$ " + retorno);
        }
    }
}

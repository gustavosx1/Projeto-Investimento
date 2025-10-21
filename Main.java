public class Main {
    public static void main(String[] args) {
        Conta conta = new Conta(123, 12000,"Gustavo dos Santos", new Arrojado());
        Conta conta2 = new Conta(124, 12000,"Gustavo dos Santos", new Conservador());
        Conta conta3 = new Conta(125, 12000,"Gustavo dos Santos", new Moderado());
        RealizaInvestimento realiza = new RealizaInvestimento();

        realiza.realiza(conta, 2000);
        realiza.realiza(conta2, 2000);
        realiza.realiza(conta3, 2000);
    }
}

import java.util.Random;

public class Moderado implements Investimento {
    Random random = new Random();

    @Override
    public double calcularRetorno(double valor) {
        boolean sorte = random.nextDouble()>0.5;
        if (sorte) {
            return valor * 0.025;
        }else{
            return valor * 0.007;
        }
    }
}

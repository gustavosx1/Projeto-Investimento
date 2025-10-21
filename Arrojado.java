import java.util.Random;
public class Arrojado implements Investimento {

    @Override
    public double calcularRetorno(double valor) {
        double sorte = new Random().nextDouble();
        if (sorte < 0.20) {
            return valor * 0.05;
        }else if ( sorte <= 0.50) {
            return valor * 0.003;
        }else {
            return valor * 0.006;
        }
    }
}

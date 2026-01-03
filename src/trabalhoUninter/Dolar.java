package trabalhoUninter;

public class Dolar extends Moeda {

    public Dolar(double valor) {
        super(valor); // chama o construtor da classe mãe Moeda
    }

    @Override // sobrescreve o método abstrato converter
    public double converter() {
        return valor * 5.0; // taxa de conversão
    }

    @Override
    public void info() {
        System.out.println("Dólar com valor: " + valor);
    }

}
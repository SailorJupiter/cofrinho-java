package trabalhoUninter;

public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public double converter() {
        return valor * 5.5; // taxa de conversão
    }

    @Override
    public void info() {
        System.out.println("Euro com valor: " + valor);
    }

}
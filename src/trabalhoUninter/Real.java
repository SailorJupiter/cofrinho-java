package trabalhoUninter;

public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    @Override
    public double converter() {
        return valor; // Real já está em Real
    }

    @Override
    public void info() {
        System.out.println("Real com valor: " + valor);
    }

}
package trabalhoUninter;

import java.util.Objects;

public abstract class Moeda { // classe abstrata é aquela que não pode ser instanciada diretamente

    protected double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    // método que será sobrescrito nas classes filhas
    public void info() {
        System.out.println("Moeda com valor: " + valor);
    }

    // método abstrato que deve ser implementado pelas classes filhas
    public abstract double converter();

    // foram geradas com o comando Alt + Shift + S + H do Eclipse
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public boolean equals(Object obj) { // método para comparar objetos
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass()) // verifica se são da mesma classe
            return false;

        Moeda other = (Moeda) obj; // faz o cast do objeto para Moeda
        return Double.doubleToLongBits(valor) == Double.doubleToLongBits(other.valor);
    }
}
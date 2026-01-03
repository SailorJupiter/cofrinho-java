package trabalhoUninter;

import java.util.ArrayList;

public class Cofrinho {
    private ArrayList<Moeda> moedas = new ArrayList<>(); // ArrayList para armazenar as moedas

    // construtor
    public Cofrinho() {
        this.moedas = new ArrayList<>();
    }

    // método para adicionar moeda ao cofrinho
    public void adicionar(Moeda moeda) {
        moedas.add(moeda);
    }
    // método para listar todas as moedas no cofrinho
    public void listar() {
        if (moedas.isEmpty()) {
            System.out.println("Não há moedas no cofrinho.");
            return;
        }
        for (Moeda moeda : moedas) { // percorre cada moeda na lista
            moeda.info(); // chama o método info de cada moeda
        }
    }
    // método para remover moeda do cofrinho
    public void remover(Moeda moeda) {
        boolean removido = moedas.remove(moeda); // tenta remover a moeda
        if (!removido) { // ! significa "não" - se não foi removido
            System.out.println("Moeda não encontrada.");
        }
    }

    public double totalConvertido() { // calcula o total convertido em Reais
        double total = 0.0;
        for (Moeda moeda : moedas) {
            total += moeda.converter(); // soma o valor convertido de cada moeda
        }
        return total;
    }
}
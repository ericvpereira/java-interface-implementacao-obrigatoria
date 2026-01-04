package application;

import model.entities.Bicicleta;
import model.entities.Carro;
import model.entities.Veiculo;

public class Program {
    public static void main(String[] args) {

        Veiculo carro = new Carro();
        Veiculo bicicleta = new Bicicleta();

        System.out.println("O carro se moveu "
                + carro.mover() + "KM enquanto a bicicleta "
                + bicicleta.mover() + "KM");

    }
}

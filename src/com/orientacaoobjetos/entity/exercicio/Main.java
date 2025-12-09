package com.orientacaoobjetos.entity.exercicio;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in).useLocale(Locale.US);
        int MAX_CARROS = 50;

        System.out.println("Quantos carros deseja cadastrar? ");
        int quantidade = leia.nextInt();
        leia.nextLine();

        if (quantidade > MAX_CARROS) {
            System.out.println("Quantidade máxima: 50");
            quantidade = MAX_CARROS;
        } else if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            leia.close();
            return;
        }

        Carro[] carros = new Carro[quantidade];

        for (int i = 0; i < quantidade; i++) {
            carros[i] = new Carro();

            //leia.next();
            System.out.println("\nCadastro do carro número " + (i + 1));
            System.out.println("Digite a marca do carro: ");
            carros[i].marca = leia.nextLine();
            System.out.println("Digite o modelo do carro: ");
            carros[i].modelo = leia.nextLine();
            System.out.println("Digite o preço: ");
            carros[i].preco = leia.nextDouble();
            leia.nextLine();
        }

        System.out.println("\nCarros cadastrados: ");
        double somaPrecos = 0;
        for (Carro car : carros) {
            if (car != null) {
                System.out.println(car.marca);
                System.out.println(car.modelo);
                System.out.println(car.preco);
                somaPrecos += car.preco;
            }
        }

        System.out.println("\nQuantidade de carros cadastrados: " + quantidade);
        System.out.println("Soma total dos preços: " + somaPrecos);

        leia.close();
    }
}

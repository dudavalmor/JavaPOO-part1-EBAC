package com.orientacaoobjetos.entity;

import java.security.PublicKey;

public class Professor {

    public String nome;
    public String escola;
    public String materia;
    public int idade;
    public static int quantidadeProfessores;

    public void lecionarMateria(){
        System.out.println("O professor " + nome + " está dando a matéria " + materia + " na escola " + escola);
    }

    public void finalizarMateria(){
        System.out.println("O professor " + nome + " finalizou a matéria " + materia + " na escola " + escola);
    }

    public static int mostrarQuantidade(){
        return quantidadeProfessores;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nIdade: " + idade +
                "\nEscola: " + escola +
                "\nMatéria: " + materia;
    }
}

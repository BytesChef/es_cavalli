package com.example;
import java.util.ArrayList;


class Cavallo extends Thread {

    private static ArrayList<String> classifica = new ArrayList<>();
    private String nome;

    public Cavallo(String nome) {
        this.nome = nome;
        this.setName(nome);
    }

    @Override
    public void run() {
        for (int i = 0; i <= 100; i++) {
            System.out.println(getName() + " ==> " + i);
        }  
            classifica.add(getName()); 
    }

    public static ArrayList<String> getClassifica() {
        return classifica;
    }
}
    

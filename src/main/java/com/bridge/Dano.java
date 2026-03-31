package com.bridge;

public class Dano extends Funcao {

    public Dano(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase;
    }
}

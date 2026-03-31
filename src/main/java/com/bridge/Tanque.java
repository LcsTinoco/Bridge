package com.bridge;

public class Tanque extends Funcao {

    public Tanque(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase * (1 + this.nivel.percentualAumento());
    }
}

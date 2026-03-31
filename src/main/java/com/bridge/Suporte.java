package com.bridge;

public class Suporte extends Funcao {

    public Suporte(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase * (1 + this.nivel.percentualAumento());
    }

}

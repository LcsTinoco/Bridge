package com.bridge;

public abstract class Funcao {

    protected Nivel nivel;

    protected float salarioBase;

    public Funcao(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract float calcularSalario();
}

package org.example;

public class Leite extends CondimentoDecorator {

    public Leite(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + ", Leite";
    }

    @Override
    public double getCusto() {
        return bebida.getCusto() + 0.50;
    }
}
package org.example;

public class Chocolate extends CondimentoDecorator {

    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + ", Chocolate";
    }

    @Override
    public double getCusto() {
        return bebida.getCusto() + 0.80;
    }
}
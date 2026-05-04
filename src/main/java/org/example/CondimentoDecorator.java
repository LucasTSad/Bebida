package org.example;

public abstract class CondimentoDecorator implements Bebida {

    protected final Bebida bebida;

    public CondimentoDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao();
    }
}
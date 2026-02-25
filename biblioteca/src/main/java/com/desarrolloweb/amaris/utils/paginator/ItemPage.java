package com.desarrolloweb.amaris.utils.paginator;

public class ItemPage {
    private final int numero;
    private final boolean actual;

    public ItemPage(int numero, boolean actual) {
        this.numero = numero;
        this.actual = actual;
    }

    public int getNumero() { return numero; }
    public boolean isActual() { return actual; }

    @Override
    public String toString() {
        return "ItemPage{numero=" + numero + ", actual=" + actual + "}";
    }
}

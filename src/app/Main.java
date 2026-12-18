package app;

import data.GestorSistema;

public class Main {
    public static void main(String[] args) {
        GestorSistema gestor = new GestorSistema();
        System.out.println(gestor.generarListado());
        System.out.println(gestor.generarResumen());
    }
}
package com.tp;

public class App {

    public int addition(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("Résultat : " + app.addition(2, 3));
    }
}

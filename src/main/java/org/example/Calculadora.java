package org.example;

public class Calculadora {
    private double n1;
    private double n2;

    public Calculadora (double n1, double n2) {
        this.n1 = n1;
        this.n2 = n2;
    }


    public double restar (){
        return n1 - n2;
    }


    public double sunar () {
        return n1+n2;
    }
}

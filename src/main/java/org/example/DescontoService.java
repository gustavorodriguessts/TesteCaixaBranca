package org.example;

public class DescontoService {

    public double calcularDesconto(double valorCompra) {
        if (valorCompra < 100 && valorCompra > 0) {
            return valorCompra * 0.05;

        } else if (valorCompra <= 500 && valorCompra > 0) {
            return valorCompra * 0.1;

        } else if (valorCompra > 500 && valorCompra > 0) {
            return valorCompra * 0.2;
        }

        return 0.0; //
    }
}
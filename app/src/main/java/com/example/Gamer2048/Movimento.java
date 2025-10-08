package com.example.Gamer2048;

public class Movimento {
    public int xAntigo, yAntigo;
    public int xNovo, yNovo;
    public int valor;

    public Movimento(int xAntigo, int yAntigo, int xNovo, int yNovo, int valor) {
        this.xAntigo = xAntigo;
        this.yAntigo = yAntigo;
        this.xNovo = xNovo;
        this.yNovo = yNovo;
        this.valor = valor;
    }
}

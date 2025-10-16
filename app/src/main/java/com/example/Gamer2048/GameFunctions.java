package com.example.Gamer2048;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class GameFunctions {

    GameFunctions(int[][] board){
        this.board = board;
        this.antBoard = new int[4][4];
    }
    private int[][] board;
    private int[][] antBoard;
    private int pontuacao = 0;

    public void iniciarJogo() {
        int i = 0;
        do {
            Random random = new Random();
            List<int[]> posicao = new ArrayList<>();
            int[] posSorteada;

            // procura posições vazias
            for (int y = 0; y < 4; y++) {
                for (int x = 0; x < 4; x++) {
                    if (this.board[y][x] == 0) {
                        posicao.add(new int[]{y, x});
                    }
                }
            }

            if (posicao.isEmpty()) {
                return;
            }

            // sorteia uma posição e coloca o valor
            posSorteada = posicao.get(random.nextInt(posicao.size()));
            this.board[posSorteada[0]][posSorteada[1]] = valorInicial();

            i++;
        } while (i < 2); // 👈 agora cria 2 valores iniciais
    }

    public List<Movimento> movimento(int direcao) {
        guardaEstadoAnterior();
        List<Movimento> movimentos = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            ArrayList<Integer> linha = new ArrayList<>();

            // Extrai os valores não nulos da linha ou coluna
            if (direcao == 1) { // Esquerda
                for (int x = 0; x < 4; x++)
                    if (board[i][x] != 0) linha.add(board[i][x]);
            } else if (direcao == 2) { // Direita
                for (int x = 3; x >= 0; x--)
                    if (board[i][x] != 0) linha.add(board[i][x]);
            } else if (direcao == 3) { // Cima
                for (int y = 0; y < 4; y++)
                    if (board[y][i] != 0) linha.add(board[y][i]);
            } else if (direcao == 4) { // Baixo
                for (int y = 3; y >= 0; y--)
                    if (board[y][i] != 0) linha.add(board[y][i]);
            }

            // Mescla vizinhos iguais
            for (int c = 0; c < linha.size() - 1; c++) {
                if (linha.get(c).equals(linha.get(c + 1))) {
                    linha.set(c, linha.get(c) * 2);
                    linha.set(c + 1, 0);
                    pontuacao += linha.get(c);
                    c++;
                }
            }

            // Remove zeros
            ArrayList<Integer> finalLinha = new ArrayList<>();
            for (Integer val : linha)
                if (val != 0) finalLinha.add(val);

            // Remonta a linha no tabuleiro e registra movimentos
            if (direcao == 1) { // Esquerda
                for (int x = 0; x < 4; x++) {
                    int novoValor = (x < finalLinha.size()) ? finalLinha.get(x) : 0;
                    if (board[i][x] != 0 && board[i][x] != novoValor) {
                        movimentos.add(new Movimento(x, i, x, i, board[i][x]));
                    }
                    board[i][x] = novoValor;
                }
            } else if (direcao == 2) { // Direita
                int pos = 3;
                for (int x = 0; x < 4; x++) {
                    int novoValor = (x < finalLinha.size()) ? finalLinha.get(x) : 0;
                    if (board[i][pos] != 0 && board[i][pos] != novoValor) {
                        movimentos.add(new Movimento(pos, i, pos, i, board[i][pos]));
                    }
                    board[i][pos] = novoValor;
                    pos--;
                }
            } else if (direcao == 3) { // Cima
                for (int y = 0; y < 4; y++) {
                    int novoValor = (y < finalLinha.size()) ? finalLinha.get(y) : 0;
                    if (board[y][i] != 0 && board[y][i] != novoValor) {
                        movimentos.add(new Movimento(i, y, i, y, board[y][i]));
                    }
                    board[y][i] = novoValor;
                }
            } else if (direcao == 4) { // Baixo
                int pos = 3;
                for (int y = 0; y < 4; y++) {
                    int novoValor = (y < finalLinha.size()) ? finalLinha.get(y) : 0;
                    if (board[pos][i] != 0 && board[pos][i] != novoValor) {
                        movimentos.add(new Movimento(i, pos, i, pos, board[pos][i]));
                    }
                    board[pos][i] = novoValor;
                    pos--;
                }
            }
        }

        verificaAlteracao();
        return movimentos;
    }


    public void verificaAlteracao() {
        if (!Arrays.deepEquals(this.antBoard, this.board)) {
            posicao();
        }
    }

    public void posicao() {
        Random random = new Random();
        List<int[]> posicao = new ArrayList<>();
        int[] posSorteada;
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                if (this.board[y][x] == 0) {
                    posicao.add(new int[]{y, x});
                }
            }
        }
        if (posicao.isEmpty()) {
            return;
        }
        posSorteada = posicao.get(random.nextInt(posicao.size()));
        this.board[posSorteada[0]][posSorteada[1]] = valorInicial();

        verificaJogo();
    }

    public void verificaJogo() {
        Boolean perdeu = true;
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                if (this.board[y][x] == 2048) {
                    //chamar função de Vitoria
                    return;
                }
                if (this.board[y][x] == 0) {
                    perdeu = false;
                }
            }
        }
        if (perdeu) {
            if (verificaVizinhos()) {
                //chamar função GAME OVER
            }
        }
    }

    public int valorInicial() {
        Random random = new Random();

        int valor = random.nextInt(100);
        if (valor < 90) {
            return 2;
        } else {
            return 4;
        }
    }

    public Boolean verificaVizinhos() {
        Boolean perdeu = true;
        for (int y = 0; y < 4; y++) { //
            for (int x = 0; x < 4; x++) {
                if (x < 3 && this.board[y][x] == this.board[y][x + 1]) perdeu = false;
                if (x > 0 && this.board[y][x] == this.board[y][x - 1]) perdeu = false;
                if (y < 3 && this.board[y][x] == this.board[y + 1][x]) perdeu = false;
                if (y > 0 && this.board[y][x] == this.board[y - 1][x]) perdeu = false;
            }
        }
        return perdeu;
    }

    public void guardaEstadoAnterior() {
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                this.antBoard[y][x] = this.board[y][x];
            }
        }

    }

    public int pontuacao(){
        return pontuacao;
    }
}

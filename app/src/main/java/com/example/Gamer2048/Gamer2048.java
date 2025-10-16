package com.example.Gamer2048;

import android.os.Bundle;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;

import java.util.ArrayList;
import java.util.List;

public class Gamer2048 extends AppCompatActivity implements SwipeListener.OnSwipeListener {

    private GestureDetector gestureDetector;
    private int[][] board = new int[4][4];
    private GameFunctions game = new GameFunctions(board);
    private TextView[][] valores = new TextView[4][4];
    private float cellSizeX, cellSizeY;
    private GridLayout container;
    private TextView pontuacao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        gestureDetector = new GestureDetector(this, new SwipeListener(this));
        pontuacao = findViewById(R.id.text_pontuacao);

        game.iniciarJogo();

        container = findViewById(R.id.container_principal);
        container.setOnTouchListener((v, event) -> gestureDetector.onTouchEvent(event));

        LayoutInflater inflater = getLayoutInflater();

        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                View layoutSeparado = inflater.inflate(R.layout.malha, container, false);
                valores[y][x] = layoutSeparado.findViewById(R.id.text_valor);
                if (board[y][x] == 0) {
                    valores[y][x].setText("");
                } else {
                    valores[y][x].setText(Integer.toString(board[y][x]));
                }
                container.addView(layoutSeparado);
            }
        }

        container.post(() -> {
            float cellWidth = valores[0][0].getWidth();
            float cellHeight = valores[0][0].getHeight();

            // Guarda esses valores para usar nas animações
            cellSizeX = cellWidth;
            cellSizeY = cellHeight;
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void atualizarTela() {
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                String novoValor = (board[y][x] == 0) ? "" : String.valueOf(board[y][x]);
                String atual = valores[y][x].getText().toString();

                if (!atual.equals(novoValor)) {
                    valores[y][x].setText(novoValor);
                    if (!novoValor.isEmpty()) {
                        valores[y][x].setScaleX(0.8f);
                        valores[y][x].setScaleY(0.8f);
                        valores[y][x].animate().scaleX(1f).scaleY(1f).setDuration(100).start();
                    }
                }
            }
        }
        pontuacao.setText("Pontos:" + game.pontuacao());
    }


    private void animarMovimento(TextView bloco, float deltaX, float deltaY) {
        bloco.animate()
                .translationXBy(deltaX)
                .translationYBy(deltaY)
                .setDuration(150)
                .withEndAction(() -> {
                    bloco.setTranslationX(0);
                    bloco.setTranslationY(0);
                })
                .start();
    }


    @Override
    public void onSwipeRight() {
        Log.d("SWIPE", "Direita");
        List<Movimento> moves = game.movimento(2);
        for (Movimento m : moves) {
            TextView bloco = valores[m.yAntigo][m.xAntigo];
            float deltaX = (m.xNovo - m.xAntigo) * cellSizeX;
            animarMovimento(bloco, deltaX, 0);
        }
        container.postDelayed(this::atualizarTela, 180);
    }

    @Override
    public void onSwipeUp() {
        Log.d("SWIPE", "Cima");
        List<Movimento> moves = game.movimento(3);
        for (Movimento m : moves) {
            TextView bloco = valores[m.yAntigo][m.xAntigo];
            float deltaY = (m.yNovo - m.yAntigo) * cellSizeY;
            animarMovimento(bloco, 0, deltaY);
        }
        container.postDelayed(this::atualizarTela, 180);
    }

    @Override
    public void onSwipeDown() {
        Log.d("SWIPE", "Baixo");
        List<Movimento> moves = game.movimento(4);
        for (Movimento m : moves) {
            TextView bloco = valores[m.yAntigo][m.xAntigo];
            float deltaY = (m.yNovo - m.yAntigo) * cellSizeY;
            animarMovimento(bloco, 0, deltaY);
        }
        container.postDelayed(this::atualizarTela, 180);
    }


    @Override
    public void onSwipeLeft() {
        Log.d("SWIPE", "Esquerda");

        // 1. Calcula os movimentos reais
        List<Movimento> moves = game.movimento(1);

        // 2. Anima apenas os blocos que se moveram
        for (Movimento m : moves) {
            TextView bloco = valores[m.yAntigo][m.xAntigo];
            float deltaX = (m.xNovo - m.xAntigo) * cellSizeX;
            animarMovimento(bloco, deltaX, 0);
        }

        // 3. Atualiza a tela após a animação
        container.postDelayed(this::atualizarTela, 180);
    }

}
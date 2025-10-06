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

public class Gamer2048 extends AppCompatActivity implements SwipeListener.OnSwipeListener {

    private GestureDetector gestureDetector;
    private int[][] board = new int[4][4];
    private GameFunctions game = new GameFunctions(board);
    private TextView[][] valores = new TextView[4][4];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        gestureDetector = new GestureDetector(this, new SwipeListener(this));

        game.iniciarJogo();

        GridLayout container = findViewById(R.id.container_principal);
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

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void atualizarTela(){
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                if (board[y][x] == 0) {
                    valores[y][x].setText("");
                } else {
                    valores[y][x].setText(board[y][x] == 0 ? "" : String.valueOf(board[y][x]));
                }
            }
        }
    }

    @Override
    public void onSwipeUp() {
        Log.d("SWIPE", "Cima");
        game.movimento(3);
        atualizarTela();
    }

    @Override
    public void onSwipeDown() {
        Log.d("SWIPE", "Baixo");
        game.movimento(4);
        atualizarTela();
    }

    @Override
    public void onSwipeLeft() {
        Log.d("SWIPE", "Esquerda");
        game.movimento(1);
        atualizarTela();
    }

    @Override
    public void onSwipeRight() {
        Log.d("SWIPE", "Direita");
        game.movimento(2);
        atualizarTela();
    }
}
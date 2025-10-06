package com.example.Gamer2048;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.util.Log;

public class SwipeListener extends GestureDetector.SimpleOnGestureListener {

    public interface OnSwipeListener {
        void onSwipeUp();
        void onSwipeDown();
        void onSwipeLeft();
        void onSwipeRight();
    }

    private final OnSwipeListener listener;
    private static final int SWIPE_THRESHOLD = 100;
    private static final int SWIPE_VELOCITY_THRESHOLD = 100;

    public SwipeListener(OnSwipeListener listener) {
        this.listener = listener;
    }

    @Override
    public boolean onDown(MotionEvent e) {
        // Chamado sempre que o dedo toca a tela
        Log.d("GESTURE", "Toque detectado (onDown)");
        return true;
    }

    @Override
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        float diffY = e2.getY() - e1.getY();
        float diffX = e2.getX() - e1.getX();

        if (Math.abs(diffX) > Math.abs(diffY)) {
            // Movimento horizontal
            if (Math.abs(diffX) > SWIPE_THRESHOLD && Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                if (diffX > 0) {
                    Log.d("GESTURE", "Swipe para a direita");
                    listener.onSwipeRight();
                } else {
                    Log.d("GESTURE", "Swipe para a esquerda");
                    listener.onSwipeLeft();
                }
                return true;
            }
        } else {
            // Movimento vertical
            if (Math.abs(diffY) > SWIPE_THRESHOLD && Math.abs(velocityY) > SWIPE_VELOCITY_THRESHOLD) {
                if (diffY > 0) {
                    Log.d("GESTURE", "Swipe para baixo");
                    listener.onSwipeDown();
                } else {
                    Log.d("GESTURE", "Swipe para cima");
                    listener.onSwipeUp();
                }
                return true;
            }
        }
        return false;
    }
}

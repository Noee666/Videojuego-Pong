package com.pong.input;

import com.pong.model.Direction;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/// Registra que teclas están presionadas en cada momento.
public final class KeyboardInput extends KeyAdapter {

    private final Set<Integer> pressedKeys = new HashSet<>();

    @Override
    public void keyPressed(KeyEvent event) {
        pressedKeys.add(event.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent event) {
        pressedKeys.remove(event.getKeyCode());
    }
    /// Dirección indicada por un par
    public Direction direction(int upKey, int downKey) {
        boolean up = pressedKeys.contains(upKey);
        boolean down = pressedKeys.contains(downKey);
        if (up == down) {
            return Direction.NONE;
        }
        return up ? Direction.UP : Direction.DOWN;
    }
}

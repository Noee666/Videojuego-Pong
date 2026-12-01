package com.pong.model;

/// Dirección vertical en la que se mueve un [Paddle].
public enum Direction {
    UP(-1), NONE(0), DOWN(1);

    private final int sign;

    Direction(int sign) {
        this.sign = sign;
    }

    /// Signo que se aplica a la velocidad del eje y.
    int sign() {
        return sign;
    }
}

package com.pong.model;

/// Clase utilitaria que almacena constantes globales de la aplicación
///
/// Esta clase no puede ser instanciada
///
public final class Parameters {
    /// Prohíbe crear una instancia de esta clase
    private Parameters() { }
    // --- Court ---
    public static final int COURT_WIDTH = 800;
    public static final int COURT_HEIGHT = 600;
    // --- Paddle ---
    public static final int PADDLE_SPEED = 400;
    public static final int PADDLE_WIDTH = 4;
    public static final int PADDLE_HEIGHT = 30;
    public static final double PADDLE_MARGIN_X = COURT_WIDTH * 0.02;
    public static final double PADDLE_START_Y = (COURT_HEIGHT - PADDLE_HEIGHT) / 2.0;
    // --- Ball ---
    public static final int BALL_SIZE = 15;
}

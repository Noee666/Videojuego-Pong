package com.pong.game;

import java.util.function.DoubleConsumer;
import javax.swing.Timer;
/// Bucle de juego que invoca una actualización y un redibujado unas 60 veces por segundo.
///
/// Ambas operaciones se ejecutan en el Event Dispatch Thread, por lo que pueden
/// modificar y leer el estado del juego sin sincronización.
public final class GameLoop {
    /// Intervalo entre cada evento del `GameLoop` en milisegundos: {@value} ms.
    private static final int FRAME_DELAY_MS = 1000 / 60;
    /// Cantidad de nanosegundos en un segundo: {@value} ns.
    private static final double NANOS_PER_SECOND = 1_000_000_000.0;
    /// Valor máximo de `delta` en segundos: {@value} s.
    private static final double MAX_DELTA_SECONDS = 0.05;

    private final Timer timer;
    private long lastTick;
    /// Crea un bucle detenido; se inicia con [#start()].
    ///
    /// @param update recibe los segundos transcurridos desde la llamada anterior,
    ///               limitados a {@value #MAX_DELTA_SECONDS} s
    /// @param render redibuja la pantalla después de cada actualización
    public GameLoop(DoubleConsumer update, Runnable render) {
        timer = new Timer(FRAME_DELAY_MS, event ->{
            long now = System.nanoTime();
            double delta = (now - lastTick) / NANOS_PER_SECOND;
            lastTick = now;

            update.accept(Math.min(delta, MAX_DELTA_SECONDS));
            render.run();
        });
    }
    /// Inicia el bucle
    public void start() {
        lastTick = System.nanoTime();
        timer.start();
    }
    /// Detiene el bucle
    public void stop() {
        timer.stop();
    }
}

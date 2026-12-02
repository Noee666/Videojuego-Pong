package com.pong.model;

import java.util.Objects;

import static com.pong.model.Parameters.*;

public final class Paddle implements ReadonlyModel {

    private Vec2 position;
    private Direction direction;

    public Paddle(Vec2 position) {
        this.position = Objects.requireNonNull(position, "position must not be null");
        this.direction = Direction.NONE;
    }

    void setDirection(Direction direction) {
        this.direction = Objects.requireNonNull(direction, "direction must not be null");
    }

    void update(double deltaSeconds) {
        double dy = direction.sign() * PADDLE_SPEED * deltaSeconds;
        double newYAxis = Math.clamp(position.y() + dy, 0, COURT_HEIGHT - PADDLE_HEIGHT);
        position = new Vec2(position.x(), newYAxis);
    }

    @Override
    public Vec2 position() { return position; }
}

package com.pong.model;

import java.util.Objects;

public final class Paddle implements ReadonlyModel {

    private Vec2 position;

    public Paddle(Vec2 position) {
        this.position = Objects.requireNonNull(position);
    }

    @Override
    public Vec2 position() { return position; }
    @Override
    public Vec2 velocity() { return null; }
}

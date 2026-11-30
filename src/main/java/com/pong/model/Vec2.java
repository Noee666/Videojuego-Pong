package com.pong.model;
/// Un vector 2D inmutable
///
/// Se usa tanto para posiciones como para velocidades
///
/// @param x desplazamiento horizontal
/// @param y desplazamiento vertical
public record Vec2(double x, double y) {
    /// Suma los atributos de `this` con los de otro vector \
    /// del mismo tipo para crear otra instancia de `Vec2`
    ///
    /// @param other vector a sumar
    /// @return nueva instancia de `Vec2` representando la suma
    public Vec2 plus(Vec2 other) {
        return new Vec2(x + other.x, y + other.y);
    }
    /// Multiplica los atributos de `this` por un factor para crear otra instancia
    ///
    /// @param factor escalar por el que se multiplica cada componente
    /// @return nueva instancia de `Vec2` representando el resultado
    public Vec2 times(double factor) {
        return new Vec2(x * factor, y * factor);
    }
}

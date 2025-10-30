package com.cgvsu.math;

// Это заготовка для собственной библиотеки для работы с линейной алгеброй
public class Vector3f {
    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public boolean equals(Vector3f other) {
        // todo: желательно, чтобы это была глобальная константа
        final float eps = 1e-7f;
        return Math.abs(x - other.x) < eps && Math.abs(y - other.y) < eps && Math.abs(z - other.z) < eps;
    }

    float x, y, z;
    public float getX() {
        return x;
    }
    public float getY() {
        return y;
    }
    public float getZ() {
        return z;
    }
    public Vector3f subtract(Vector3f v2) {
        return new Vector3f(this.x-v2.getX(), this.y-v2.getY(), this.z-v2.getZ());
    }
    public  Vector3f cross( Vector3f v2) {
        float xR = this.y * v2.getZ() - this.z * v2.getY();
        float yR = this.z * v2.getX() - this.x * v2.getZ();
        float zR = this.x * v2.getY() - this.y * v2.getX();
        return  new Vector3f(xR, yR, zR);
    }
    public Vector3f normalize() {
        float norm = (float) Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
        if (norm == 0f) return new Vector3f(0, 0, 0); // исправлено! Было (0,0,1)
        return new Vector3f(this.x / norm, this.y / norm, this.z / norm);
    }
    public Vector3f multiply(float a) {
        return new Vector3f(this.x * a, this.y * a, this.z * a);
    }

    public Vector3f add(Vector3f polygonNormal) {
        return new Vector3f(
                getX() + polygonNormal.getX(),
                getY() + polygonNormal.getY(),
                getZ() + polygonNormal.getZ()
        );
    }

    public float dot(Vector3f reference) {
        return this.x * reference.getX() + this.y * reference.getY() + this.z * reference.getZ();
    }
    public float length() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public Vector3f divide(float weight) {
        return new Vector3f(this.x / weight, this.y / weight, this.z / weight);
    }
}

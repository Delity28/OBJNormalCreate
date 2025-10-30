package com.cgvsu.objreader;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Polygon;
import com.cgvsu.normalCalculation.VectorMultiply;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class NormalCalcTest {


    @Test
    public void testVector3fAdd() {
        Vector3f a = new Vector3f(1, 2, 3);
        Vector3f b = new Vector3f(4, -2, 0.5f);
        Vector3f sum = a.add(b);
        assertEquals(5f, sum.getX(), 1e-6);
        assertEquals(0f, sum.getY(), 1e-6);
        assertEquals(3.5f, sum.getZ(), 1e-6);
    }

    @Test
    public void testVector3fSub() {
        Vector3f a = new Vector3f(3, 5, 8);
        Vector3f b = new Vector3f(2, 2, 2);
        Vector3f sub = a.subtract(b);
        assertEquals(1f, sub.getX(), 1e-6);
        assertEquals(3f, sub.getY(), 1e-6);
        assertEquals(6f, sub.getZ(), 1e-6);
    }

    @Test
    public void testVector3fDotAndLength() {
        Vector3f a = new Vector3f(1, 0, 0);
        Vector3f b = new Vector3f(0, 3, 4);
        assertEquals(0f, a.dot(b), 1e-6);
        assertEquals(1f, a.length(), 1e-6);
        assertEquals(5f, b.length(), 1e-6);
    }

    @Test
    public void testVector3fCrossOrthogonal() {
        Vector3f a = new Vector3f(1f, 0, 0);
        Vector3f b = new Vector3f(0, 1f, 0);
        Vector3f c = a.cross(b);
        assertEquals(0f, c.getX(), 1e-6);
        assertEquals(0f, c.getY(), 1e-6);
        assertEquals(1f, c.getZ(), 1e-6);
    }

    @Test
    public void testPolygonNormal() {
        Vector3f v1 = new Vector3f(1,0,0);
        Vector3f v2 = new Vector3f(0,1,0);
        Vector3f v3 = new Vector3f(0,0,1);
        Polygon poly = new Polygon();
        poly.setVertexIndices( new ArrayList<Integer>(Arrays.asList(0,1,2)));
        Vector3f nrm = VectorMultiply.calculatePolygonNormal(poly, Arrays.asList(v1,v2,v3));

        // Теоретически нормаль (1,1,1) ->  sqrt(1/3) * (1,1,1) после нормализации
        float oneOverSqrt3 = (float)(1.0/Math.sqrt(3));
        assertEquals(oneOverSqrt3, nrm.getX(), 1e-4);
        assertEquals(oneOverSqrt3, nrm.getY(), 1e-4);
        assertEquals(oneOverSqrt3, nrm.getZ(), 1e-4);
    }

    @Test
    public void testDegeneratePolygonNormal() {
        Vector3f v1 = new Vector3f(0,0,0);
        Vector3f v2 = new Vector3f(0,0,0);
        Vector3f v3 = new Vector3f(0,0,0);
        Polygon poly = new Polygon();
        poly.setVertexIndices(new ArrayList<Integer>(Arrays.asList(0,1,2)));
        Vector3f nrm = VectorMultiply.calculatePolygonNormal(poly, Arrays.asList(v1,v2,v3));
        float ref = (float)(1.0/Math.sqrt(3));
        float sign = Math.signum(nrm.getX() == 0 ? 1f : nrm.getX()); // для cases ±0, не NaN
        assertEquals(ref * sign, nrm.getX(), 1e-4);
        assertEquals(ref * sign, nrm.getY(), 1e-4);
        assertEquals(ref * sign, nrm.getZ(), 1e-4);
    }

    // Можно добавить тест-обёртку для простых моделей, см. далее
}
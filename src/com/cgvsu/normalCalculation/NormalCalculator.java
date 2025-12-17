package com.cgvsu.normalCalculation;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.objreader.ModelReader;
import com.cgvsu.objreader.ModelReaderFactory;
import com.cgvsu.objreader.ReaderException;
import com.cgvsu.objwriter.ObjWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class NormalCalculator {
    public static Vector3f calculatePolygonNormal(Polygon polygon, List<Vector3f> vertices) {
        List<Integer> idx = polygon.getVertexIndices();
        if (idx.size() < 3) return new Vector3f(0, 0, 0);

        int i1 = idx.get(0);
        int i2 = idx.get(1);
        int i3 = idx.get(2);

        if (i1 >= vertices.size() || i2 >= vertices.size() || i3 >= vertices.size()) {
            return new Vector3f(0, 0, 0);
        }

        Vector3f v1 = vertices.get(i1);
        Vector3f v2 = vertices.get(i2);
        Vector3f v3 = vertices.get(i3);

        Vector3f edge1 = v2.subtract(v1);
        Vector3f edge2 = v3.subtract(v1);
        Vector3f normal = edge1.cross(edge2);


        if (normal.length() < 1e-6f) {
            float ref = (float)(1.0 / Math.sqrt(3.0));
            normal = new Vector3f(ref, ref, ref);
        } else {
            normal = normal.normalize();
        }
        return normal;
    }
    public static boolean isRightHanded(Vector3f v1, Vector3f v2, Vector3f v3) {

        Vector3f edge1 = v2.subtract(v1);
        Vector3f edge2 = v3.subtract(v1);

        Vector3f normal = edge1.cross(edge2);
        Vector3f reference = new Vector3f(0, 1, 0);

        return normal.dot(reference) >= 0;
    }
}

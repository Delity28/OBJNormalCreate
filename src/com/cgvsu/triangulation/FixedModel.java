package com.cgvsu.triangulation;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;
import java.util.List;

public class FixedModel extends Model {
    public ArrayList<Vector3f> vertices = new ArrayList<Vector3f>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<Vector2f>();
    public ArrayList<Vector3f> normals = new ArrayList<Vector3f>();
    public ArrayList<Polygon> polygons = new ArrayList();
    public FixedModel(Model originalModel) {
        this.vertices = new ArrayList<>(originalModel.vertices);
        this.textureVertices = new ArrayList<>(originalModel.textureVertices);
        this.normals = new ArrayList<>(originalModel.normals);

        List<Polygon> realPolygons = new ArrayList<>();
        for (Polygon p : originalModel.polygons) {
            List<Polygon> temp = TriangulationAlgorithm.triangulate(p);
            realPolygons.addAll(temp);
        }
        this.polygons = new ArrayList<>(realPolygons);
    }

}

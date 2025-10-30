package com.cgvsu.normalCalculation;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;
import java.util.List;

public class ModelReassured extends Model {
    public ArrayList<Vector3f> vertices = new ArrayList<Vector3f>();
    public ArrayList<Vector2f> textureVertices = new ArrayList<Vector2f>();
    public ArrayList<Vector3f> normals = new ArrayList<Vector3f>();
    public List<Polygon> polygons = new ArrayList<Polygon>();
    public ModelReassured(Model model){
        this.vertices = model.vertices;
        this.textureVertices = model.textureVertices;
        this.polygons = model.polygons;
        this.normals = new ArrayList<>(VectorMultiply.calculateVertexNormals(model));
    }

}

package com.cgvsu.objwriter;

import com.cgvsu.math.Vector2f;
import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ObjWriter {
    public static void writeModelToFile(Model model, String fileName) {
        StringBuilder st = new StringBuilder();
        for (int i = 0; i<model.vertices.size(); i++) {
            Vector3f v = model.vertices.get(i);
            st.append("v " + v.getX() + " " + v.getY() + " " + v.getZ() + "\n" );
        }
        for (int i = 0; i<model.textureVertices.size(); i++) {
            Vector2f v = model.textureVertices.get(i);
            st.append("vt " + v.getX() + " " + v.getY()  + "\n" );
        }
        for (int i = 0; i<model.normals.size(); i++) {
            Vector3f v = model.normals.get(i);
            st.append("vn " + v.getX() + " " + v.getY() + " " + v.getZ() + "\n" );
        }
        for (Polygon p: model.polygons){
            st.append("f ");
            for (int i = 0; i < p.getVertexIndices().size(); i++){
                int vIdx = p.getVertexIndices().get(i) + 1;
                Integer vtIdx = p.getTextureVertexIndices().get(i);
                Integer vnIdx = p.getNormalIndices().get(i);
                if (i > 0) st.append(" ");
                if (vtIdx != null && vnIdx != null) {
                    st.append(vIdx + "/" + (vtIdx + 1) + "/" + (vnIdx + 1));
                } else if (vtIdx != null) {
                    st.append(vIdx + "/" + (vtIdx + 1));
                } else if (vnIdx != null) {
                    st.append(vIdx + "//" + (vnIdx + 1));
                } else {
                    st.append(vIdx);
                }
            }
            st.append("\n");
        }
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(st.toString());
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e.getMessage());
        }
    }
//    public static void main(String[] args) {
//        Model model = new Model();
//        Vector3f vector3f = new Vector3f(2, 3, 4);
//        List<Vector3f> vertices = new ArrayList<>();
//        vertices.add(vector3f);
//        model.normals = (ArrayList<Vector3f>) vertices;
//
//    }
}

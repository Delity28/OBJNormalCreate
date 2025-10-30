package com.cgvsu.objreader.validation;


import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReaderException;

public class ModelValidator {
    public static void validate(Model model) throws ObjReaderException {
        if (model.vertices.isEmpty())
            throw new ObjReaderException("No vertices found in model.", -1);

        if (model.polygons.isEmpty())
            throw new ObjReaderException("No polygons found in model.", -1);

        // Проверка диапазонов индексов
        int vertexCount = model.vertices.size();
        int textureCount = model.textureVertices.size();
        int normalCount = model.normals.size();

        model.polygons.forEach(poly -> {
            poly.getVertexIndices().forEach(i -> {
                if (i < 0 || i >= vertexCount)
                    try {
                        throw new ObjReaderException("Vertex index out of range: " + i, -1);
                    } catch (ObjReaderException e) {
                        throw new RuntimeException(e);
                    }
            });
            poly.getTextureVertexIndices().forEach(i -> {
                if (i < 0 || i >= textureCount)
                    try {
                        throw new ObjReaderException("Texture index out of range: " + i, -1);
                    } catch (ObjReaderException e) {
                        throw new RuntimeException(e);
                    }
            });
            poly.getNormalIndices().forEach(i -> {
                if (i < 0 || i >= normalCount)
                    try {
                        throw new ObjReaderException("Normal index out of range: " + i, -1);
                    } catch (ObjReaderException e) {
                        throw new RuntimeException(e);
                    }
            });
        });

        // Проверка на единообразие структуры (UV / Normal у всех)
        boolean hasTextures = model.polygons.stream().anyMatch(p -> !p.getTextureVertexIndices().isEmpty());
        boolean hasNormals = model.polygons.stream().anyMatch(p -> !p.getNormalIndices().isEmpty());

        model.polygons.forEach(p -> {
            if (hasTextures && p.getTextureVertexIndices().isEmpty())
                p.fillMissingTextures();
            if (hasNormals && p.getNormalIndices().isEmpty())
                p.fillMissingNormals();
        });
    }
}


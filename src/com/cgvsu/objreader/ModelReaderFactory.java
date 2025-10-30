package com.cgvsu.objreader;

public class ModelReaderFactory {
    public static ModelReader create(String fileExtension) {
        return switch (fileExtension.toLowerCase()) {
            case "obj" -> new ObjReader();
            // case "stl" -> new StlReader();
            // case "ply" -> new PlyReader();
            default -> throw new IllegalArgumentException("Unsupported format: " + fileExtension);
        };
    }
}


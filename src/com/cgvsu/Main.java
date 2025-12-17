package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.normalCalculation.ModelReassured;
import com.cgvsu.objreader.*;
import com.cgvsu.objwriter.ObjWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException, ReaderException {

        Path fileName = Path.of("D:\\SecondProject\\Task3\\ObjReaderInitial\\src\\com\\cgvsu\\Penguin.obj");
        String fileContent = Files.readString(fileName);

        System.out.println("Loading model ...");
        ModelReader reader = ModelReaderFactory.create("obj");
        Model model = reader.read(fileContent);
        ModelReassured reassured = new ModelReassured(model);
//        System.out.println("Vertices: " + model.vertices.size());
//        System.out.println("Texture vertices: " + model.textureVertices.size());
//        System.out.println("Normals: " + model.normals.size());
//        System.out.println("Polygons: " + model.polygons.size());
        String resultFileName = fileName.toString().replace(".obj", "_result.obj");

        ObjWriter.writeModelToFile(model, resultFileName);
        //ObjWriter.writeModelToFile(reassured, resultFileName);
    }
}

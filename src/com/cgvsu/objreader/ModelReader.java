package com.cgvsu.objreader;

import com.cgvsu.model.Model;

public interface ModelReader {
    Model read(String fileContent) throws ReaderException;
}

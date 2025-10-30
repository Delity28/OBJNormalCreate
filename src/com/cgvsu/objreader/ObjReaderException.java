package com.cgvsu.objreader;

public class ObjReaderException extends ReaderException {
    public ObjReaderException(String message, int line) {
        super("[OBJ] " + message, line);
    }
}
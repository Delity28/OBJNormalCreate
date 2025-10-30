package com.cgvsu.objreader;

public class ReaderException extends Exception{
    private final int line;

    public ReaderException(String message, int line) {
        super(message + (line >= 0 ? " (line " + line + ")" : ""));
        this.line = line;
    }

    public int getLine() {
        return line;
    }
}

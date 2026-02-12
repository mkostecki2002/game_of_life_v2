package org.example.dao;

import org.example.exceptions.GameOfLifeDatabaseException;
import org.example.exceptions.GameOfLifeFileException;

import java.io.Serializable;

public interface Dao<T> extends AutoCloseable, Serializable {
    T read() throws GameOfLifeFileException, GameOfLifeDatabaseException;

    void write(T obj) throws GameOfLifeFileException, GameOfLifeDatabaseException;
}


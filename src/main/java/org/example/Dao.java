package org.example;

import java.io.Serializable;

public interface Dao<T> extends AutoCloseable, Serializable {
    T read();

    void write(T obj);
}


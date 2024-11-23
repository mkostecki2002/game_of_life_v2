package org.example;

import java.io.*;

public interface Dao<T> extends AutoCloseable, Serializable {
    T read();
    void write(T obj);
}

class FileGameOfLifeBoardDao implements Dao<GameOfLifeBoard> {
    String fileName;
    public FileGameOfLifeBoardDao(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public GameOfLifeBoard read() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (GameOfLifeBoard) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void write(GameOfLifeBoard obj) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(obj);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void close() {};
}

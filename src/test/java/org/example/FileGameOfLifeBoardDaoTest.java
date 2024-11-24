package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


class FileGameOfLifeBoardDaoTest {
    GameOfLifeBoardDaoFactory factory = new GameOfLifeBoardDaoFactory();

    @Test
    void writeAndReadTest(){
        Path pathOfTestData = Paths.get("src","test","resources","testFileGameOfLifeBoard.dat");

        FileGameOfLifeBoardDao dao = factory.getFileGameOfLifeBoardDao(pathOfTestData.toString());
        FileGameOfLifeBoardDao daoNotExisting = factory.getFileGameOfLifeBoardDao("src/test/resources/neverExist.dat");

        GameOfLifeBoard golb1 = new GameOfLifeBoard(3,3,new PlainGameOfLifeSimulator());
        dao.write(golb1);

        //Expect that dao.close() won't change anything
        dao.close();
        GameOfLifeBoard golb2 = dao.read();

        //golb1 and golb2 should be equal
        Assertions.assertEquals(golb1,golb2);
        Assertions.assertThrows(Exception.class,daoNotExisting::read);

        pathOfTestData.toFile().setReadOnly();

        //Expect access denied
        Assertions.assertThrows(Exception.class,()-> dao.write(golb2));

        pathOfTestData.toFile().setWritable(true);
        pathOfTestData.toFile().setExecutable(true);

        Assertions.assertDoesNotThrow(() -> Files.deleteIfExists(pathOfTestData));
    }
}
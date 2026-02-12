package org.example.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GameOfLifeControllerException extends GameOfLifeException {
    private static final Logger logger = LoggerFactory.getLogger(GameOfLifeControllerException.class);

    public GameOfLifeControllerException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public String getMessageKey() {
        logger.info("Message key");
        return super.getMessageKey();
    }
}

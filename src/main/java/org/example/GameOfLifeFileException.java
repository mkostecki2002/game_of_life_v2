package org.example;

public class GameOfLifeFileException extends GameOfLifeException {
    private final Object[] messageArgs;

    public GameOfLifeFileException(String messageKey, Throwable cause, Object[] messageArgs) {
        super(messageKey,cause);
        this.messageArgs = messageArgs;
    }

    @Override
    public String getMessageKey() {
        return super.getMessageKey();
    }

    public Object[] getMessageArgs() {
        return messageArgs;
    }
}

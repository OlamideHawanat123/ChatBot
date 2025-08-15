package org.olamide.rokbot.Exceptions;

public class PasswordSizeException extends RuntimeException {
    public PasswordSizeException(String message) {
        super(message);
    }
}

package com.davgeoand.api.exception;

public class ServiceException {
    public static class MissingPropertyException extends NullPointerException {
        public MissingPropertyException(String property) {
            super("Missing property: " + property);
        }
    }

    public static class IdNotExistException extends NullPointerException {
        public IdNotExistException(String id) {
            super("Id does not exist: " + id);
        }

        public IdNotExistException(long id) {
            super("Id does not exist: " + id);
        }
    }

    public static class IdMismatchException extends RuntimeException {
        public IdMismatchException(String string) {
            super(string);
        }
    }
}
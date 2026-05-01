package com.corovinus.technicaltask.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }

    public static EntityNotFoundException hotel(Long id) {
        return new EntityNotFoundException("Hotel with id " + id + " not found");
    }
}

package com.fahami.cda.exception;

public class EmptyCollectionException extends Exception {
    // Création des constructeurs vide et plein
    public EmptyCollectionException() {
        super(); // hériter du constructeur du parent Exception
    }

    public EmptyCollectionException(String message) {
        super(message); // hériter du constructeur du parent Exception
    }
}

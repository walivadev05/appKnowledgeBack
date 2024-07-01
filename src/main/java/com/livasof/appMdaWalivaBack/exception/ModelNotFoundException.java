package com.livasof.appMdaWalivaBack.exception;

import javax.management.ConstructorParameters;
import java.lang.reflect.Constructor;

public class ModelNotFoundException extends RuntimeException{

    public ModelNotFoundException(String message) {
        super(message);
    }



}

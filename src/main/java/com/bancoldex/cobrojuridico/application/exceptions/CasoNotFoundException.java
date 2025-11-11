/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.exceptions;

public class CasoNotFoundException
extends RuntimeException {
    public CasoNotFoundException(String casoId) {
        super("Caso no encontrado: " + casoId);
    }

    public CasoNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}


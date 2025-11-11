/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.exceptions;

import java.util.List;

public class ValidationException
extends RuntimeException {
    private final List<String> errores;

    public ValidationException(List<String> errores) {
        super("Errores de validaci\u00f3n: " + String.join((CharSequence)", ", errores));
        this.errores = errores;
    }

    public List<String> getErrores() {
        return this.errores;
    }
}


/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.ports;

import java.util.Map;

public interface AuthServicePort {
    public Map<String, Object> forwardRequest(String var1, String var2, Object var3, String var4);

    public boolean validateUserToken(String var1);

    public Map<String, Object> validateAndGetUserInfo(String var1);
}


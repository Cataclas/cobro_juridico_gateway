/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.ports;

import java.util.Map;

public interface BackendServicePort {
    public Map<String, Object> forwardRequest(String var1, String var2, Object var3, String var4);
    
    public Map<String, Object> forwardRequest(String var1, String var2, Object var3, String var4, String var5);
    
    public Map<String, Object> forwardMultipartRequest(String var1, String var2, org.springframework.web.multipart.MultipartFile var3, Map<String, Object> var4, String var5, String var6);
    
    public org.springframework.core.io.Resource forwardDownloadRequest(String var1, String var2);

    public void updateCaso(String var1, Map<String, Object> var2);

    public void updateContraparte(String var1, Object var2);

    public void updateAvalista(String var1, Object var2);

    public String createAvalista(Object var1);

    public void associateAvalistaToCaso(String var1, String var2);

    public void updateContrato(String var1, Object var2);

    public String createContrato(Object var1);

    public void associateContratoToCaso(String var1, String var2);

    public void updateEtapaCaso(String var1, Map<String, Object> var2);

    public void updateValorCampoEtapa(String var1, Map<String, Object> var2);

    public void createDocumentoEtapa(Map<String, Object> var1);
}


package org.apache.http.impl.auth;

/* JADX INFO: loaded from: classes7.dex */
public interface NTLMEngine {
    String generateType1Msg(String r3, String r4) throws NTLMEngineException;

    String generateType3Msg(String r3, String r4, String r5, String r6, String r7) throws NTLMEngineException;
}

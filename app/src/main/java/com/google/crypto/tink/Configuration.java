package com.google.crypto.tink;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public interface Configuration {
    default Key a(Parameters r3, Integer r4) {
        throw new GeneralSecurityException("createKey is unimplemented");
    }

    default Object b(KeysetHandleInterface r3, Class r4) {
        throw new GeneralSecurityException("createPrimitive is unimplemented");
    }

    default Object c(Class r3) {
        return null;
    }
}

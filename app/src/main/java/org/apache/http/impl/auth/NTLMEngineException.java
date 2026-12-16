package org.apache.http.impl.auth;

import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthenticationException;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NTLMEngineException extends AuthenticationException {
    private static final long serialVersionUID = 6027981323731768824L;

    public NTLMEngineException() {
    }

    public NTLMEngineException(String r3) {
        super(r3);
    }

    public NTLMEngineException(String r3, Throwable r4) {
        super(r3, r4);
    }
}

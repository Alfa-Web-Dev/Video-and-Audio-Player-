package org.apache.http.impl.auth;

import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class UnsupportedDigestAlgorithmException extends RuntimeException {
    private static final long serialVersionUID = 319558534317118022L;

    public UnsupportedDigestAlgorithmException() {
    }

    public UnsupportedDigestAlgorithmException(String r3) {
        super(r3);
    }

    public UnsupportedDigestAlgorithmException(String r3, Throwable r4) {
        super(r3, r4);
    }
}

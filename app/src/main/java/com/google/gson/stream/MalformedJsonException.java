package com.google.gson.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class MalformedJsonException extends IOException {
    private static final long serialVersionUID = 1;

    public MalformedJsonException(String r3) {
        super(r3);
    }

    public MalformedJsonException(String r3, Throwable r4) {
        super(r3, r4);
    }

    public MalformedJsonException(Throwable r3) {
        super(r3);
    }
}

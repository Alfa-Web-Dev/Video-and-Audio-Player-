package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class JsonProcessingException extends IOException {
    static final long serialVersionUID = 123;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected JsonLocation f31816a;

    protected JsonProcessingException(String r3, JsonLocation r4, Throwable r5) {
        super(r3);
        if (r5 == null) goto L5;
        initCause(r5);
    L5:
        this.f31816a = r4;
    }

    public JsonLocation d() {
        return this.f31816a;
    }

    protected String g() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String r3 = super.getMessage();
        if (r3 != null) goto L5;
        r3 = "N/A";
    L5:
        JsonLocation r4 = d();
        String r5 = g();
        if (r4 != null) goto L10;
        if (r5 != null) goto L10;
        return r3;
    L10:
        StringBuilder r6 = new StringBuilder(100);
        r6.append(r3);
        if (r5 == null) goto L13;
        r6.append(r5);
    L13:
        if (r4 == null) goto L16;
        r6.append('\n');
        r6.append(" at ");
        r6.append(r4.toString());
    L16:
        return r6.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    protected JsonProcessingException(String r3, JsonLocation r4) {
        this(r3, r4, null);
    }
}

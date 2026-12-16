package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;

/* JADX INFO: loaded from: classes3.dex */
public class JsonParserSequence extends JsonParserDelegate {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final JsonParser[] f32081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f32082d;

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser
    public JsonToken H() {
        JsonToken r3 = this.f32080b.H();
        if (r3 == null) goto L6;
        return r3;
    L6:
        if (J() == false) goto L10;
        JsonToken r4 = this.f32080b.H();
        if (r4 == null) goto L6;
        return r4;
    L10:
        return null;
    }

    protected boolean J() {
        int r3 = this.f32082d;
        JsonParser[] r4 = this.f32081c;
        if (r3 < r4.length) goto L6;
        return false;
    L6:
        this.f32082d = r3 + 1;
        this.f32080b = r4[r3];
        return true;
    }

    @Override // com.fasterxml.jackson.core.util.JsonParserDelegate, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    L2:
        this.f32080b.close();
        if (J() == true) goto L2;
    }
}

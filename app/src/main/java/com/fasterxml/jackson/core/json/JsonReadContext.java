package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.io.CharTypes;
import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonReadContext extends JsonStreamContext {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final JsonReadContext f31964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f31965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f31966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f31967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected JsonReadContext f31968g;

    public JsonReadContext(JsonReadContext r3, int r4, int r5, int r6) {
        this.f31968g = null;
        this.f31817a = r4;
        this.f31964c = r3;
        this.f31965d = r5;
        this.f31966e = r6;
        this.f31818b = -1;
    }

    public static JsonReadContext i() {
        return new JsonReadContext(null, 0, 1, 0);
    }

    public JsonReadContext g(int r3, int r4) {
        JsonReadContext r5 = this.f31968g;
        if (r5 != null) goto L6;
        JsonReadContext r6 = new JsonReadContext(this, 1, r3, r4);
        this.f31968g = r6;
        return r6;
    L6:
        r5.n(1, r3, r4);
        return r5;
    }

    public JsonReadContext h(int r3, int r4) {
        JsonReadContext r5 = this.f31968g;
        if (r5 != null) goto L6;
        JsonReadContext r6 = new JsonReadContext(this, 2, r3, r4);
        this.f31968g = r6;
        return r6;
    L6:
        r5.n(2, r3, r4);
        return r5;
    }

    public boolean j() {
        int r3 = this.f31818b + 1;
        this.f31818b = r3;
        if (this.f31817a == 0) goto L6;
        if (r3 <= 0) goto L8;
        return true;
    L8:
        return false;
    L6:
        return false;
    }

    public String k() {
        return this.f31967f;
    }

    public JsonReadContext l() {
        return this.f31964c;
    }

    public JsonLocation m(Object r7) {
        return new JsonLocation(r7, -1, this.f31965d, this.f31966e);
    }

    protected void n(int r3, int r4, int r5) {
        this.f31817a = r3;
        this.f31818b = -1;
        this.f31965d = r4;
        this.f31966e = r5;
        this.f31967f = null;
    }

    public void o(String r3) {
        this.f31967f = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder(64);
        int r4 = this.f31817a;
        if (r4 != 0) goto L5;
        r3.append("/");
    L17:
        return r3.toString();
    L5:
        if (r4 != 1) goto L7;
        r3.append('[');
        r3.append(a());
        r3.append(']');
        goto L17
    L7:
        if (r4 != 2) goto L17;
        r3.append('{');
        if (this.f31967f == null) goto L12;
        r3.append(TokenParser.DQUOTE);
        CharTypes.a(r3, this.f31967f);
        r3.append(TokenParser.DQUOTE);
    L13:
        r3.append('}');
        goto L17
    L12:
        r3.append('?');
        goto L13
    }
}

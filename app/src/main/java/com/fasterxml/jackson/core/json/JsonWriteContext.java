package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonStreamContext;
import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes3.dex */
public class JsonWriteContext extends JsonStreamContext {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final JsonWriteContext f31969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f31970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected JsonWriteContext f31971e;

    protected JsonWriteContext(int r3, JsonWriteContext r4) {
        this.f31971e = null;
        this.f31817a = r3;
        this.f31969c = r4;
        this.f31818b = -1;
    }

    public static JsonWriteContext j() {
        return new JsonWriteContext(0, null);
    }

    private JsonWriteContext l(int r3) {
        this.f31817a = r3;
        this.f31818b = -1;
        this.f31970d = null;
        return this;
    }

    protected final void g(StringBuilder r3) {
        int r4 = this.f31817a;
        if (r4 != 2) goto L11;
        r3.append('{');
        if (this.f31970d == null) goto L7;
        r3.append(TokenParser.DQUOTE);
        r3.append(this.f31970d);
        r3.append(TokenParser.DQUOTE);
    L8:
        r3.append('}');
        return;
    L7:
        r3.append('?');
        goto L8
    L11:
        if (r4 != 1) goto L14;
        r3.append('[');
        r3.append(a());
        r3.append(']');
        return;
    L14:
        r3.append("/");
    }

    public final JsonWriteContext h() {
        JsonWriteContext r3 = this.f31971e;
        if (r3 != null) goto L7;
        JsonWriteContext r4 = new JsonWriteContext(1, this);
        this.f31971e = r4;
        return r4;
    L7:
        return r3.l(1);
    }

    public final JsonWriteContext i() {
        JsonWriteContext r3 = this.f31971e;
        if (r3 != null) goto L7;
        JsonWriteContext r4 = new JsonWriteContext(2, this);
        this.f31971e = r4;
        return r4;
    L7:
        return r3.l(2);
    }

    public final JsonWriteContext k() {
        return this.f31969c;
    }

    public final int m(String r4) {
        if (this.f31817a == 2) goto L5;
        return 4;
    L5:
        if (this.f31970d == null) goto L7;
        return 4;
    L7:
        this.f31970d = r4;
        if (this.f31818b >= 0) goto L11;
        return 0;
    L11:
        return 1;
    }

    public final int n() {
        int r3 = this.f31817a;
        if (r3 != 2) goto L11;
        if (this.f31970d != null) goto L8;
        return 5;
    L8:
        this.f31970d = null;
        this.f31818b++;
        return 2;
    L11:
        if (r3 != 1) goto L16;
        int r4 = this.f31818b;
        this.f31818b = r4 + 1;
        if (r4 >= 0) goto L15;
        return 0;
    L15:
        return 1;
    L16:
        int r5 = this.f31818b + 1;
        this.f31818b = r5;
        if (r5 != 0) goto L19;
        return 0;
    L19:
        return 3;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder(64);
        g(r3);
        return r3.toString();
    }
}

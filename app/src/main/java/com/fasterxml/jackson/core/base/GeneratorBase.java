package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.json.JsonWriteContext;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GeneratorBase extends JsonGenerator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ObjectCodec f31843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f31844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f31845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected JsonWriteContext f31846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f31847f;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.base.GeneratorBase$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31848a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f31849b = null;

        static {
            int[] r3 = new int[JsonToken.values().length];
            f31849b = r3;
            r3[JsonToken.f31820e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L24
        L58:
            f31849b[JsonToken.f31821f.ordinal()] = 2;     // Catch: NoSuchFieldError -> L25
        L42:
            f31849b[JsonToken.f31822g.ordinal()] = 3;     // Catch: NoSuchFieldError -> L26
        L56:
            f31849b[JsonToken.f31823h.ordinal()] = 4;     // Catch: NoSuchFieldError -> L27
        L60:
            f31849b[JsonToken.f31824i.ordinal()] = 5;     // Catch: NoSuchFieldError -> L28
        L44:
            f31849b[JsonToken.f31826k.ordinal()] = 6;     // Catch: NoSuchFieldError -> L29
        L48:
            f31849b[JsonToken.f31827l.ordinal()] = 7;     // Catch: NoSuchFieldError -> L30
        L68:
            f31849b[JsonToken.f31828m.ordinal()] = 8;     // Catch: NoSuchFieldError -> L31
        L40:
            f31849b[JsonToken.f31829n.ordinal()] = 9;     // Catch: NoSuchFieldError -> L32
        L64:
            f31849b[JsonToken.f31830o.ordinal()] = 10;     // Catch: NoSuchFieldError -> L33
        L66:
            f31849b[JsonToken.f31831p.ordinal()] = 11;     // Catch: NoSuchFieldError -> L34
        L52:
            f31849b[JsonToken.f31825j.ordinal()] = 12;     // Catch: NoSuchFieldError -> L35
        L18:
            int[] r4 = new int[JsonParser.NumberType.values().length];
            f31848a = r4;
            r4[JsonParser.NumberType.f31809a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L36
        L46:
            f31848a[JsonParser.NumberType.f31811c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L37
        L50:
            f31848a[JsonParser.NumberType.f31814f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L38
        L62:
            f31848a[JsonParser.NumberType.f31812d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L39
            return;
        }
    }

    protected GeneratorBase(int r3, ObjectCodec r4) {
        this.f31844c = r3;
        this.f31846e = JsonWriteContext.j();
        this.f31843b = r4;
        this.f31845d = a0(JsonGenerator.Feature.f31785g);
    }

    protected void U() {
        throw new RuntimeException("Internal error: should never end up through this code path");
    }

    protected void V(String r3) {
        throw new JsonGenerationException(r3);
    }

    public final JsonWriteContext X() {
        return this.f31846e;
    }

    public final boolean a0(JsonGenerator.Feature r3) {
        int r4 = this.f31844c;
        if ((r3.i() & r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f31847f = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public JsonGenerator h() {
        if (d() == null) goto L6;
        return this;
    L6:
        return e(new DefaultPrettyPrinter());
    }
}

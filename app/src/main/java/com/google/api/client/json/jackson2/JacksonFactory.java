package com.google.api.client.json.jackson2;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.util.Preconditions;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class JacksonFactory extends JsonFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.fasterxml.jackson.core.JsonFactory f35326a;

    /* JADX INFO: renamed from: com.google.api.client.json.jackson2.JacksonFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35327a = null;

        static {
            int[] r3 = new int[JsonToken.values().length];
            f35327a = r3;
            r3[JsonToken.f31823h.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L28:
            f35327a[JsonToken.f31822g.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L34:
            f35327a[JsonToken.f31821f.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L46:
            f35327a[JsonToken.f31820e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L30:
            f35327a[JsonToken.f31830o.ordinal()] = 5;     // Catch: NoSuchFieldError -> L19
        L36:
            f35327a[JsonToken.f31829n.ordinal()] = 6;     // Catch: NoSuchFieldError -> L20
        L40:
            f35327a[JsonToken.f31831p.ordinal()] = 7;     // Catch: NoSuchFieldError -> L21
        L42:
            f35327a[JsonToken.f31826k.ordinal()] = 8;     // Catch: NoSuchFieldError -> L22
        L26:
            f35327a[JsonToken.f31828m.ordinal()] = 9;     // Catch: NoSuchFieldError -> L23
        L32:
            f35327a[JsonToken.f31827l.ordinal()] = 10;     // Catch: NoSuchFieldError -> L24
        L38:
            f35327a[JsonToken.f31824i.ordinal()] = 11;     // Catch: NoSuchFieldError -> L25
            return;
        }
    }

    static class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final JacksonFactory f35328a = null;

        static {
            f35328a = new JacksonFactory();
        }
    }

    public JacksonFactory() {
        com.fasterxml.jackson.core.JsonFactory r3 = new com.fasterxml.jackson.core.JsonFactory();
        this.f35326a = r3;
        r3.m(JsonGenerator.Feature.f31782d, false);
    }

    static com.google.api.client.json.JsonToken c(JsonToken r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        switch(AnonymousClass1.f35327a[r3.ordinal()]) {
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L22;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L14;
            case 10: goto L12;
            case 11: goto L10;
            default: goto L8;
        };
    L8:
        return com.google.api.client.json.JsonToken.f35324l;
    L10:
        return com.google.api.client.json.JsonToken.f35317e;
    L12:
        return com.google.api.client.json.JsonToken.f35319g;
    L14:
        return com.google.api.client.json.JsonToken.f35320h;
    L16:
        return com.google.api.client.json.JsonToken.f35318f;
    L18:
        return com.google.api.client.json.JsonToken.f35323k;
    L20:
        return com.google.api.client.json.JsonToken.f35321i;
    L22:
        return com.google.api.client.json.JsonToken.f35322j;
    L24:
        return com.google.api.client.json.JsonToken.f35315c;
    L26:
        return com.google.api.client.json.JsonToken.f35316d;
    L28:
        return com.google.api.client.json.JsonToken.f35313a;
    L30:
        return com.google.api.client.json.JsonToken.f35314b;
    }

    public static JacksonFactory d() {
        return InstanceHolder.f35328a;
    }

    @Override // com.google.api.client.json.JsonFactory
    public com.google.api.client.json.JsonGenerator createJsonGenerator(OutputStream r3, Charset r4) {
        return new JacksonGenerator(this, this.f35326a.n(r3, JsonEncoding.f31753c));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(Reader r3) {
        Preconditions.d(r3);
        return new JacksonParser(this, this.f35326a.p(r3));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(InputStream r3) {
        Preconditions.d(r3);
        return new JacksonParser(this, this.f35326a.o(r3));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(InputStream r3, Charset r4) {
        Preconditions.d(r3);
        return new JacksonParser(this, this.f35326a.o(r3));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(String r3) {
        Preconditions.d(r3);
        return new JacksonParser(this, this.f35326a.q(r3));
    }
}

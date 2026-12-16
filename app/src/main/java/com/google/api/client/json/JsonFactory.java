package com.google.api.client.json;

import com.google.api.client.util.Charsets;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JsonFactory {
    public JsonFactory() {
    }

    private ByteArrayOutputStream a(Object r3, boolean r4) {
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        JsonGenerator r6 = createJsonGenerator(r5, Charsets.f35525a);
        if (r4 == false) goto L5;
        r6.enablePrettyPrint();
    L5:
        r6.serialize(r3);
        r6.flush();
        return r5;
    }

    private String b(Object r3, boolean r4) {
        return a(r3, r4).toString("UTF-8");
    }

    public abstract JsonGenerator createJsonGenerator(OutputStream r3, Charset r4);

    public final JsonObjectParser createJsonObjectParser() {
        return new JsonObjectParser(this);
    }

    public abstract JsonParser createJsonParser(InputStream r3);

    public abstract JsonParser createJsonParser(InputStream r3, Charset r4);

    public abstract JsonParser createJsonParser(Reader r3);

    public abstract JsonParser createJsonParser(String r3);

    public final <T> T fromInputStream(InputStream r3, Class<T> r4) throws IOException {
        return (T) createJsonParser(r3).parseAndClose(r4);
    }

    public final <T> T fromReader(Reader r3, Class<T> r4) throws IOException {
        return (T) createJsonParser(r3).parseAndClose(r4);
    }

    public final <T> T fromString(String r3, Class<T> r4) throws IOException {
        return (T) createJsonParser(r3).parse(r4);
    }

    public final byte[] toByteArray(Object r3) throws IOException {
        return a(r3, false).toByteArray();
    }

    public final String toPrettyString(Object r3) throws IOException {
        return b(r3, true);
    }

    public final String toString(Object r3) throws IOException {
        return b(r3, false);
    }

    public final <T> T fromInputStream(InputStream r3, Charset r4, Class<T> r5) throws IOException {
        return (T) createJsonParser(r3, r4).parseAndClose(r5);
    }
}

package com.google.gson;

import com.google.errorprone.annotations.InlineMe;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonParser {
    @Deprecated
    public JsonParser() {
    }

    public static JsonElement parseReader(Reader r3) throws JsonIOException, JsonSyntaxException {
        JsonReader r4 = new JsonReader(r3);     // Catch: IOException -> L10 Throwable -> L13
        JsonElement r5 = parseReader(r4);     // Catch: IOException -> L10 Throwable -> L13
        if (r5.isJsonNull() == false) goto L5;
    L9:
        return r5;
    L5:
        if (r4.peek() == JsonToken.END_DOCUMENT) goto L9;
        throw new JsonSyntaxException("Did not consume the entire document.");     // Catch: IOException -> L10 Throwable -> L13
    L13:
        e = move-exception;
        throw new JsonSyntaxException(e);
    L10:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public static JsonElement parseString(String r3) throws JsonSyntaxException {
        return parseReader(new StringReader(r3));
    }

    @InlineMe
    @Deprecated
    public JsonElement parse(String r3) throws JsonSyntaxException {
        return parseString(r3);
    }

    @InlineMe
    @Deprecated
    public JsonElement parse(Reader r3) throws JsonIOException, JsonSyntaxException {
        return parseReader(r3);
    }

    @InlineMe
    @Deprecated
    public JsonElement parse(JsonReader r3) throws JsonIOException, JsonSyntaxException {
        return parseReader(r3);
    }

    public static JsonElement parseReader(JsonReader r5) throws JsonIOException, JsonSyntaxException {
        Strictness r3 = r5.getStrictness();
        if (r3 != Strictness.LEGACY_STRICT) goto L17;
        r5.setStrictness(Strictness.LENIENT);
    L17:
        JsonElement r4 = Streams.parse(r5);     // Catch: Throwable -> L8 Throwable -> L10 StackOverflowError -> L12
        r5.setStrictness(r3);
        return r4;
    L8:
        th = move-exception;
        r5.setStrictness(r3);
        throw th;
    L10:
        e = move-exception;
        throw new JsonParseException("Failed parsing JSON source: " + r5 + " to Json", e);     // Catch: Throwable -> L8
    }
}

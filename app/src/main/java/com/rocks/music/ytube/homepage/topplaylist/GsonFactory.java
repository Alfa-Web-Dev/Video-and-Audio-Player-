package com.rocks.music.ytube.homepage.topplaylist;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.JsonParser;
import com.google.api.client.util.Beta;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes6.dex */
public class GsonFactory extends JsonFactory {

    @Beta
    static class InstanceHolder {
        static final GsonFactory INSTANCE = null;

        static {
            INSTANCE = new GsonFactory();
        }

        InstanceHolder() {
        }
    }

    public GsonFactory() {
    }

    @Beta
    public static GsonFactory getDefaultInstance() {
        return InstanceHolder.INSTANCE;
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonGenerator createJsonGenerator(OutputStream r3, Charset r4) {
        return createJsonGenerator(new OutputStreamWriter(r3, r4));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(InputStream r3) {
        return createJsonParser(new InputStreamReader(r3, StandardCharsets.UTF_8));
    }

    public JsonGenerator createJsonGenerator(Writer r3) {
        return new GsonGenerator(this, new JsonWriter(r3));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(InputStream r3, Charset r4) {
        if (r4 != null) goto L6;
        return createJsonParser(r3);
    L6:
        return createJsonParser(new InputStreamReader(r3, r4));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(String r3) {
        return createJsonParser(new StringReader(r3));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(Reader r3) {
        return new GsonParser(this, new JsonReader(r3));
    }
}

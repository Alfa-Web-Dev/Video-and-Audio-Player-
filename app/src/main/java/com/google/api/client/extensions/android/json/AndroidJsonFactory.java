package com.google.api.client.extensions.android.json;

import android.annotation.TargetApi;
import android.util.JsonReader;
import android.util.JsonWriter;
import com.google.api.client.extensions.android.AndroidUtils;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.json.JsonParser;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Charsets;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@TargetApi(11)
public class AndroidJsonFactory extends JsonFactory {

    @Beta
    static class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final AndroidJsonFactory f35012a = null;

        static {
            f35012a = new AndroidJsonFactory();
        }
    }

    public AndroidJsonFactory() {
        AndroidUtils.a(11);
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonGenerator createJsonGenerator(OutputStream r3, Charset r4) {
        return createJsonGenerator(new OutputStreamWriter(r3, r4));
    }

    @Override // com.google.api.client.json.JsonFactory
    public JsonParser createJsonParser(InputStream r3) {
        return createJsonParser(new InputStreamReader(r3, Charsets.f35525a));
    }

    public JsonGenerator createJsonGenerator(Writer r3) {
        return new AndroidJsonGenerator(this, new JsonWriter(r3));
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
        return new AndroidJsonParser(this, new JsonReader(r3));
    }
}

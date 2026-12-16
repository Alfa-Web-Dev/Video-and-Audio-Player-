package com.google.api.client.json;

import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class JsonObjectParser implements ObjectParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonFactory f35308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f35309b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final JsonFactory f35310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection f35311b;

        public Builder(JsonFactory r3) {
            this.f35311b = Sets.a();
            this.f35310a = (JsonFactory) Preconditions.d(r3);
        }

        public JsonObjectParser a() {
            return new JsonObjectParser(this);
        }

        public Builder b(Collection r3) {
            this.f35311b = r3;
            return this;
        }
    }

    public JsonObjectParser(JsonFactory r3) {
        this(new Builder(r3));
    }

    private void d(JsonParser r4) {
        if (this.f35309b.isEmpty() == false) goto L17;
        return;
    L17:
    L10:
        th = move-exception;
        r4.close();
        throw th;
    L6:
        if (r4.skipToKey(this.f35309b) != null) goto L8;
    L12:
        boolean r3 = false;
    L13:
        Preconditions.c(r3, "wrapper key(s) not found: %s", new Object[]{this.f35309b});     // Catch: Throwable -> L10
        return;
    L8:
        if (r4.getCurrentToken() == JsonToken.f35316d) goto L12;
        r3 = true;
        goto L13
    }

    @Override // com.google.api.client.util.ObjectParser
    public Object a(InputStream r3, Charset r4, Class r5) {
        return e(r3, r4, r5);
    }

    public final JsonFactory b() {
        return this.f35308a;
    }

    public Set c() {
        return Collections.unmodifiableSet(this.f35309b);
    }

    public Object e(InputStream r3, Charset r4, Type r5) {
        JsonParser r6 = this.f35308a.createJsonParser(r3, r4);
        d(r6);
        return r6.parse(r5, true);
    }

    protected JsonObjectParser(Builder r3) {
        this.f35308a = r3.f35310a;
        this.f35309b = new HashSet(r3.f35311b);
    }
}

package com.google.api.client.http.json;

import com.google.api.client.http.AbstractHttpContent;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.util.Preconditions;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class JsonHttpContent extends AbstractHttpContent {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f35305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JsonFactory f35306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f35307e;

    public JsonHttpContent(JsonFactory r3, Object r4) {
        super("application/json; charset=UTF-8");
        this.f35306d = (JsonFactory) Preconditions.d(r3);
        this.f35305c = Preconditions.d(r4);
    }

    public JsonHttpContent f(String r3) {
        this.f35307e = r3;
        return this;
    }

    @Override // com.google.api.client.http.HttpContent, com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r3) {
        JsonGenerator r4 = this.f35306d.createJsonGenerator(r3, d());
        if (this.f35307e == null) goto L5;
        r4.writeStartObject();
        r4.writeFieldName(this.f35307e);
    L5:
        r4.serialize(this.f35305c);
        if (this.f35307e == null) goto L8;
        r4.writeEndObject();
    L8:
        r4.flush();
    }
}

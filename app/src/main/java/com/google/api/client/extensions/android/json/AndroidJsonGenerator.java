package com.google.api.client.extensions.android.json;

import android.annotation.TargetApi;
import android.util.JsonWriter;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.util.Beta;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@TargetApi(11)
class AndroidJsonGenerator extends JsonGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonWriter f35013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AndroidJsonFactory f35014b;

    static final class StringNumber extends Number {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35015a;

        @Override // java.lang.Number
        public double doubleValue() {
            return 0.0d;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return 0.0f;
        }

        @Override // java.lang.Number
        public int intValue() {
            return 0;
        }

        @Override // java.lang.Number
        public long longValue() {
            return 0;
        }

        public String toString() {
            return this.f35015a;
        }
    }

    AndroidJsonGenerator(AndroidJsonFactory r3, JsonWriter r4) {
        this.f35014b = r3;
        this.f35013a = r4;
        r4.setLenient(true);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void enablePrettyPrint() {
        this.f35013a.setIndent("  ");
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void flush() {
        this.f35013a.flush();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeBoolean(boolean r3) {
        this.f35013a.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndArray() {
        this.f35013a.endArray();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndObject() {
        this.f35013a.endObject();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeFieldName(String r3) {
        this.f35013a.name(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNull() {
        this.f35013a.nullValue();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(int r4) {
        this.f35013a.value(r4);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartArray() {
        this.f35013a.beginArray();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartObject() {
        this.f35013a.beginObject();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeString(String r3) {
        this.f35013a.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(long r3) {
        this.f35013a.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigInteger r3) {
        this.f35013a.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(double r3) {
        this.f35013a.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(float r4) {
        this.f35013a.value(r4);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigDecimal r3) {
        this.f35013a.value(r3);
    }
}

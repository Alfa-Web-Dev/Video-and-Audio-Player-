package com.rocks.music.ytube.homepage.topplaylist;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
class GsonGenerator extends JsonGenerator {
    private final GsonFactory factory;
    private final JsonWriter writer;

    static final class StringNumber extends Number {
        private static final long serialVersionUID = 1;
        private final String encodedValue;

        StringNumber(String r3) {
            this.encodedValue = r3;
        }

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
            return this.encodedValue;
        }
    }

    GsonGenerator(GsonFactory r3, JsonWriter r4) {
        this.factory = r3;
        this.writer = r4;
        r4.setLenient(true);
    }

    public void close() throws IOException {
        this.writer.close();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void enablePrettyPrint() throws IOException {
        this.writer.setIndent("  ");
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void flush() throws IOException {
        this.writer.flush();
    }

    public JsonFactory getFactory() {
        return this.factory;
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeBoolean(boolean r3) throws IOException {
        this.writer.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndArray() throws IOException {
        this.writer.endArray();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndObject() throws IOException {
        this.writer.endObject();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeFieldName(String r3) throws IOException {
        this.writer.name(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNull() throws IOException {
        this.writer.nullValue();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(int r4) throws IOException {
        this.writer.value(r4);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartArray() throws IOException {
        this.writer.beginArray();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartObject() throws IOException {
        this.writer.beginObject();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeString(String r3) throws IOException {
        this.writer.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(long r3) throws IOException {
        this.writer.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigInteger r3) throws IOException {
        this.writer.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(double r3) throws IOException {
        this.writer.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(float r3) throws IOException {
        this.writer.value(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigDecimal r3) throws IOException {
        this.writer.value(r3);
    }

    public void writeNumber(String r3) throws IOException {
        this.writer.value(new StringNumber(r3));
    }
}

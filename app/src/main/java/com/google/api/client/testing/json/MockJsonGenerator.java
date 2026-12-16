package com.google.api.client.testing.json;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.util.Beta;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockJsonGenerator extends JsonGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonFactory f35488a;

    MockJsonGenerator(JsonFactory r3) {
        this.f35488a = r3;
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void flush() {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeBoolean(boolean r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndArray() {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndObject() {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeFieldName(String r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNull() {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(double r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartArray() {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartObject() {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeString(String r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(float r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(int r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(long r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigDecimal r3) {
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigInteger r3) {
    }
}

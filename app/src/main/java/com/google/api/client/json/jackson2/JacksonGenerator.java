package com.google.api.client.json.jackson2;

import com.google.api.client.json.JsonGenerator;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
final class JacksonGenerator extends JsonGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.fasterxml.jackson.core.JsonGenerator f35329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JacksonFactory f35330b;

    JacksonGenerator(JacksonFactory r3, com.fasterxml.jackson.core.JsonGenerator r4) {
        this.f35330b = r3;
        this.f35329a = r4;
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void enablePrettyPrint() {
        this.f35329a.h();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void flush() {
        this.f35329a.flush();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeBoolean(boolean r3) {
        this.f35329a.j(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndArray() {
        this.f35329a.k();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeEndObject() {
        this.f35329a.l();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeFieldName(String r3) {
        this.f35329a.m(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNull() {
        this.f35329a.n();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(int r3) {
        this.f35329a.r(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartArray() {
        this.f35329a.K();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeStartObject() {
        this.f35329a.M();
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeString(String r3) {
        this.f35329a.O(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(long r3) {
        this.f35329a.t(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigInteger r3) {
        this.f35329a.B(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(double r3) {
        this.f35329a.p(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(float r3) {
        this.f35329a.q(r3);
    }

    @Override // com.google.api.client.json.JsonGenerator
    public void writeNumber(BigDecimal r3) {
        this.f35329a.y(r3);
    }
}

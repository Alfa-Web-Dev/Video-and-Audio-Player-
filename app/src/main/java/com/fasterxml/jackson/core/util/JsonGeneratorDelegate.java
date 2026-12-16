package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.SerializableString;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class JsonGeneratorDelegate extends JsonGenerator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected JsonGenerator f32079b;

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void B(BigInteger r3) {
        this.f32079b.B(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void D(char r3) {
        this.f32079b.D(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void H(SerializableString r3) {
        this.f32079b.H(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void I(String r3) {
        this.f32079b.I(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void J(char[] r3, int r4, int r5) {
        this.f32079b.J(r3, r4, r5);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void K() {
        this.f32079b.K();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void M() {
        this.f32079b.M();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void O(String r3) {
        this.f32079b.O(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32079b.close();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() {
        this.f32079b.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public JsonGenerator h() {
        this.f32079b.h();
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void j(boolean r3) {
        this.f32079b.j(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void k() {
        this.f32079b.k();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void l() {
        this.f32079b.l();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void m(String r3) {
        this.f32079b.m(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void n() {
        this.f32079b.n();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void p(double r3) {
        this.f32079b.p(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void q(float r3) {
        this.f32079b.q(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void r(int r3) {
        this.f32079b.r(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void t(long r3) {
        this.f32079b.t(r3);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void y(BigDecimal r3) {
        this.f32079b.y(r3);
    }
}

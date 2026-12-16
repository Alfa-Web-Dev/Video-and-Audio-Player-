package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class JsonParserDelegate extends JsonParser {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected JsonParser f32080b;

    @Override // com.fasterxml.jackson.core.JsonParser
    public String B() {
        return this.f32080b.B();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonToken H() {
        return this.f32080b.H();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonParser I() {
        this.f32080b.I();
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32080b.close();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public BigInteger d() {
        return this.f32080b.d();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public byte h() {
        return this.f32080b.h();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonLocation k() {
        return this.f32080b.k();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public String l() {
        return this.f32080b.l();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public JsonToken m() {
        return this.f32080b.m();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public BigDecimal n() {
        return this.f32080b.n();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public double p() {
        return this.f32080b.p();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public float q() {
        return this.f32080b.q();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public int r() {
        return this.f32080b.r();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public long t() {
        return this.f32080b.t();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public short y() {
        return this.f32080b.y();
    }
}

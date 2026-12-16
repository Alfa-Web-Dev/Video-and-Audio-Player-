package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.PrettyPrinter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class MinimalPrettyPrinter implements PrettyPrinter, Serializable {
    private static final long serialVersionUID = -562765100295218442L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f32083a;

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void a(JsonGenerator r3) {
        String r4 = this.f32083a;
        if (r4 == null) goto L6;
        r3.I(r4);
        return;
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void b(JsonGenerator r3) {
        r3.D(',');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void c(JsonGenerator r3) {
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void d(JsonGenerator r3, int r4) {
        r3.D(']');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void f(JsonGenerator r3) {
        r3.D(':');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void g(JsonGenerator r3) {
        r3.D('[');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void h(JsonGenerator r3) {
        r3.D('{');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void i(JsonGenerator r3) {
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void j(JsonGenerator r3) {
        r3.D(',');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    public void k(JsonGenerator r3, int r4) {
        r3.D('}');
    }
}

package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.TextBuffer;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class SegmentedStringWriter extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final TextBuffer f31932a;

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r3) {
        return append(r3);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(char[] r4) {
        this.f31932a.d(r4, 0, r4.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3) {
        return append(r3);
    }

    @Override // java.io.Writer
    public void write(char[] r3, int r4, int r5) {
        this.f31932a.d(r3, r4, r5);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3, int r4, int r5) {
        return append(r3, r4, r5);
    }

    @Override // java.io.Writer
    public void write(int r3) {
        this.f31932a.b((char) r3);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char r3) {
        write(r3);
        return this;
    }

    @Override // java.io.Writer
    public void write(String r4) {
        this.f31932a.c(r4, 0, r4.length());
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence r4) {
        String r5 = r4.toString();
        this.f31932a.c(r5, 0, r5.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(String r3, int r4, int r5) {
        this.f31932a.c(r3, r4, r5);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence r3, int r4, int r5) {
        String r6 = r3.subSequence(r4, r5).toString();
        this.f31932a.c(r6, 0, r6.length());
        return this;
    }
}

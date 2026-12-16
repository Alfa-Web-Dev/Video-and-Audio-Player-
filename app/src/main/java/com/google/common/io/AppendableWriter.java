package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
class AppendableWriter extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Appendable f37541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37542b;

    AppendableWriter(Appendable r3) {
        this.f37541a = (Appendable) Preconditions.t(r3);
    }

    private void d() {
        if (this.f37542b == true) goto L6;
        return;
    L6:
        throw new IOException("Cannot write to a closed writer.");
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r3) {
        return append(r3);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f37542b = true;
        Appendable r3 = this.f37541a;
        if ((r3 instanceof Closeable) == false) goto L6;
        ((Closeable) r3).close();
        return;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        d();
        Appendable r3 = this.f37541a;
        if ((r3 instanceof Flushable) == false) goto L6;
        ((Flushable) r3).flush();
        return;
    }

    @Override // java.io.Writer
    public void write(char[] r3, int r4, int r5) {
        d();
        this.f37541a.append(new String(r3, r4, r5));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3) {
        return append(r3);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3, int r4, int r5) {
        return append(r3, r4, r5);
    }

    @Override // java.io.Writer
    public void write(int r3) {
        d();
        this.f37541a.append((char) r3);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char r3) {
        d();
        this.f37541a.append(r3);
        return this;
    }

    @Override // java.io.Writer
    public void write(String r3) {
        Preconditions.t(r3);
        d();
        this.f37541a.append(r3);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence r3) {
        d();
        this.f37541a.append(r3);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence r3, int r4, int r5) {
        d();
        this.f37541a.append(r3, r4, r5);
        return this;
    }

    @Override // java.io.Writer
    public void write(String r3, int r4, int r5) {
        Preconditions.t(r3);
        d();
        this.f37541a.append(r3, r4, r5 + r4);
    }
}

package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.TextBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class IOContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f31898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected JsonEncoding f31899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f31900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final BufferRecycler f31901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected byte[] f31902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f31903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected byte[] f31904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected char[] f31905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected char[] f31906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected char[] f31907j;

    public IOContext(BufferRecycler r3, Object r4, boolean r5) {
        this.f31902e = null;
        this.f31903f = null;
        this.f31904g = null;
        this.f31905h = null;
        this.f31906i = null;
        this.f31907j = null;
        this.f31901d = r3;
        this.f31898a = r4;
        this.f31900c = r5;
    }

    public char[] a() {
        if (this.f31906i != null) goto L7;
        char[] r3 = this.f31901d.b(BufferRecycler.CharBufferType.f32056c);
        this.f31906i = r3;
        return r3;
    L7:
        throw new IllegalStateException("Trying to call allocConcatBuffer() second time");
    }

    public byte[] b() {
        if (this.f31902e != null) goto L7;
        byte[] r3 = this.f31901d.a(BufferRecycler.ByteBufferType.f32049b);
        this.f31902e = r3;
        return r3;
    L7:
        throw new IllegalStateException("Trying to call allocReadIOBuffer() second time");
    }

    public char[] c() {
        if (this.f31905h != null) goto L7;
        char[] r3 = this.f31901d.b(BufferRecycler.CharBufferType.f32055b);
        this.f31905h = r3;
        return r3;
    L7:
        throw new IllegalStateException("Trying to call allocTokenBuffer() second time");
    }

    public byte[] d() {
        if (this.f31903f != null) goto L7;
        byte[] r3 = this.f31901d.a(BufferRecycler.ByteBufferType.f32050c);
        this.f31903f = r3;
        return r3;
    L7:
        throw new IllegalStateException("Trying to call allocWriteEncodingBuffer() second time");
    }

    public TextBuffer e() {
        return new TextBuffer(this.f31901d);
    }

    public JsonEncoding f() {
        return this.f31899b;
    }

    public Object g() {
        return this.f31898a;
    }

    public boolean h() {
        return this.f31900c;
    }

    public void i(char[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 != this.f31906i) goto L8;
        this.f31906i = null;
        this.f31901d.g(BufferRecycler.CharBufferType.f32056c, r3);
        return;
    L8:
        throw new IllegalArgumentException("Trying to release buffer not owned by the context");
    }

    public void j(char[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 != this.f31907j) goto L8;
        this.f31907j = null;
        this.f31901d.g(BufferRecycler.CharBufferType.f32058e, r3);
        return;
    L8:
        throw new IllegalArgumentException("Trying to release buffer not owned by the context");
    }

    public void k(byte[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 != this.f31902e) goto L8;
        this.f31902e = null;
        this.f31901d.f(BufferRecycler.ByteBufferType.f32049b, r3);
        return;
    L8:
        throw new IllegalArgumentException("Trying to release buffer not owned by the context");
    }

    public void l(char[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 != this.f31905h) goto L8;
        this.f31905h = null;
        this.f31901d.g(BufferRecycler.CharBufferType.f32055b, r3);
        return;
    L8:
        throw new IllegalArgumentException("Trying to release buffer not owned by the context");
    }

    public void m(byte[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3 != this.f31903f) goto L8;
        this.f31903f = null;
        this.f31901d.f(BufferRecycler.ByteBufferType.f32050c, r3);
        return;
    L8:
        throw new IllegalArgumentException("Trying to release buffer not owned by the context");
    }

    public void n(JsonEncoding r3) {
        this.f31899b = r3;
    }
}

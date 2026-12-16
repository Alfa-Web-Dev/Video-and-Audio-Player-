package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class Base64Variant implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int[] f31742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient char[] f31743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient byte[] f31744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f31745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final transient boolean f31746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final transient char f31747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f31748g;

    public Base64Variant(String r5, String r6, boolean r7, char r8, int r9) {
        int[] r3 = new int[128];
        this.f31742a = r3;
        char[] r4 = new char[64];
        this.f31743b = r4;
        this.f31744c = new byte[64];
        this.f31745d = r5;
        this.f31746e = r7;
        this.f31747f = r8;
        this.f31748g = r9;
        int r10 = r6.length();
        if (r10 != 64) goto L11;
        int r11 = 0;
        r6.getChars(0, r10, r4, 0);
        Arrays.fill(r3, -1);
    L5:
        if (r11 >= r10) goto L7;
        char r12 = this.f31743b[r11];
        this.f31744c[r11] = (byte) r12;
        this.f31742a[r12] = r11;
        r11 = r11 + 1;
        goto L5
    L7:
        if (r7 == false) goto L13;
        this.f31742a[r8] = -2;
        return;
    L13:
        return;
    L11:
        throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + r10 + ")");
    }

    protected Object readResolve() {
        return Base64Variants.a(this.f31745d);
    }

    public String toString() {
        return this.f31745d;
    }

    public Base64Variant(Base64Variant r7, String r8, int r9) {
        this(r7, r8, r7.f31746e, r7.f31747f, r9);
    }

    public Base64Variant(Base64Variant r6, String r7, boolean r8, char r9, int r10) {
        int[] r3 = new int[128];
        this.f31742a = r3;
        char[] r4 = new char[64];
        this.f31743b = r4;
        byte[] r5 = new byte[64];
        this.f31744c = r5;
        this.f31745d = r7;
        byte[] r11 = r6.f31744c;
        System.arraycopy(r11, 0, r5, 0, r11.length);
        char[] r12 = r6.f31743b;
        System.arraycopy(r12, 0, r4, 0, r12.length);
        int[] r13 = r6.f31742a;
        System.arraycopy(r13, 0, r3, 0, r13.length);
        this.f31746e = r8;
        this.f31747f = r9;
        this.f31748g = r10;
    }
}

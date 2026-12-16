package com.google.crypto.tink.util;

import com.google.crypto.tink.subtle.Hex;
import com.google.errorprone.annotations.Immutable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class Bytes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41675a;

    private Bytes(byte[] r3, int r4, int r5) {
        byte[] r6 = new byte[r5];
        this.f41675a = r6;
        System.arraycopy(r3, r4, r6, 0, r5);
    }

    public static Bytes a(byte[] r3) {
        if (r3 == null) goto L6;
        return b(r3, 0, r3.length);
    L6:
        throw new NullPointerException("data must be non-null");
    }

    public static Bytes b(byte[] r3, int r4, int r5) {
        if (r3 == null) goto L9;
        if ((r4 + r5) <= r3.length) goto L7;
        r5 = r3.length - r4;
    L7:
        return new Bytes(r3, r4, r5);
    L9:
        throw new NullPointerException("data must be non-null");
    }

    public int c() {
        return this.f41675a.length;
    }

    public byte[] d() {
        byte[] r3 = this.f41675a;
        byte[] r4 = new byte[r3.length];
        System.arraycopy(r3, 0, r4, 0, r3.length);
        return r4;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Bytes) == true) goto L7;
        return false;
    L7:
        return Arrays.equals(((Bytes) r3).f41675a, this.f41675a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f41675a);
    }

    public String toString() {
        return "Bytes(" + Hex.b(this.f41675a) + ")";
    }
}

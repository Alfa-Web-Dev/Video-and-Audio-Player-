package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class EncodedPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Encoding f33104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f33105b;

    public EncodedPayload(Encoding r3, byte[] r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.f33104a = r3;
        this.f33105b = r4;
        return;
    L8:
        throw new NullPointerException("bytes is null");
    L10:
        throw new NullPointerException("encoding is null");
    }

    public byte[] a() {
        return this.f33105b;
    }

    public Encoding b() {
        return this.f33104a;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof EncodedPayload) == true) goto L8;
        return false;
    L8:
        EncodedPayload r5 = (EncodedPayload) r4;
        if (this.f33104a.equals(r5.f33104a) == true) goto L12;
        return false;
    L12:
        return Arrays.equals(this.f33105b, r5.f33105b);
    }

    public int hashCode() {
        return ((this.f33104a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f33105b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f33104a + ", bytes=[...]}";
    }
}

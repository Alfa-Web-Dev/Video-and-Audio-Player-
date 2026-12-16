package com.google.crypto.tink.hybrid.internal;

/* JADX INFO: loaded from: classes4.dex */
final class HpkeKemEncapOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f38976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38977b;

    HpkeKemEncapOutput(byte[] r3, byte[] r4) {
        this.f38976a = r3;
        this.f38977b = r4;
    }

    byte[] a() {
        return this.f38977b;
    }

    byte[] b() {
        return this.f38976a;
    }
}

package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.google.crypto.tink.subtle.Bytes;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes4.dex */
@ThreadSafe
public final class HpkeContext {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f38955g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HpkeAead f38956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f38957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f38958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f38959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f38960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BigInteger f38961f;

    static {
        f38955g = new byte[0];
    }

    private HpkeContext(byte[] r3, byte[] r4, byte[] r5, BigInteger r6, HpkeAead r7) {
        this.f38960e = r3;
        this.f38958c = r4;
        this.f38959d = r5;
        this.f38961f = BigInteger.ZERO;
        this.f38957b = r6;
        this.f38956a = r7;
    }

    private byte[] a() {
        return Bytes.e(this.f38959d, BigIntegerEncoding.c(this.f38961f, this.f38956a.b()));
    }

    private synchronized byte[] b() {
        monitor-enter(this);
        byte[] r3 = a();     // Catch: Throwable -> L6
        f();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    static HpkeContext c(byte[] r8, byte[] r9, byte[] r10, HpkeKem r11, HpkeKdf r12, HpkeAead r13, byte[] r14) {
        byte[] r6 = HpkeUtil.d(r11.b(), r12.b(), r13.d());
        byte[] r15 = HpkeUtil.f38998n;
        byte[] r3 = f38955g;
        byte[] r4 = Bytes.a(new byte[][]{r8, r12.a(r15, r3, "psk_id_hash", r6), r12.a(r15, r14, "info_hash", r6)});
        byte[] r5 = r12.a(r10, r3, "secret", r6);
        return new HpkeContext(r9, r12.c(r5, r4, "key", r6, r13.c()), r12.c(r5, r4, "base_nonce", r6, r13.b()), g(r13.b()), r13);
    }

    static HpkeContext d(byte[] r7, HpkeKem r8, HpkeKdf r9, HpkeAead r10, byte[] r11) {
        HpkeKemEncapOutput r12 = r8.a(r7);
        byte[] r3 = r12.a();
        byte[] r4 = r12.b();
        return c(HpkeUtil.f38985a, r3, r4, r8, r9, r10, r11);
    }

    private void f() {
        if (this.f38961f.compareTo(this.f38957b) >= 0) goto L7;
        this.f38961f = this.f38961f.add(BigInteger.ONE);
        return;
    L7:
        throw new GeneralSecurityException("message limit reached");
    }

    private static BigInteger g(int r3) {
        BigInteger r4 = BigInteger.ONE;
        return r4.shiftLeft(r3 * 8).subtract(r4);
    }

    public byte[] e() {
        return this.f38960e;
    }

    byte[] h(byte[] r7, int r8, byte[] r9) {
        byte[] r3 = b();
        return this.f38956a.a(this.f38958c, r3, r7, r8, r9);
    }
}

package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class X25519HpkeKem implements HpkeKem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HkdfHpkeKdf f39022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X25519 f39023b;

    @Immutable
    private static final class X25519Java implements X25519 {
        /* synthetic */ X25519Java(i r3) {
            this();
        }

        @Override // com.google.crypto.tink.hybrid.internal.X25519
        public X25519.KeyPair a() {
            byte[] r3 = com.google.crypto.tink.subtle.X25519.b();
            return new X25519.KeyPair(r3, com.google.crypto.tink.subtle.X25519.c(r3));
        }

        @Override // com.google.crypto.tink.hybrid.internal.X25519
        public byte[] b(byte[] r3, byte[] r4) {
            return com.google.crypto.tink.subtle.X25519.a(r3, r4);
        }

        private X25519Java() {
        }
    }

    X25519HpkeKem(HkdfHpkeKdf r3) {
        this.f39022a = r3;
        X25519 r4 = X25519Conscrypt.c();     // Catch: GeneralSecurityException -> L5
    L6:
        this.f39023b = r4;
        return;
    L5:
        r4 = new X25519Java(null);
        goto L6
    }

    private byte[] c(byte[] r3, byte[] r4, byte[] r5) {
        return e(r3, Bytes.a(new byte[][]{r4, r5}));
    }

    private byte[] e(byte[] r10, byte[] r11) {
        byte[] r7 = HpkeUtil.f(HpkeUtil.f38987c);
        HkdfHpkeKdf r3 = this.f39022a;
        return r3.f(null, r10, "eae_prk", r11, "shared_secret", r7, r3.g());
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKem
    public HpkeKemEncapOutput a(byte[] r3) {
        X25519.KeyPair r4 = this.f39023b.a();
        return d(r3, r4.f39017a, r4.f39018b);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKem
    public byte[] b() {
        if (Arrays.equals(this.f39022a.b(), HpkeUtil.f38992h) == false) goto L7;
        return HpkeUtil.f38987c;
    L7:
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    HpkeKemEncapOutput d(byte[] r3, byte[] r4, byte[] r5) {
        return new HpkeKemEncapOutput(c(this.f39023b.b(r4, r3), r5, r3), r5);
    }
}

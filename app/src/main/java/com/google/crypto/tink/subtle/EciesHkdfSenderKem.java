package com.google.crypto.tink.subtle;

import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes4.dex */
public final class EciesHkdfSenderKem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPublicKey f41487a;

    public static final class KemKey {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.util.Bytes f41488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.crypto.tink.util.Bytes f41489b;

        public KemKey(byte[] r3, byte[] r4) {
            if (r3 == null) goto L10;
            if (r4 == null) goto L8;
            this.f41488a = com.google.crypto.tink.util.Bytes.a(r3);
            this.f41489b = com.google.crypto.tink.util.Bytes.a(r4);
            return;
        L8:
            throw new NullPointerException("symmetricKey must be non-null");
        L10:
            throw new NullPointerException("KemBytes must be non-null");
        }

        public byte[] a() {
            return this.f41488a.d();
        }

        public byte[] b() {
            return this.f41489b.d();
        }
    }

    public EciesHkdfSenderKem(ECPublicKey r3) {
        this.f41487a = r3;
    }

    public KemKey a(String r10, byte[] r11, byte[] r12, int r13, EllipticCurves.PointFormatType r14) {
        KeyPair r3 = EllipticCurves.j(this.f41487a.getParams());
        ECPublicKey r4 = (ECPublicKey) r3.getPublic();
        byte[] r5 = EllipticCurves.b((ECPrivateKey) r3.getPrivate(), this.f41487a);
        byte[] r6 = EllipticCurves.y(r4.getParams().getCurve(), r14, r4.getW());
        return new KemKey(r6, Hkdf.a(r6, r5, r10, r11, r12, r13));
    }
}

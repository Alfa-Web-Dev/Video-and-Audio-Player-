package com.google.crypto.tink.subtle;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.signature.internal.Ed25519SignJce;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class Ed25519Sign implements PublicKeySign {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41490e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f41492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41494d;

    public static final class KeyPair {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f41495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f41496b;

        private KeyPair(byte[] r3, byte[] r4) {
            this.f41495a = r3;
            this.f41496b = r4;
        }

        public static KeyPair c() {
            return d(Random.a(32));
        }

        public static KeyPair d(byte[] r3) {
            if (r3.length != 32) goto L7;
            return new KeyPair(Ed25519.v(Ed25519.j(r3)), r3);
        L7:
            throw new IllegalArgumentException(String.format("Given secret seed length is not %s", new Object[]{32}));
        }

        public byte[] a() {
            byte[] r3 = this.f41496b;
            return Arrays.copyOf(r3, r3.length);
        }

        public byte[] b() {
            byte[] r3 = this.f41495a;
            return Arrays.copyOf(r3, r3.length);
        }
    }

    static {
        f41490e = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private Ed25519Sign(byte[] r3, byte[] r4, byte[] r5) {
        if (f41490e.h() == false) goto L11;
        if (r3.length != 32) goto L9;
        byte[] r6 = Ed25519.j(r3);
        this.f41491a = r6;
        this.f41492b = Ed25519.v(r6);
        this.f41493c = r4;
        this.f41494d = r5;
        return;
    L9:
        throw new IllegalArgumentException(String.format("Given private key's length is not %s", new Object[]{32}));
    L11:
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    public static PublicKeySign b(Ed25519PrivateKey r4) {
        if (f41490e.h() == false) goto L13;
        return Ed25519SignJce.c(r4);
    L6:
        byte[] r3 = r4.h().d(InsecureSecretKeyAccess.a());
        byte[] r5 = r4.c().d();
        if (r4.g().c().equals(Ed25519Parameters.Variant.f40887d) == false) goto L9;
        byte[] r6 = {0};
    L11:
        return new Ed25519Sign(r3, r5, r6);
    L9:
        r6 = new byte[0];
        goto L11
    L13:
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    private byte[] c(byte[] r3) {
        return Ed25519.x(r3, this.f41492b, this.f41491a);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r3) {
        byte[] r4 = this.f41494d;
        if (r4.length != 0) goto L5;
        byte[] r5 = c(r3);
    L6:
        byte[] r6 = this.f41493c;
        if (r6.length != 0) goto L10;
        return r5;
    L10:
        return Bytes.a(new byte[][]{r6, r5});
    L5:
        r5 = c(Bytes.a(new byte[][]{r3, r4}));
        goto L6
    }
}

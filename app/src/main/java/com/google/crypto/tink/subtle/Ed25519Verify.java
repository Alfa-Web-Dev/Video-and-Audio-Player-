package com.google.crypto.tink.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.signature.internal.Ed25519VerifyJce;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class Ed25519Verify implements PublicKeyVerify {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41497b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKeyVerify f41498a;

    @Immutable
    private static final class PureJavaImpl implements PublicKeyVerify {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f41499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f41500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f41501c;

        /* synthetic */ PureJavaImpl(byte[] r3, byte[] r4, byte[] r5, a r6) {
            this(r3, r4, r5);
        }

        private void b(byte[] r3, byte[] r4) {
            if (r3.length != 64) goto L10;
            if (Ed25519.A(r4, r3, this.f41499a) == false) goto L8;
            return;
        L8:
            throw new GeneralSecurityException("Signature check failed.");
        L10:
            throw new GeneralSecurityException(String.format("The length of the signature is not %s.", new Object[]{64}));
        }

        @Override // com.google.crypto.tink.PublicKeyVerify
        public void a(byte[] r3, byte[] r4) {
            byte[] r5 = this.f41500b;
            if (r5.length != 0) goto L9;
            if (this.f41501c.length != 0) goto L9;
            b(r3, r4);
            return;
        L9:
            if (Util.f(r5, r3) == false) goto L16;
            byte[] r6 = this.f41501c;
            if (r6.length == 0) goto L13;
            r4 = Bytes.a(new byte[][]{r4, r6});
        L13:
            b(Arrays.copyOfRange(r3, this.f41500b.length, r3.length), r4);
            return;
        L16:
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }

        private PureJavaImpl(byte[] r3, byte[] r4, byte[] r5) {
            if (Ed25519Verify.f41497b.h() == false) goto L11;
            if (r3.length != 32) goto L9;
            this.f41499a = (byte[]) r3.clone();
            this.f41500b = r4;
            this.f41501c = r5;
            Ed25519.l();
            return;
        L9:
            throw new IllegalArgumentException(String.format("Given public key's length is not %s.", new Object[]{32}));
        L11:
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
    }

    static {
        f41497b = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    public static PublicKeyVerify b(Ed25519PublicKey r4) {
        if (f41497b.h() == false) goto L13;
        return Ed25519VerifyJce.c(r4);
    L6:
        byte[] r3 = r4.h().d();
        byte[] r5 = r4.c().d();
        if (r4.g().c().equals(Ed25519Parameters.Variant.f40887d) == false) goto L9;
        byte[] r6 = {0};
    L11:
        return new PureJavaImpl(r3, r5, r6, null);
    L9:
        r6 = new byte[0];
        goto L11
    L13:
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r3, byte[] r4) {
        this.f41498a.a(r3, r4);
    }
}

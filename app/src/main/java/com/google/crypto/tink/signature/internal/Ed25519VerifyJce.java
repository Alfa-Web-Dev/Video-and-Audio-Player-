package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.subtle.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class Ed25519VerifyJce implements PublicKeyVerify {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41173e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f41174f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKey f41175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f41176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f41178d;

    static {
        f41173e = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
        f41174f = new byte[]{48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};
    }

    private Ed25519VerifyJce(byte[] r3, byte[] r4, byte[] r5, Provider r6) {
        if (f41173e.h() == false) goto L7;
        X509EncodedKeySpec r7 = new X509EncodedKeySpec(e(r3));
        this.f41175a = KeyFactory.getInstance("Ed25519", r6).generatePublic(r7);
        this.f41176b = r4;
        this.f41177c = r5;
        this.f41178d = r6;
        return;
    L7:
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    static Provider b() {
        Provider r3 = ConscryptUtil.a();
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
    }

    public static PublicKeyVerify c(Ed25519PublicKey r3) {
        return d(r3, b());
    }

    public static PublicKeyVerify d(Ed25519PublicKey r4, Provider r5) {
        if (f41173e.h() == false) goto L11;
        byte[] r3 = r4.h().d();
        byte[] r6 = r4.c().d();
        if (r4.g().c().equals(Ed25519Parameters.Variant.f40887d) == false) goto L7;
        byte[] r7 = {0};
    L9:
        return new Ed25519VerifyJce(r3, r6, r7, r5);
    L7:
        r7 = new byte[0];
        goto L9
    L11:
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    static byte[] e(byte[] r3) {
        if (r3.length != 32) goto L7;
        return Bytes.a(new byte[][]{f41174f, r3});
    L7:
        throw new IllegalArgumentException(String.format("Given public key's length is not %s.", new Object[]{32}));
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void a(byte[] r5, byte[] r6) {
        int r3 = r5.length;
        byte[] r4 = this.f41176b;
        if (r3 != (r4.length + 64)) goto L17;
        if (Util.f(r4, r5) == false) goto L15;
        Signature r7 = Signature.getInstance("Ed25519", this.f41178d);
        r7.initVerify(this.f41175a);
        r7.update(r6);
        r7.update(this.f41177c);
        boolean r8 = r7.verify(r5, this.f41176b.length, 64);     // Catch: RuntimeException -> L9
    L10:
        if (r8 == false) goto L13;
        return;
    L13:
        throw new GeneralSecurityException("Signature check failed.");
    L9:
        r8 = false;
        goto L10
    L15:
        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
    L17:
        throw new GeneralSecurityException(String.format("Invalid signature length: %s", new Object[]{64}));
    }
}

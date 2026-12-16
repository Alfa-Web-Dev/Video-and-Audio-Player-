package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.MlDsaPrivateKey;
import com.google.errorprone.annotations.Immutable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class MlDsaSignConscrypt implements PublicKeySign {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41192f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrivateKey f41194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41197e;

    static {
        f41192f = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private MlDsaSignConscrypt(byte[] r3, PrivateKey r4, String r5, int r6, Provider r7) {
        this.f41193a = r3;
        this.f41194b = r4;
        this.f41195c = r5;
        this.f41196d = r6;
        this.f41197e = r7;
    }

    public static PublicKeySign b(MlDsaPrivateKey r3) {
        if (f41192f.h() == false) goto L11;
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L9;
        return c(r3, r4);
    L9:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    L11:
        throw new GeneralSecurityException("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    }

    public static PublicKeySign c(MlDsaPrivateKey r9, Provider r10) {
        if (r10 == null) goto L22;
        if (f41192f.h() == false) goto L20;
        MlDsaParameters.MlDsaInstance r3 = r9.i().f().c();
        if (r3 != MlDsaParameters.MlDsaInstance.f40904b) goto L10;
        String r4 = "ML-DSA-44";
        PrivateKey r5 = KeyFactory.getInstance("ML-DSA-44", r10).generatePrivate(new MlDsaVerifyConscrypt.RawKeySpec(r9.h().d(InsecureSecretKeyAccess.a())));
        int r6 = 2420;
    L8:
        String r7 = r4;
        PrivateKey r8 = r5;
        int r11 = r6;
        Charset r12 = StandardCharsets.UTF_8;
        ((MlDsaVerifyConscrypt) MlDsaVerifyConscrypt.c(r9.i(), r10)).a(d("test workload".getBytes(r12), r9.c().d(), r8, r7, r11, r10), "test workload".getBytes(r12));
        return new MlDsaSignConscrypt(r9.c().d(), r8, r7, r11, r10);
    L10:
        if (r3 != MlDsaParameters.MlDsaInstance.f40905c) goto L13;
        r4 = "ML-DSA-65";
        r5 = KeyFactory.getInstance("ML-DSA-65", r10).generatePrivate(new MlDsaVerifyConscrypt.RawKeySpec(r9.h().d(InsecureSecretKeyAccess.a())));
        r6 = 3309;
        goto L8
    L13:
        if (r3 != MlDsaParameters.MlDsaInstance.f40906d) goto L18;
        r4 = "ML-DSA-87";
        r5 = KeyFactory.getInstance("ML-DSA-87", r10).generatePrivate(new MlDsaVerifyConscrypt.RawKeySpec(r9.h().d(InsecureSecretKeyAccess.a())));
        r6 = 4627;
        goto L8
    L18:
        throw new GeneralSecurityException("Unsupported ML-DSA instance: " + String.valueOf(r3));
    L20:
        throw new GeneralSecurityException("Can not use ML-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    L22:
        throw new NullPointerException("provider must not be null");
    }

    private static byte[] d(byte[] r3, byte[] r4, PrivateKey r5, String r6, int r7, Provider r8) {
        Signature r9 = Signature.getInstance(r6, r8);
        r9.initSign(r5);
        r9.update(r3);
        byte[] r10 = new byte[r4.length + r7];
        if (r4.length <= 0) goto L5;
        System.arraycopy(r4, 0, r10, 0, r4.length);
    L5:
        r9.sign(r10, r4.length, r7);
        return r10;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] a(byte[] r7) {
        return d(r7, this.f41193a, this.f41194b, this.f41195c, this.f41196d, this.f41197e);
    }
}

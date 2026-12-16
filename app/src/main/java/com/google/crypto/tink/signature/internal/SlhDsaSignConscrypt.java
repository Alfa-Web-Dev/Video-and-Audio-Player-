package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.signature.SlhDsaParameters;
import com.google.crypto.tink.signature.SlhDsaPrivateKey;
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
public class SlhDsaSignConscrypt implements PublicKeySign {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41276f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f41277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PrivateKey f41278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f41281e;

    static {
        f41276f = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    public SlhDsaSignConscrypt(byte[] r3, PrivateKey r4, String r5, int r6, Provider r7) {
        this.f41277a = r3;
        this.f41278b = r4;
        this.f41279c = r5;
        this.f41280d = r6;
        this.f41281e = r7;
    }

    public static PublicKeySign b(SlhDsaPrivateKey r3) {
        if (f41276f.h() == false) goto L11;
        Provider r4 = ConscryptUtil.a();
        if (r4 == null) goto L9;
        return c(r3, r4);
    L9:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    L11:
        throw new GeneralSecurityException("Can not use SLH-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    }

    public static PublicKeySign c(SlhDsaPrivateKey r9, Provider r10) {
        if (r10 == null) goto L18;
        if (f41276f.h() == false) goto L16;
        SlhDsaParameters r3 = r9.g();
        if (r3.d() != 64) goto L14;
        if (r3.c() != SlhDsaParameters.HashType.f41086b) goto L14;
        if (r3.e() != SlhDsaParameters.SignatureType.f41090c) goto L14;
        PrivateKey r5 = KeyFactory.getInstance("SLH-DSA-SHA2-128S", r10).generatePrivate(new SlhDsaVerifyConscrypt.RawKeySpec(r9.h().d(InsecureSecretKeyAccess.a())));
        Charset r4 = StandardCharsets.UTF_8;
        byte[] r11 = d("test workload".getBytes(r4), r9.c().d(), r5, "SLH-DSA-SHA2-128S", 7856, r10);
        ((SlhDsaVerifyConscrypt) SlhDsaVerifyConscrypt.c(r9.i(), r10)).a(r11, "test workload".getBytes(r4));
        return new SlhDsaSignConscrypt(r9.c().d(), r5, "SLH-DSA-SHA2-128S", 7856, r10);
    L14:
        throw new GeneralSecurityException("Unsupported SLH-DSA parameters");
    L16:
        throw new GeneralSecurityException("Can not use SLH-DSA in FIPS-mode, as it is not yet certified in Conscrypt.");
    L18:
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
        return d(r7, this.f41277a, this.f41278b, this.f41279c, this.f41280d, this.f41281e);
    }
}

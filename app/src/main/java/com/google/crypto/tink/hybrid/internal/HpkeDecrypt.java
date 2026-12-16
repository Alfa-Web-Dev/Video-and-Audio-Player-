package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePrivateKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import com.vungle.ads.internal.protos.Sdk;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HpkeDecrypt implements HybridDecrypt {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f38962g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HpkeKemPrivateKey f38963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HpkeKem f38964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HpkeKdf f38965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HpkeAead f38966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f38967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f38968f;

    static {
        f38962g = new byte[0];
    }

    private HpkeDecrypt(HpkeKemPrivateKey r3, HpkeKem r4, HpkeKdf r5, HpkeAead r6, int r7, Bytes r8) {
        this.f38963a = r3;
        this.f38964b = r4;
        this.f38965c = r5;
        this.f38966d = r6;
        this.f38967e = r7;
        this.f38968f = r8.d();
    }

    public static HybridDecrypt a(HpkePrivateKey r9) {
        HpkeParameters r3 = r9.h();
        if (r3.e() == HpkeParameters.KemId.f38894g) goto L5;
        HpkeKem r4 = HpkePrimitiveFactory.c(r3.e());
        HpkeKdf r5 = HpkePrimitiveFactory.b(r3.d());
        HpkeAead r6 = HpkePrimitiveFactory.a(r3.c());
        int r7 = c(r3.e());
        return new HpkeDecrypt(b(r9), r4, r5, r6, r7, r9.c());
    L5:
        return XWingHpkeConscryptDecrypt.c(r9);
    }

    private static HpkeKemPrivateKey b(HpkePrivateKey r3) {
        HpkeParameters.KemId r4 = r3.h().e();
        if (r4.equals(HpkeParameters.KemId.f38893f) == true) goto L14;
        if (r4.equals(HpkeParameters.KemId.f38890c) == true) goto L14;
        if (r4.equals(HpkeParameters.KemId.f38891d) == true) goto L14;
        if (r4.equals(HpkeParameters.KemId.f38892e) == true) goto L14;
        throw new GeneralSecurityException("Unrecognized or not NIST HPKE KEM identifier");
    L14:
        return new HpkeKemPrivateKey(Bytes.a(r3.i().d(InsecureSecretKeyAccess.a())), r3.j().i());
    }

    private static int c(HpkeParameters.KemId r3) {
        if (r3.equals(HpkeParameters.KemId.f38893f) == false) goto L7;
        return 32;
    L7:
        if (r3.equals(HpkeParameters.KemId.f38890c) == false) goto L11;
        return 65;
    L11:
        if (r3.equals(HpkeParameters.KemId.f38891d) == false) goto L15;
        return 97;
    L15:
        if (r3.equals(HpkeParameters.KemId.f38892e) == false) goto L19;
        return Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
    L19:
        throw new GeneralSecurityException("Unrecognized or not NIST HPKE KEM identifier");
    }
}

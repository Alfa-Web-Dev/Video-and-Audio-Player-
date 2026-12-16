package com.google.crypto.tink.subtle;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.hybrid.EciesPrivateKey;
import com.google.crypto.tink.hybrid.internal.EciesDemHelper;
import com.google.crypto.tink.internal.BigIntegerEncoding;
import java.security.interfaces.ECPrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public final class EciesAeadHkdfHybridDecrypt implements HybridDecrypt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPrivateKey f41471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EciesHkdfRecipientKem f41472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f41473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EllipticCurves.PointFormatType f41475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EciesDemHelper.Dem f41476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f41477g;

    private EciesAeadHkdfHybridDecrypt(ECPrivateKey r3, byte[] r4, String r5, EllipticCurves.PointFormatType r6, EciesDemHelper.Dem r7, byte[] r8) {
        this.f41471a = r3;
        this.f41472b = new EciesHkdfRecipientKem(r3);
        this.f41474d = r4;
        this.f41473c = r5;
        this.f41475e = r6;
        this.f41476f = r7;
        this.f41477g = r8;
    }

    public static HybridDecrypt a(EciesPrivateKey r9) {
        ECPrivateKey r3 = EllipticCurves.l((EllipticCurves.CurveType) EciesAeadHkdfHybridEncrypt.f41478g.c(r9.i().e()), BigIntegerEncoding.b(r9.h().b(InsecureSecretKeyAccess.a())));
        byte[] r4 = new byte[0];
        if (r9.i().i() == null) goto L6;
        r4 = r9.i().i().d();
    L6:
        return new EciesAeadHkdfHybridDecrypt(r3, r4, EciesAeadHkdfHybridEncrypt.c(r9.i().g()), (EllipticCurves.PointFormatType) EciesAeadHkdfHybridEncrypt.f41479h.c(r9.i().h()), EciesDemHelper.b(r9.i()), r9.c().d());
    }
}

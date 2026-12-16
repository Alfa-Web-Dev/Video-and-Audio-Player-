package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class NistCurvesHpkeKem implements HpkeKem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EllipticCurves.CurveType f39006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HkdfHpkeKdf f39007b;

    /* JADX INFO: renamed from: com.google.crypto.tink.hybrid.internal.NistCurvesHpkeKem$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39008a = null;

        static {
            int[] r3 = new int[EllipticCurves.CurveType.values().length];
            f39008a = r3;
            r3[EllipticCurves.CurveType.f41502a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f39008a[EllipticCurves.CurveType.f41503b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f39008a[EllipticCurves.CurveType.f41504c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private NistCurvesHpkeKem(HkdfHpkeKdf r3, EllipticCurves.CurveType r4) {
        this.f39007b = r3;
        this.f39006a = r4;
    }

    private byte[] e(byte[] r10, byte[] r11) {
        byte[] r7 = HpkeUtil.f(b());
        HkdfHpkeKdf r3 = this.f39007b;
        return r3.f(null, r10, "eae_prk", r11, "shared_secret", r7, r3.g());
    }

    static NistCurvesHpkeKem f(EllipticCurves.CurveType r3) {
        int r4 = AnonymousClass1.f39008a[r3.ordinal()];
        if (r4 == 1) goto L15;
        if (r4 == 2) goto L13;
        if (r4 != 3) goto L11;
        return new NistCurvesHpkeKem(new HkdfHpkeKdf("HmacSha512"), EllipticCurves.CurveType.f41504c);
    L11:
        throw new GeneralSecurityException("invalid curve type: " + String.valueOf(r3));
    L13:
        return new NistCurvesHpkeKem(new HkdfHpkeKdf("HmacSha384"), EllipticCurves.CurveType.f41503b);
    L15:
        return new NistCurvesHpkeKem(new HkdfHpkeKdf("HmacSha256"), EllipticCurves.CurveType.f41502a);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKem
    public HpkeKemEncapOutput a(byte[] r3) {
        return d(r3, EllipticCurves.i(this.f39006a));
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeKem
    public byte[] b() {
        int r3 = AnonymousClass1.f39008a[this.f39006a.ordinal()];
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L13;
        if (r3 != 3) goto L11;
        return HpkeUtil.f38990f;
    L11:
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    L13:
        return HpkeUtil.f38989e;
    L15:
        return HpkeUtil.f38988d;
    }

    byte[] c(byte[] r3, byte[] r4, byte[] r5) {
        return e(r3, Bytes.a(new byte[][]{r4, r5}));
    }

    HpkeKemEncapOutput d(byte[] r4, KeyPair r5) {
        EllipticCurves.CurveType r3 = this.f39006a;
        EllipticCurves.PointFormatType r6 = EllipticCurves.PointFormatType.f41509a;
        ECPublicKey r7 = EllipticCurves.m(r3, r6, r4);
        byte[] r8 = EllipticCurves.b((ECPrivateKey) r5.getPrivate(), r7);
        byte[] r9 = EllipticCurves.x(this.f39006a, r6, ((ECPublicKey) r5.getPublic()).getW());
        return new HpkeKemEncapOutput(c(r8, r9, r4), r9);
    }
}

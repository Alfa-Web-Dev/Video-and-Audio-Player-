package com.google.crypto.tink.subtle;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.hybrid.EciesParameters;
import com.google.crypto.tink.hybrid.EciesPublicKey;
import com.google.crypto.tink.hybrid.internal.EciesDemHelper;
import com.google.crypto.tink.internal.EnumTypeProtoConverter;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes4.dex */
public final class EciesAeadHkdfHybridEncrypt implements HybridEncrypt {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final EnumTypeProtoConverter f41478g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final EnumTypeProtoConverter f41479h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EciesHkdfSenderKem f41480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EllipticCurves.PointFormatType f41483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EciesDemHelper.Dem f41484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f41485f;

    static {
        f41478g = EnumTypeProtoConverter.a().a(EllipticCurves.CurveType.f41502a, EciesParameters.CurveType.f38847b).a(EllipticCurves.CurveType.f41503b, EciesParameters.CurveType.f38848c).a(EllipticCurves.CurveType.f41504c, EciesParameters.CurveType.f38849d).b();
        f41479h = EnumTypeProtoConverter.a().a(EllipticCurves.PointFormatType.f41509a, EciesParameters.PointFormat.f38859c).a(EllipticCurves.PointFormatType.f41510b, EciesParameters.PointFormat.f38858b).a(EllipticCurves.PointFormatType.f41511c, EciesParameters.PointFormat.f38860d).b();
    }

    private EciesAeadHkdfHybridEncrypt(ECPublicKey r3, byte[] r4, String r5, EllipticCurves.PointFormatType r6, EciesDemHelper.Dem r7, byte[] r8) {
        EllipticCurves.a(r3);
        this.f41480a = new EciesHkdfSenderKem(r3);
        this.f41482c = r4;
        this.f41481b = r5;
        this.f41483d = r6;
        this.f41484e = r7;
        this.f41485f = r8;
    }

    public static HybridEncrypt b(EciesPublicKey r10) {
        ECPublicKey r4 = EllipticCurves.n((EllipticCurves.CurveType) f41478g.c(r10.j().e()), r10.h().getAffineX().toByteArray(), r10.h().getAffineY().toByteArray());
        byte[] r3 = new byte[0];
        if (r10.j().i() == null) goto L6;
        r3 = r10.j().i().d();
    L6:
        return new EciesAeadHkdfHybridEncrypt(r4, r3, c(r10.j().g()), (EllipticCurves.PointFormatType) f41479h.c(r10.j().h()), EciesDemHelper.b(r10.j()), r10.c().d());
    }

    static final String c(EciesParameters.HashType r3) {
        if (r3.equals(EciesParameters.HashType.f38852b) == false) goto L7;
        return "HmacSha1";
    L7:
        if (r3.equals(EciesParameters.HashType.f38853c) == false) goto L11;
        return "HmacSha224";
    L11:
        if (r3.equals(EciesParameters.HashType.f38854d) == false) goto L15;
        return "HmacSha256";
    L15:
        if (r3.equals(EciesParameters.HashType.f38855e) == false) goto L19;
        return "HmacSha384";
    L19:
        if (r3.equals(EciesParameters.HashType.f38856f) == false) goto L23;
        return "HmacSha512";
    L23:
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: " + String.valueOf(r3));
    }

    @Override // com.google.crypto.tink.HybridEncrypt
    public byte[] a(byte[] r7, byte[] r8) {
        EciesHkdfSenderKem.KemKey r9 = this.f41480a.a(this.f41481b, this.f41482c, r8, this.f41484e.b(), this.f41483d);
        return this.f41484e.a(r9.b(), this.f41485f, r9.a(), r7);
    }
}

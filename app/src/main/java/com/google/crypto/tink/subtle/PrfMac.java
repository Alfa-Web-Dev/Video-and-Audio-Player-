package com.google.crypto.tink.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Mac;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.AesCmacParameters;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.HmacParameters;
import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.AesCmacPrfParameters;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@AccessesPartialKey
public class PrfMac implements Mac {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f41557e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Prf f41558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f41559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f41560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f41561d;

    static {
        f41557e = new byte[]{0};
    }

    public PrfMac(Prf r3, int r4) {
        this.f41558a = r3;
        this.f41559b = r4;
        this.f41560c = new byte[0];
        this.f41561d = new byte[0];
        if (r4 < 10) goto L7;
        r3.a(new byte[0], r4);
        return;
    L7:
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }

    public static Mac c(AesCmacKey r3) {
        return new PrfMac(r3);
    }

    public static Mac d(HmacKey r3) {
        return new PrfMac(r3);
    }

    private static Prf e(AesCmacKey r3) {
        return PrfAesCmac.b(AesCmacPrfKey.d(AesCmacPrfParameters.b(r3.g().d()), r3.f()));
    }

    @Override // com.google.crypto.tink.Mac
    public void a(byte[] r3, byte[] r4) {
        if (Bytes.b(b(r4), r3) == false) goto L6;
        return;
    L6:
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // com.google.crypto.tink.Mac
    public byte[] b(byte[] r4) {
        byte[] r3 = this.f41561d;
        if (r3.length <= 0) goto L7;
        return Bytes.a(new byte[][]{this.f41560c, this.f41558a.a(Bytes.a(new byte[][]{r4, r3}), this.f41559b)});
    L7:
        return Bytes.a(new byte[][]{this.f41560c, this.f41558a.a(r4, this.f41559b)});
    }

    private PrfMac(AesCmacKey r3) {
        this.f41558a = e(r3);
        this.f41559b = r3.g().c();
        this.f41560c = r3.c().d();
        if (r3.g().f().equals(AesCmacParameters.Variant.f39524d) == false) goto L6;
        byte[] r4 = f41557e;
        this.f41561d = Arrays.copyOf(r4, r4.length);
        return;
    L6:
        this.f41561d = new byte[0];
    }

    private PrfMac(HmacKey r7) {
        this.f41558a = new PrfHmacJce("HMAC" + String.valueOf(r7.g().d()), new SecretKeySpec(r7.f().d(InsecureSecretKeyAccess.a()), "HMAC"));
        this.f41559b = r7.g().c();
        this.f41560c = r7.c().d();
        if (r7.g().g().equals(HmacParameters.Variant.f39557d) == false) goto L6;
        byte[] r8 = f41557e;
        this.f41561d = Arrays.copyOf(r8, r8.length);
        return;
    L6:
        this.f41561d = new byte[0];
    }
}

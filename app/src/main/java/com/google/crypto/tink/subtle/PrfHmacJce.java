package com.google.crypto.tink.subtle;

import com.google.crypto.tink.AccessesPartialKey;
import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.prf.HmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@AccessesPartialKey
public final class PrfHmacJce implements Prf {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f41551e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal f41552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f41554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41555d;

    static {
        f41551e = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public PrfHmacJce(String r3, Key r4) {
        ThreadLocal<Mac> r5 = new AnonymousClass1(this);
        this.f41552a = r5;
        if (f41551e.h() == false) goto L42;
        this.f41553b = r3;
        this.f41554c = r4;
        if (r4.getEncoded().length < 16) goto L40;
        r3.getClass();
        byte r6 = -1;
        switch(r3.hashCode()) {
            case -1823053428: goto L26;
            case 392315023: goto L22;
            case 392315118: goto L18;
            case 392316170: goto L14;
            case 392317873: goto L10;
            default: goto L29;
        };
    L29:
        switch(r6) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L32;
            default: goto L31;
        };
    L32:
        this.f41555d = 64;
    L37:
        r5.get();
        return;
    L33:
        this.f41555d = 48;
        goto L37
    L34:
        this.f41555d = 32;
        goto L37
    L35:
        this.f41555d = 28;
        goto L37
    L36:
        this.f41555d = 20;
        goto L37
    L31:
        throw new NoSuchAlgorithmException("unknown Hmac algorithm: " + r3);
    L10:
        if (r3.equals("HMACSHA512") == false) goto L29;
        r6 = 4;
        goto L29
    L14:
        if (r3.equals("HMACSHA384") == false) goto L29;
        r6 = 3;
        goto L29
    L18:
        if (r3.equals("HMACSHA256") == false) goto L29;
        r6 = 2;
        goto L29
    L22:
        if (r3.equals("HMACSHA224") == false) goto L29;
        r6 = 1;
        goto L29
    L26:
        if (r3.equals("HMACSHA1") == false) goto L29;
        r6 = 0;
        goto L29
    L40:
        throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
    L42:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }

    static /* bridge */ /* synthetic */ String b(PrfHmacJce r3) {
        return r3.f41553b;
    }

    static /* bridge */ /* synthetic */ Key c(PrfHmacJce r3) {
        return r3.f41554c;
    }

    public static Prf d(HmacPrfKey r5) {
        return new PrfHmacJce("HMAC" + String.valueOf(r5.f().c()), new SecretKeySpec(r5.e().d(InsecureSecretKeyAccess.a()), "HMAC"));
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] r3, int r4) {
        if (r4 > this.f41555d) goto L7;
        ((Mac) this.f41552a.get()).update(r3);
        return Arrays.copyOf(((Mac) this.f41552a.get()).doFinal(), r4);
    L7:
        throw new InvalidAlgorithmParameterException("tag size too big");
    }
}

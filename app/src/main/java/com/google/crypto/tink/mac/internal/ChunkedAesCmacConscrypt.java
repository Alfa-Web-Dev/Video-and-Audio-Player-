package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.AesCmacParameters;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.crypto.tink.mac.ChunkedMacComputation;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class ChunkedAesCmacConscrypt implements ChunkedMac {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39585e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f39586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AesCmacParameters f39587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretKeySpec f39588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f39589d;

    private static final class AesCmacComputation implements ChunkedMacComputation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f39590a = null;

        static {
            f39590a = new byte[]{0};
        }
    }

    static {
        f39585e = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }

    private ChunkedAesCmacConscrypt(AesCmacKey r3, Provider r4) {
        if (r4 == null) goto L15;
        if (f39585e.h() == false) goto L13;
        Mac.getInstance("AESCMAC", r4);     // Catch: NoSuchAlgorithmException -> L9
        this.f39589d = r4;
        this.f39586a = r3.c().d();
        this.f39587b = r3.g();
        this.f39588c = b(r3);
        return;
    L9:
        e = move-exception;
        throw new GeneralSecurityException("AES-CMAC not available.", e);
    L13:
        throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
    L15:
        throw new IllegalArgumentException("conscrypt is null");
    }

    public static ChunkedMac a(AesCmacKey r3, Provider r4) {
        return new ChunkedAesCmacConscrypt(r3, r4);
    }

    private static SecretKeySpec b(AesCmacKey r3) {
        return new SecretKeySpec(r3.f().d(InsecureSecretKeyAccess.a()), "AES");
    }
}

package com.google.crypto.tink.hybrid.internal;

import ads_mobile_sdk.in4;
import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import android.os.Build;
import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.hybrid.HpkePublicKey;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.subtle.Bytes;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public final class XWingHpkeConscryptEncrypt implements HybridEncrypt {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39031e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f39032f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKey f39033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f39035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f39036d;

    private static class AndroidXWingHpkeEncryptImpl {
        static HybridEncrypt a(HpkePublicKey r8) {
            Provider r3 = ConscryptUtil.a();
            if (r3 == null) goto L7;
            HpkeParameters r4 = r8.h();
            String r5 = XWingHpkeConscryptEncrypt.c(r4);
            KeyFactory r6 = KeyFactory.getInstance("XWING", r3);
            final byte[] r7 = r8.i().d();
            return new XWingHpkeConscryptEncrypt(r6.generatePublic(new AnonymousClass1(r7)), r5, HpkeUtil.a(r4.e()), r8.c().d(), null);
        L7:
            throw new GeneralSecurityException("Can't use X-Wing as Conscrypt is not available");
        }

        static byte[] b(PublicKey r3, String r4, int r5, byte[] r6, byte[] r7, byte[] r8) {
            Message r9 = Hpke.getInstance(r4).seal(r3, r8, r7, XWingHpkeConscryptEncrypt.b());
            byte[] r10 = r9.getEncapsulated();
            if (r10.length != r5) goto L7;
            return Bytes.a(new byte[][]{r6, r10, r9.getCiphertext()});
        L7:
            throw new IllegalStateException("Encapsulated key has wrong length");
        }
    }

    private static class SdkExtensionChecker {
        static boolean a() {
            if (in4.a(31) < 22) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39031e = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
        f39032f = new byte[0];
    }

    /* synthetic */ XWingHpkeConscryptEncrypt(PublicKey r3, String r4, int r5, byte[] r6, k r7) {
        this(r3, r4, r5, r6);
    }

    static /* bridge */ /* synthetic */ byte[] b() {
        return f39032f;
    }

    static /* bridge */ /* synthetic */ String c(HpkeParameters r3) {
        return e(r3);
    }

    public static HybridEncrypt d(HpkePublicKey r3) {
        if (f() == false) goto L7;
        return AndroidXWingHpkeEncryptImpl.a(r3);
    L7:
        throw new GeneralSecurityException("Can't use X-Wing, as we might be in FIPS mode, Conscrypt is not available, or platform does not support X-Wing.");
    }

    private static String e(HpkeParameters r3) {
        if (r3.e() != HpkeParameters.KemId.f38894g) goto L23;
        if (r3.d() != HpkeParameters.KdfId.f38887c) goto L21;
        if (r3.c() != HpkeParameters.AeadId.f38878c) goto L11;
        return "XWING/HKDF_SHA256/AES_128_GCM";
    L11:
        if (r3.c() != HpkeParameters.AeadId.f38879d) goto L15;
        return "XWING/HKDF_SHA256/AES_256_GCM";
    L15:
        if (r3.c() != HpkeParameters.AeadId.f38880e) goto L19;
        return "XWING/HKDF_SHA256/CHACHA20POLY1305";
    L19:
        throw new GeneralSecurityException("Unknown AEAD ID: " + String.valueOf(r3.c()));
    L21:
        throw new GeneralSecurityException("Currently unsupported KDF: " + String.valueOf(r3.d()));
    L23:
        throw new GeneralSecurityException("Currently unsupported KEM: " + String.valueOf(r3.e()));
    }

    public static boolean f() {
        if (f39031e.h() == true) goto L5;
        return false;
    L5:
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 37) goto L9;
    L12:
        Provider r4 = ConscryptUtil.a();
        if (r4 != null) goto L20;
        return false;
    L20:
        KeyFactory.getInstance("XWING", r4);     // Catch: GeneralSecurityException -> L19
        return true;
    L18:
        return false;
    L9:
        if (r3 < 31) goto L18;
        if (SdkExtensionChecker.a() == false) goto L18;
        goto L12
    }

    @Override // com.google.crypto.tink.HybridEncrypt
    public byte[] a(byte[] r7, byte[] r8) {
        return AndroidXWingHpkeEncryptImpl.b(this.f39033a, this.f39034b, this.f39035c, this.f39036d, r7, r8);
    }

    private XWingHpkeConscryptEncrypt(PublicKey r3, String r4, int r5, byte[] r6) {
        this.f39033a = r3;
        this.f39034b = r4;
        this.f39035c = r5;
        this.f39036d = r6;
    }
}

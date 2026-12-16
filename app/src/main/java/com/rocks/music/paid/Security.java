package com.rocks.music.paid;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/rocks/music/paid/Security;", "", "<init>", "()V", "", "encodedPublicKey", "Ljava/security/PublicKey;", "a", "(Ljava/lang/String;)Ljava/security/PublicKey;", "publicKey", "signedData", InAppPurchaseMetaData.KEY_SIGNATURE, "", "c", "(Ljava/security/PublicKey;Ljava/lang/String;Ljava/lang/String;)Z", "base64PublicKey", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", AbstractID3v1Tag.TAG, "KEY_FACTORY_ALGORITHM", "SIGNATURE_ALGORITHM", "e", "()Ljava/lang/String;", "BASE_64_ENCODED_PUBLIC_KEY", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Security {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Security f67242a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f67243b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f67244c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f67245d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f67246e = null;

    static {
        f67242a = new Security();
        f67243b = "IABUtil/Security";
        f67244c = "RSA";
        f67245d = "SHA1withRSA";
        f67246e = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlGGSpXwxHegc9q3JqJ2oAk9ciYWJXCH91PJGQ3A3qSFpONRK9r/9pYZnWf5UBStyFSRfm/fvXNAH+TjR/SOnbU5Hr0hclDf5bro10nRYbgcTSYQuyMVuMdyUOh+YvZRFgHybfZjLdMemfGJ33/zQ9MLkyqdlaal5NY6VWrBmZxj6w1q49CRoIJDzsMB6TqsY8gHHDwOLOvjMQOoA0oQ7tDlcE/+q3TOHKFSn7IX2ckWjYu3A3Tje4YYL1IxeBSw1c/mRZ/qVZ3ZVBCZQlSJc9CBy0zfB7cwddkJFqxfXhBu5hx2k+u2ITa1r3CWED97y0a4VjFcEfApqdENKO952nwIDAQAB";
    }

    private Security() {
    }

    private final PublicKey a(String r3) {
        PublicKey r4 = KeyFactory.getInstance(f67244c).generatePublic(new X509EncodedKeySpec(Base64.decode(r3, 0)));     // Catch: InvalidKeySpecException -> L5 NoSuchAlgorithmException -> L7
        Intrinsics.g(r4, "generatePublic(...)");     // Catch: InvalidKeySpecException -> L5 NoSuchAlgorithmException -> L7
        return r4;
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        e = move-exception;
        String r5 = "Invalid key specification: " + e;
        Log.w(f67243b, r5);
        throw new IOException(r5);
    }

    private final boolean c(PublicKey r3, String r4, String r5) {
        byte[] r6 = Base64.decode(r5, 0);     // Catch: IllegalArgumentException -> L17
        Signature r7 = Signature.getInstance(f67245d);     // Catch: NoSuchAlgorithmException -> L8 SignatureException -> L12 InvalidKeyException -> L13
        r7.initVerify(r3);     // Catch: NoSuchAlgorithmException -> L8 SignatureException -> L12 InvalidKeyException -> L13
        byte[] r8 = r4.getBytes(Charsets.f90872b);     // Catch: NoSuchAlgorithmException -> L8 SignatureException -> L12 InvalidKeyException -> L13
        Intrinsics.g(r8, "getBytes(...)");     // Catch: NoSuchAlgorithmException -> L8 SignatureException -> L12 InvalidKeyException -> L13
        r7.update(r8);     // Catch: NoSuchAlgorithmException -> L8 SignatureException -> L12 InvalidKeyException -> L13
        if (r7.verify(r6) == true) goto L10;
        Log.w(f67243b, "Signature verification failed...");     // Catch: NoSuchAlgorithmException -> L8 SignatureException -> L12 InvalidKeyException -> L13
        return false;
    L10:
        return true;
    L13:
        Log.w(f67243b, "Invalid key specification.");
    L14:
        return false;
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    L12:
        Log.w(f67243b, "Signature exception.");
    L17:
        Log.w(f67243b, "Base64 decoding failed.");
        return false;
    }

    public final String b() {
        return f67246e;
    }

    public final boolean d(String r3, String r4, String r5) {
        Intrinsics.h(r3, "base64PublicKey");
        Intrinsics.h(r4, "signedData");
        Intrinsics.h(r5, InAppPurchaseMetaData.KEY_SIGNATURE);
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L11:
        Log.w(f67243b, "Purchase verification failed: missing data.");
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (TextUtils.isEmpty(r5) == true) goto L11;
        return c(a(r3), r4, r5);
    }
}

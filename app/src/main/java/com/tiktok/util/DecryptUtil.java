package com.tiktok.util;

import android.text.TextUtils;
import android.util.Base64;
import com.inmobi.media.core.config.models.AdConfig;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import java.security.MessageDigest;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class DecryptUtil {
    private static final String TAG = "DecryptUtil";

    public DecryptUtil() {
    }

    public static String encryptWithHmac(String r3) {
        SecretKeySpec r4 = new SecretKeySpec(TikTokBusinessSdk.getAccessToken().getBytes(), "HmacSHA256");     // Catch: Throwable -> L5
        Mac r5 = Mac.getInstance("HmacSHA256");     // Catch: Throwable -> L5
        r5.init(r4);     // Catch: Throwable -> L5
        return Base64.encodeToString(r5.doFinal(r3.getBytes()), 2);
    L5:
        return "";
    }

    public static boolean isSHA256(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return false;
    L8:
        return Pattern.compile("[A-Fa-f0-9]{64}").matcher(r3).matches();
    L7:
        return false;
    }

    public static String toSha256(String r6) {
        if (r6 != null) goto L14;
        return null;
    L14:
        MessageDigest r3 = MessageDigest.getInstance("SHA-256");     // Catch: Throwable -> L8
        r3.update(r6.getBytes());     // Catch: Throwable -> L8
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L8
        byte[] r4 = r3.digest();     // Catch: Throwable -> L8
        int r5 = r4.length;     // Catch: Throwable -> L8
        int r8 = 0;
    L6:
        if (r8 >= r5) goto L10;
        r7.append(Integer.toString((r4[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 256, 16).substring(1));     // Catch: Throwable -> L8
        r8 = r8 + 1;     // Catch: Throwable -> L8
        goto L6
    L10:
        return r7.toString();
    L8:
        th = move-exception;
        TTCrashHandler.handleCrash(TAG, th, 2);
        return null;
    }
}

package com.tiktok.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class RegexUtil {
    public RegexUtil() {
    }

    public static String replaceAllToHash(String r3, String r4) {
    L14:
        return "";
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L13:
        return r4;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        StringBuffer r5 = new StringBuffer();     // Catch: Throwable -> L14
        Matcher r6 = Pattern.compile(r3).matcher(r4);     // Catch: Throwable -> L14
    L9:
        if (r6.find() == false) goto L11;
        r6.appendReplacement(r5, DecryptUtil.toSha256(r6.group()));     // Catch: Throwable -> L14
        goto L9
    L11:
        r6.appendTail(r5);     // Catch: Throwable -> L14
        return r5.toString();
    }

    public static boolean validateAppId(String r3) {
        return Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]*(\\.[a-zA-Z][a-zA-Z0-9_]*)+$").matcher(r3).matches();
    L4:
        return false;
    }

    public static boolean validateTTAppId(String r3) {
        return Pattern.compile("^(\\d+,)*\\d+$").matcher(r3).matches();
    L4:
        return false;
    }
}

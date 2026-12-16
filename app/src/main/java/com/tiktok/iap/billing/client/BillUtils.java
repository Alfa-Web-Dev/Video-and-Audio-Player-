package com.tiktok.iap.billing.client;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class BillUtils {
    private static final Pattern P_JSON = null;

    static {
        P_JSON = Pattern.compile("jsonString='(.*?)'");
    }

    public BillUtils() {
    }

    public static String parserJsonFromProductDetail(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        if (r3.contains("jsonString=") == true) goto L14;
        return null;
    L14:
        Matcher r4 = P_JSON.matcher(r3);     // Catch: Throwable -> L13
        if (r4.find() == false) goto L12;
        return r4.group(1);
    L12:
        return null;
    }
}

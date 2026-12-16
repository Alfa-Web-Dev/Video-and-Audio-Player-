package org.jsoup.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class Normalizer {
    public static String a(String r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        return r3.toLowerCase(Locale.ENGLISH);
    }
}

package com.google.android.play.core.splitinstall.internal;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbw {
    public static String a(File r3) {
        if (r3.getName().endsWith(".apk") == false) goto L17;
        String r4 = r3.getName().replaceFirst("(_\\d+)?\\.apk", "");
        if (r4.equals("base-master") == false) goto L7;
    L15:
        return "";
    L7:
        if (r4.equals("base-main") == true) goto L15;
        if (r4.startsWith("base-") == false) goto L14;
        return r4.replace("base-", "config.");
    L14:
        return r4.replace("-", ".config.").replace(".config.master", "").replace(".config.main", "");
    L17:
        throw new IllegalArgumentException("Non-apk found in splits directory.");
    }
}

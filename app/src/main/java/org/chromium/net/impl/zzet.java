package org.chromium.net.impl;

import org.chromium.net.ApiVersion;

/* JADX INFO: loaded from: classes7.dex */
public final class zzet {
    public static int a() {
        if (Integer.parseInt(ApiVersion.getCronetVersion().split("\\.")[0]) >= 59) goto L6;
        return 3;
    L6:
        return 49;
    }
}

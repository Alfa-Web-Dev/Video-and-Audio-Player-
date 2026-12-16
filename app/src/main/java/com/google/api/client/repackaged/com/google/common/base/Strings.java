package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
public final class Strings {
    public static boolean a(String r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.length() == 0) goto L10;
        return false;
    L10:
        return true;
    }
}

package com.inmobi.media;

import android.net.Uri;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class G3 {
    public static final boolean a(String r3) {
        boolean r4 = false;
        if (r3 != null) goto L5;
    L14:
        return false;
    L5:
        if (StringsKt.w0(r3) == true) goto L14;
        String r5 = Uri.parse(r3).getScheme();
        if (r5 != null) goto L10;
    L11:
        r4 = true;
    L13:
        return !r4;
    L10:
        if (r5.length() != 0) goto L13;
        goto L11
    }
}

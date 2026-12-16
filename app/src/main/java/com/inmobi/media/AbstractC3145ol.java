package com.inmobi.media;

import android.webkit.URLUtil;
import cz.msebera.android.httpclient.message.TokenParser;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3145ol {
    public static final boolean a(String r5) {
        if (r5 != null) goto L5;
    L15:
        return false;
    L5:
        if (StringsKt.f0(StringsKt.x1(r5).toString(), TokenParser.SP, false, 2, null) == true) goto L15;
        if (URLUtil.isHttpsUrl(r5) == false) goto L10;
        return true;
    L10:
        if (URLUtil.isHttpUrl(r5) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public static final String b(String r7) {
        if (r7 == null) goto L23;
        int r3 = r7.length() - 1;
        int r4 = 0;
        boolean r5 = false;
    L4:
        if (r4 > r3) goto L19;
        if (r5 == true) goto L7;
        int r6 = r4;
    L9:
        if (Intrinsics.j(r7.charAt(r6), 32) > 0) goto L11;
        boolean r8 = true;
    L12:
        if (r5 == false) goto L13;
        if (r8 == false) goto L19;
        r3 = r3 - 1;
        goto L4
    L13:
        if (r8 == false) goto L14;
        r4 = r4 + 1;
        goto L4
    L14:
        r5 = true;
        goto L4
    L11:
        r8 = false;
        goto L12
    L7:
        r6 = r3;
    L19:
        String r9 = r7.subSequence(r4, r3 + 1).toString();
        if (r9 == null) goto L35;
        return r9;
    L35:
        return "";
    L23:
        return "";
    }
}

package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.s;
import com.mbridge.msdk.thrid.okhttp.y;
import cz.msebera.android.httpclient.message.TokenParser;
import java.net.Proxy;

/* JADX INFO: loaded from: classes5.dex */
public final class i {
    public static String a(y r3, Proxy.Type r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append(r3.e());
        r5.append(TokenParser.SP);
        if (b(r3, r4) == false) goto L5;
        r5.append(r3.g());
    L6:
        r5.append(" HTTP/1.1");
        return r5.toString();
    L5:
        r5.append(a(r3.g()));
        goto L6
    }

    private static boolean b(y r3, Proxy.Type r4) {
        if (r3.d() == false) goto L5;
        return false;
    L5:
        if (r4 != Proxy.Type.HTTP) goto L10;
        return true;
    L10:
        return false;
    }

    public static String a(s r3) {
        String r4 = r3.c();
        String r5 = r3.e();
        if (r5 != null) goto L5;
        return r4;
    L5:
        return r4 + '?' + r5;
    }
}

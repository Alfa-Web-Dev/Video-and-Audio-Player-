package com.mbridge.msdk.mbnative.common;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(Exception r3) {
        if (r3 == null) goto L5;
        StringWriter r4 = new StringWriter();
        r3.printStackTrace(new PrintWriter(r4));
        return r4.toString();
    L5:
        return "";
    }
}

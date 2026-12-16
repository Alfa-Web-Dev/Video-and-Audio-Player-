package com.google.api.client.http;

/* JADX INFO: loaded from: classes4.dex */
public class HttpStatusCodes {
    public static boolean a(int r3) {
        if (r3 == 307) goto L7;
        switch(r3) {
            case 301: goto L9;
            case 302: goto L9;
            case 303: goto L9;
            default: goto L5;
        };
    L5:
        return false;
    L9:
        return true;
    L7:
        return true;
    }

    public static boolean b(int r3) {
        if (r3 >= 200) goto L5;
        return false;
    L5:
        if (r3 >= 300) goto L10;
        return true;
    L10:
        return false;
    }
}

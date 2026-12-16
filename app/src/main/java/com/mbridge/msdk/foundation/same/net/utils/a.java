package com.mbridge.msdk.foundation.same.net.utils;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(com.mbridge.msdk.foundation.same.net.exception.a r3) {
        if (r3 == null) goto L69;
        int r4 = r3.f53857a;     // Catch: Exception -> L63
        com.mbridge.msdk.foundation.same.net.toolbox.a r5 = r3.f53859c;     // Catch: Exception -> L63
        if (r5 == null) goto L7;
        int r6 = r5.f53880d;     // Catch: Exception -> L63
    L9:
        if (r4 != (-2)) goto L11;
        return "Network is canceled";
    L11:
        if (r4 != 15) goto L13;
        return "Network error,I/O exception contents null";
    L13:
        if (r4 != 880023) goto L15;
        return "timeout";
    L15:
        if (r4 == 880041) goto L55;
        switch(r4) {
            case 1: goto L68;
            case 2: goto L53;
            case 3: goto L51;
            case 4: goto L49;
            case 5: goto L47;
            case 6: goto L42;
            case 7: goto L37;
            case 8: goto L35;
            default: goto L17;
        };     // Catch: Exception -> L63
    L17:
        switch(r4) {
            case 10: goto L33;
            case 11: goto L31;
            case 12: goto L29;
            case 13: goto L20;
            default: goto L18;
        };     // Catch: Exception -> L63
    L18:
        return "Network error,unknown";
    L20:
        if (r5 == null) goto L27;
        byte[] r7 = r5.f53877a;     // Catch: Exception -> L63
        if (r7 != null) goto L24;
        return "Socket exception message is NULL";
    L24:
        return new String(r7);
    L27:
        return "Unknown socket exception";
    L29:
        return "Network error,ConnectException";
    L31:
        return "Network error，sslp exception";
    L33:
        return "Network error,socket timeout exception";
    L35:
        return "Cast exception, return data can not be casted correctly";
    L37:
        if (r6 != 0) goto L39;
        return "The server returns an exception ";
    L39:
        return "The server returns an exception state code " + r6;
    L42:
        if (r6 != 0) goto L44;
        return "Network error,please check ";
    L44:
        return "Network error,please check state code " + r6;
    L47:
        return "Network error，https is not work,please check your phone time";
    L49:
        return "Network unknown error";
    L51:
        return "Network error,timeout exception";
    L53:
        return "Network error,I/O exception";
    L68:
        return "Network error,Load failed";
    L55:
        return "Network error,UnknownHostException";
    L7:
        r6 = 0;
    L63:
        e = move-exception;
        e.printStackTrace();
        return "Network error,Load failed";
    L69:
        return "Network error,Load failed";
    }
}

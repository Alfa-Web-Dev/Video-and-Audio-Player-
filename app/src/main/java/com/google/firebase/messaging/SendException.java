package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class SendException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44271a;

    SendException(String r3) {
        super(r3);
        this.f44271a = a(r3);
    }

    private int a(String r8) {
        if (r8 != null) goto L5;
        return 0;
    L5:
        String r9 = r8.toLowerCase(Locale.US);
        r9.getClass();
        byte r6 = -1;
        switch(r9.hashCode()) {
            case -1743242157: goto L25;
            case -1290953729: goto L21;
            case -920906446: goto L17;
            case -617027085: goto L13;
            case -95047692: goto L9;
            default: goto L28;
        };
    L28:
        switch(r6) {
            case 0: goto L33;
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            case 4: goto L31;
            default: goto L29;
        };
    L29:
        return 0;
    L30:
        return 2;
    L31:
        return 1;
    L32:
        return 4;
    L33:
        return 3;
    L9:
        if (r9.equals("missing_to") == false) goto L28;
        r6 = 4;
        goto L28
    L13:
        if (r9.equals("messagetoobig") == false) goto L28;
        r6 = 3;
        goto L28
    L17:
        if (r9.equals("invalid_parameters") == false) goto L28;
        r6 = 2;
        goto L28
    L21:
        if (r9.equals("toomanymessages") == false) goto L28;
        r6 = 1;
        goto L28
    L25:
        if (r9.equals("service_not_available") == false) goto L28;
        r6 = 0;
        goto L28
    }
}

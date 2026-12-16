package org.chromium.net.impl;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes7.dex */
public final class zzeh {
    public static String a(int r3) {
        switch(r3) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L9;
            case 7: goto L7;
            case 8: goto L5;
            default: goto L4;
        };
    L5:
        return "CANCELLED";
    L7:
        return "COMPLETE";
    L9:
        return MediaError.ERROR_TYPE_ERROR;
    L11:
        return "READING";
    L13:
        return "AWAITING_READ";
    L15:
        return "AWAITING_FOLLOW_REDIRECT";
    L17:
        return "REDIRECT_RECEIVED";
    L19:
        return "STARTED";
    L21:
        return "NOT_STARTED";
    L4:
        throw new IllegalArgumentException("Unknown state " + r3);
    }
}

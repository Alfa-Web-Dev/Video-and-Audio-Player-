package com.bytedance.adsdk.qam.nf.jdl;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    public static boolean lej(char r3) {
        if (r3 >= '0') goto L5;
        return false;
    L5:
        if (r3 > '9') goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean nf(char r3) {
        if (r3 < 'A') goto L7;
        if (r3 > 'Z') goto L7;
        return true;
    L7:
        if (r3 >= 'a') goto L9;
        return false;
    L9:
        if (r3 > 'z') goto L15;
        return true;
    L15:
        return false;
    }

    public static boolean qam(char r3) {
        if (r3 != ' ') goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean sh(char r3) {
        if ('+' != r3) goto L5;
        return true;
    L5:
        if ('-' != r3) goto L7;
        return true;
    L7:
        if ('*' != r3) goto L9;
        return true;
    L9:
        if ('/' != r3) goto L11;
        return true;
    L11:
        if ('%' != r3) goto L13;
        return true;
    L13:
        if ('=' != r3) goto L15;
        return true;
    L15:
        if ('>' != r3) goto L17;
        return true;
    L17:
        if ('<' != r3) goto L19;
        return true;
    L19:
        if ('!' != r3) goto L21;
        return true;
    L21:
        if ('&' != r3) goto L23;
        return true;
    L23:
        if ('|' != r3) goto L25;
        return true;
    L25:
        if ('?' != r3) goto L27;
        return true;
    L27:
        if (':' == r3) goto L44;
        return false;
    L44:
        return true;
    }
}

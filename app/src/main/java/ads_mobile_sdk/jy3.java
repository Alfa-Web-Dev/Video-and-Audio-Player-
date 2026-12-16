package ads_mobile_sdk;

import cz.msebera.android.httpclient.message.TokenParser;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
abstract class jy3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f8222a = null;

    static {
        f8222a = new String[128];
        int r3 = 0;
    L4:
        if (r3 > 31) goto L6;
        f8222a[r3] = String.format("\\%03o", new Object[]{Integer.valueOf(r3)});
        r3 = r3 + 1;
        goto L4
    L6:
        String[] r4 = f8222a;
        r4[127(0x7f, float:1.78E-43)] = "\\177";
        r4[34] = "\\\"";
        r4[39] = "\\'";
        r4[92] = "\\\\";
        r4[9] = "\\t";
        r4[8] = "\\b";
        r4[10] = "\\n";
        r4[13] = "\\r";
        r4[12] = "\\f";
        r4[7] = "\\a";
        r4[11] = "\\v";
    }

    public static String a(ev r3) {
        return a(r3.i());
    }

    public static String a(String r6) {
        int r3 = r6.length();
        StringBuilder r4 = null;
        int r5 = 0;
        int r7 = 0;
    L3:
        if (r5 >= r3) goto L17;
        char r8 = r6.charAt(r5);
        if (r8 > 127) goto L7;
        String r9 = f8222a[r8];
        if (r9 == null) goto L16;
        if (r4 != null) goto L13;
        r4 = new StringBuilder(r3 + 16);
    L13:
        if (r7 >= r5) goto L15;
        r4.append(r6, r7, r5);
    L15:
        r4.append(r9);
        r7 = r5 + 1;
    L16:
        r5 = r5 + 1;
        goto L3
    L7:
        return a(r6.getBytes(StandardCharsets.UTF_8));
    L17:
        if (r4 != null) goto L19;
        return r6;
    L19:
        if (r7 >= r3) goto L22;
        r4.append(r6, r7, r3);
    L22:
        return r4.toString();
    }

    public static String a(byte[] r5) {
        StringBuilder r3 = new StringBuilder(r5.length);
        int r4 = 0;
    L4:
        if (r4 >= r5.length) goto L30;
        byte r6 = r5[r4];
        if (r6 != 34) goto L8;
        r3.append("\\\"");
    L28:
        r4 = r4 + 1;
        goto L4
    L8:
        if (r6 != 39) goto L10;
        r3.append("\\'");
        goto L28
    L10:
        if (r6 == 92) goto L25;
        switch(r6) {
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            case 12: goto L19;
            case 13: goto L18;
            default: goto L13;
        };
    L18:
        r3.append("\\r");
        goto L28
    L19:
        r3.append("\\f");
        goto L28
    L20:
        r3.append("\\v");
        goto L28
    L21:
        r3.append("\\n");
        goto L28
    L22:
        r3.append("\\t");
        goto L28
    L23:
        r3.append("\\b");
        goto L28
    L24:
        r3.append("\\a");
        goto L28
    L13:
        if (r6 >= 32) goto L15;
    L17:
        r3.append(TokenParser.ESCAPE);
        r3.append((char) (((r6 >>> 6) & 3) + 48));
        r3.append((char) (((r6 >>> 3) & 7) + 48));
        r3.append((char) ((r6 & 7) + 48));
        goto L28
    L15:
        if (r6 > 126) goto L17;
        r3.append((char) r6);
        goto L28
    L25:
        r3.append("\\\\");
        goto L28
    L30:
        return r3.toString();
    }
}

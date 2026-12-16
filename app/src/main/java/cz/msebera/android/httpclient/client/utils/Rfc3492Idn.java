package cz.msebera.android.httpclient.client.utils;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class Rfc3492Idn implements Idn {
    private static final String ACE_PREFIX = "xn--";
    private static final int base = 36;
    private static final int damp = 700;
    private static final char delimiter = '-';
    private static final int initial_bias = 72;
    private static final int initial_n = 128;
    private static final int skew = 38;
    private static final int tmax = 26;
    private static final int tmin = 1;

    public Rfc3492Idn() {
    }

    private int adapt(int r3, int r4, boolean r5) {
        if (r5 == false) goto L4;
        int r6 = r3 / 700;
    L5:
        int r7 = r6 + (r6 / r4);
        int r8 = 0;
    L7:
        if (r7 <= 455) goto L10;
        r7 = r7 / 35;
        r8 = r8 + 36;
        goto L7
    L10:
        return r8 + ((r7 * 36) / (r7 + 38));
    L4:
        r6 = r3 / 2;
        goto L5
    }

    private int digit(char r4) {
        if (r4 < 'A') goto L9;
        if (r4 > 'Z') goto L9;
        return r4 - 'A';
    L9:
        if (r4 < 'a') goto L15;
        if (r4 > 'z') goto L15;
        return r4 - 'a';
    L15:
        if (r4 < '0') goto L21;
        if (r4 > '9') goto L21;
        return r4 - 22;
    L21:
        throw new IllegalArgumentException("illegal digit: " + r4);
    }

    protected String decode(String r12) {
        StringBuilder r3 = new StringBuilder(r12.length());
        int r4 = r12.lastIndexOf(45);
        int r5 = 128;
        int r6 = 72;
        if (r4 == (-1)) goto L5;
        r3.append(r12.subSequence(0, r4));
        r12 = r12.substring(r4 + 1);
    L5:
        int r7 = 0;
    L7:
        if (r12.isEmpty() == true) goto L27;
        int r8 = 36;
        int r9 = r7;
        int r10 = 1;
    L10:
        if (r12.isEmpty() == true) goto L20;
        char r11 = r12.charAt(0);
        r12 = r12.substring(1);
        int r13 = digit(r11);
        r9 = r9 + (r13 * r10);
        if (r8 > (r6 + 1)) goto L16;
        int r14 = 1;
    L19:
        if (r13 < r14) goto L20;
        r10 = r10 * (36 - r14);
        r8 = r8 + 36;
        goto L10
    L16:
        if (r8 < (r6 + 26)) goto L18;
        r14 = 26;
        goto L19
    L18:
        r14 = r8 - r6;
    L20:
        int r15 = r9 - r7;
        int r16 = r3.length() + 1;
        if (r7 != 0) goto L23;
        boolean r17 = true;
    L24:
        r6 = adapt(r15, r16, r17);
        r5 = r5 + (r9 / (r3.length() + 1));
        int r18 = r9 % (r3.length() + 1);
        r3.insert(r18, (char) r5);
        r7 = r18 + 1;
        goto L7
    L23:
        r17 = false;
        goto L24
    L27:
        return r3.toString();
    }

    @Override // cz.msebera.android.httpclient.client.utils.Idn
    public String toUnicode(String r4) {
        StringBuilder r3 = new StringBuilder(r4.length());
        StringTokenizer r5 = new StringTokenizer(r4, ".");
    L4:
        if (r5.hasMoreTokens() == false) goto L13;
        String r6 = r5.nextToken();
        if (r3.length() <= 0) goto L9;
        r3.append('.');
    L9:
        if (r6.startsWith(ACE_PREFIX) == false) goto L11;
        r6 = decode(r6.substring(4));
    L11:
        r3.append(r6);
        goto L4
    L13:
        return r3.toString();
    }
}

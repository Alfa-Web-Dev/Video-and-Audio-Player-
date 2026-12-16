package com.google.api.client.util.escape;

/* JADX INFO: loaded from: classes4.dex */
public class PercentEscaper extends UnicodeEscaper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char[] f35617c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f35618d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean[] f35620b;

    static {
        f35617c = new char[]{'+'};
        f35618d = "0123456789ABCDEF".toCharArray();
    }

    public PercentEscaper(String r3, boolean r4) {
        if (r3.matches(".*[0-9A-Za-z].*") == true) goto L17;
        if (r4 == false) goto L11;
        if (r3.contains(" ") == false) goto L11;
        throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
    L11:
        if (r3.contains("%") == true) goto L15;
        this.f35619a = r4;
        this.f35620b = g(r3);
        return;
    L15:
        throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
    L17:
        throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
    }

    private static boolean[] g(String r6) {
        char[] r7 = r6.toCharArray();
        int r3 = r7.length;
        int r4 = 0;
        int r5 = 122;
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L5;
        r5 = Math.max(r7[r8], r5);
        r8 = r8 + 1;
        goto L3
    L5:
        boolean[] r9 = new boolean[r5 + 1];
        int r10 = 48;
    L7:
        if (r10 > 57) goto L9;
        r9[r10] = true;
        r10 = r10 + 1;
        goto L7
    L9:
        int r11 = 65;
    L11:
        if (r11 > 90) goto L13;
        r9[r11] = true;
        r11 = r11 + 1;
        goto L11
    L13:
        int r12 = 97;
    L14:
        if (r12 > 122) goto L16;
        r9[r12] = true;
        r12 = r12 + 1;
        goto L14
    L16:
        int r13 = r7.length;
    L17:
        if (r4 >= r13) goto L19;
        r9[r7[r4]] = true;
        r4 = r4 + 1;
        goto L17
    L19:
        return r9;
    }

    @Override // com.google.api.client.util.escape.Escaper
    public String a(String r6) {
        int r3 = r6.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L15;
        char r5 = r6.charAt(r4);
        boolean[] r7 = this.f35620b;
        if (r5 >= r7.length) goto L11;
        if (r7[r5] == false) goto L11;
        r4 = r4 + 1;
    L11:
        return d(r6, r4);
    L15:
        return r6;
    }

    @Override // com.google.api.client.util.escape.UnicodeEscaper
    protected char[] c(int r15) {
        boolean[] r3 = this.f35620b;
        if (r15 >= r3.length) goto L9;
        if (r3[r15] == false) goto L9;
        return null;
    L9:
        if (r15 != 32) goto L15;
        if (this.f35619a == false) goto L15;
        return f35617c;
    L15:
        if (r15 > 127) goto L19;
        char[] r4 = f35618d;
        return new char[]{'%', r4[r15 >>> 4], r4[r15 & 15]};
    L19:
        if (r15 > 2047) goto L23;
        char[] r5 = f35618d;
        return new char[]{'%', r5[(r15 >>> 10) | 12], r5[(r15 >>> 6) & 15], '%', r5[((r15 >>> 4) & 3) | 8], r5[r15 & 15]};
    L23:
        if (r15 > 65535) goto L27;
        char[] r6 = f35618d;
        return new char[]{'%', 'E', r6[r15 >>> 12], '%', r6[((r15 >>> 10) & 3) | 8], r6[(r15 >>> 6) & 15], '%', r6[((r15 >>> 4) & 3) | 8], r6[r15 & 15]};
    L27:
        if (r15 > 1114111) goto L30;
        char[] r7 = f35618d;
        return new char[]{'%', 'F', r7[(r15 >>> 18) & 7], '%', r7[((r15 >>> 16) & 3) | 8], r7[(r15 >>> 12) & 15], '%', r7[((r15 >>> 10) & 3) | 8], r7[(r15 >>> 6) & 15], '%', r7[((r15 >>> 4) & 3) | 8], r7[r15 & 15]};
    L30:
        StringBuilder r8 = new StringBuilder(43);
        r8.append("Invalid unicode character value ");
        r8.append(r15);
        throw new IllegalArgumentException(r8.toString());
    }

    @Override // com.google.api.client.util.escape.UnicodeEscaper
    protected int f(CharSequence r4, int r5, int r6) {
    L2:
        if (r5 >= r6) goto L9;
        char r3 = r4.charAt(r5);
        boolean[] r7 = this.f35620b;
        if (r3 >= r7.length) goto L9;
        if (r7[r3] == false) goto L9;
        r5 = r5 + 1;
    L9:
        return r5;
    }
}

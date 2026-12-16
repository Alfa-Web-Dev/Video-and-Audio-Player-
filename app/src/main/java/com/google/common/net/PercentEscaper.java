package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.escape.UnicodeEscaper;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class PercentEscaper extends UnicodeEscaper {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f37804d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f37805e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f37807c;

    static {
        f37804d = new char[]{'+'};
        f37805e = "0123456789ABCDEF".toCharArray();
    }

    public PercentEscaper(String r3, boolean r4) {
        Preconditions.t(r3);
        if (r3.matches(".*[0-9A-Za-z].*") == true) goto L14;
        String r5 = r3 + "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        if (r4 == true) goto L7;
    L11:
        this.f37806b = r4;
        this.f37807c = g(r5);
        return;
    L7:
        if (r5.contains(" ") == false) goto L11;
        throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
    L14:
        throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
    }

    private static boolean[] g(String r5) {
        char[] r6 = r5.toCharArray();
        int r3 = r6.length;
        int r4 = -1;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L5;
        r4 = Math.max(r6[r8], r4);
        r8 = r8 + 1;
        goto L3
    L5:
        boolean[] r9 = new boolean[r4 + 1];
        int r10 = r6.length;
    L6:
        if (r7 >= r10) goto L8;
        r9[r6[r7]] = true;
        r7 = r7 + 1;
        goto L6
    L8:
        return r9;
    }

    @Override // com.google.common.escape.UnicodeEscaper, com.google.common.escape.Escaper
    public String a(String r6) {
        Preconditions.t(r6);
        int r3 = r6.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L15;
        char r5 = r6.charAt(r4);
        boolean[] r7 = this.f37807c;
        if (r5 >= r7.length) goto L11;
        if (r7[r5] == false) goto L11;
        r4 = r4 + 1;
    L11:
        return d(r6, r4);
    L15:
        return r6;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    protected char[] c(int r15) {
        boolean[] r3 = this.f37807c;
        if (r15 >= r3.length) goto L9;
        if (r3[r15] == false) goto L9;
        return null;
    L9:
        if (r15 != 32) goto L15;
        if (this.f37806b == false) goto L15;
        return f37804d;
    L15:
        if (r15 > 127) goto L19;
        char[] r4 = f37805e;
        return new char[]{'%', r4[r15 >>> 4], r4[r15 & 15]};
    L19:
        if (r15 > 2047) goto L23;
        char[] r5 = f37805e;
        return new char[]{'%', r5[(r15 >>> 10) | 12], r5[(r15 >>> 6) & 15], '%', r5[((r15 >>> 4) & 3) | 8], r5[r15 & 15]};
    L23:
        if (r15 > 65535) goto L27;
        char[] r6 = f37805e;
        return new char[]{'%', 'E', r6[r15 >>> 12], '%', r6[((r15 >>> 10) & 3) | 8], r6[(r15 >>> 6) & 15], '%', r6[((r15 >>> 4) & 3) | 8], r6[r15 & 15]};
    L27:
        if (r15 > 1114111) goto L31;
        char[] r7 = f37805e;
        return new char[]{'%', 'F', r7[(r15 >>> 18) & 7], '%', r7[((r15 >>> 16) & 3) | 8], r7[(r15 >>> 12) & 15], '%', r7[((r15 >>> 10) & 3) | 8], r7[(r15 >>> 6) & 15], '%', r7[((r15 >>> 4) & 3) | 8], r7[r15 & 15]};
    L31:
        throw new IllegalArgumentException("Invalid unicode character value " + r15);
    }

    @Override // com.google.common.escape.UnicodeEscaper
    protected int f(CharSequence r4, int r5, int r6) {
        Preconditions.t(r4);
    L3:
        if (r5 >= r6) goto L10;
        char r3 = r4.charAt(r5);
        boolean[] r7 = this.f37807c;
        if (r3 >= r7.length) goto L10;
        if (r7[r3] == false) goto L10;
        r5 = r5 + 1;
    L10:
        return r5;
    }
}

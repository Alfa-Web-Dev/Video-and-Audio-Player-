package com.google.api.client.util.escape;

/* JADX INFO: loaded from: classes4.dex */
public abstract class UnicodeEscaper extends Escaper {
    public UnicodeEscaper() {
    }

    protected static int b(CharSequence r5, int r6, int r7) {
        if (r6 >= r7) goto L23;
        int r3 = r6 + 1;
        char r4 = r5.charAt(r6);
        if (r4 >= 55296) goto L6;
    L21:
        return r4;
    L6:
        if (r4 > 57343) goto L21;
        if (r4 > 56319) goto L19;
        if (r3 == r7) goto L12;
        char r8 = r5.charAt(r3);
        if (Character.isLowSurrogate(r8) == true) goto L16;
        StringBuilder r9 = new StringBuilder(83);
        r9.append("Expected low surrogate but got char '");
        r9.append(r8);
        r9.append("' with value ");
        r9.append(r8);
        r9.append(" at index ");
        r9.append(r3);
        throw new IllegalArgumentException(r9.toString());
    L16:
        return Character.toCodePoint(r4, r8);
    L12:
        return -r4;
    L19:
        StringBuilder r10 = new StringBuilder(82);
        r10.append("Unexpected low surrogate character '");
        r10.append(r4);
        r10.append("' with value ");
        r10.append(r4);
        r10.append(" at index ");
        r10.append(r6);
        throw new IllegalArgumentException(r10.toString());
    L23:
        throw new IndexOutOfBoundsException("Index exceeds specified range");
    }

    private static char[] e(char[] r3, int r4, int r5) {
        char[] r6 = new char[r5];
        if (r4 <= 0) goto L5;
        System.arraycopy(r3, 0, r6, 0, r4);
    L5:
        return r6;
    }

    protected abstract char[] c(int r3);

    protected final String d(String r12, int r13) {
        int r3 = r12.length();
        char[] r4 = Platform.a();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r13 >= r3) goto L24;
        int r7 = b(r12, r13, r3);
        if (r7 < 0) goto L23;
        char[] r8 = c(r7);
        if (Character.isSupplementaryCodePoint(r7) == false) goto L9;
        int r9 = 2;
    L10:
        int r10 = r9 + r13;
        if (r8 == null) goto L21;
        int r11 = r13 - r5;
        int r14 = r6 + r11;
        int r15 = r8.length + r14;
        if (r4.length >= r15) goto L15;
        r4 = e(r4, r6, ((r15 + r3) - r13) + 32);
    L15:
        if (r11 <= 0) goto L18;
        r12.getChars(r5, r13, r4, r6);
        r6 = r14;
    L18:
        if (r8.length <= 0) goto L20;
        System.arraycopy(r8, 0, r4, r6, r8.length);
        r6 = r6 + r8.length;
    L20:
        r5 = r10;
    L21:
        r13 = f(r12, r10, r3);
        goto L3
    L9:
        r9 = 1;
        goto L10
    L23:
        throw new IllegalArgumentException("Trailing high surrogate at end of input");
    L24:
        int r16 = r3 - r5;
        if (r16 <= 0) goto L31;
        int r17 = r16 + r6;
        if (r4.length >= r17) goto L29;
        r4 = e(r4, r6, r17);
    L29:
        r12.getChars(r5, r3, r4, r6);
        r6 = r17;
    L31:
        return new String(r4, 0, r6);
    }

    protected abstract int f(CharSequence r3, int r4, int r5);
}

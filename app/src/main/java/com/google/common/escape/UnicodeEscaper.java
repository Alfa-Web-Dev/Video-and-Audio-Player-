package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class UnicodeEscaper extends Escaper {
    protected UnicodeEscaper() {
    }

    protected static int b(CharSequence r7, int r8, int r9) {
        Preconditions.t(r7);
        if (r8 >= r9) goto L24;
        int r3 = r8 + 1;
        char r4 = r7.charAt(r8);
        if (r4 >= 55296) goto L7;
    L22:
        return r4;
    L7:
        if (r4 > 57343) goto L22;
        if (r4 > 56319) goto L21;
        if (r3 == r9) goto L13;
        char r10 = r7.charAt(r3);
        if (Character.isLowSurrogate(r10) == false) goto L19;
        return Character.toCodePoint(r4, r10);
    L19:
        throw new IllegalArgumentException("Expected low surrogate but got char '" + r10 + "' with value " + r10 + " at index " + r3 + " in '" + r7 + "'");
    L13:
        return -r4;
    L21:
        throw new IllegalArgumentException("Unexpected low surrogate character '" + r4 + "' with value " + r4 + " at index " + r8 + " in '" + r7 + "'");
    L24:
        throw new IndexOutOfBoundsException("Index exceeds specified range");
    }

    private static char[] e(char[] r3, int r4, int r5) {
        if (r5 < 0) goto L8;
        char[] r6 = new char[r5];
        if (r4 <= 0) goto L6;
        System.arraycopy(r3, 0, r6, 0, r4);
    L6:
        return r6;
    L8:
        throw new AssertionError("Cannot increase internal buffer any further");
    }

    @Override // com.google.common.escape.Escaper
    public String a(String r3) {
        Preconditions.t(r3);
        int r4 = r3.length();
        int r5 = f(r3, 0, r4);
        if (r5 != r4) goto L6;
        return r3;
    L6:
        return d(r3, r5);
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
        r4 = e(r4, r6, (r15 + (r3 - r13)) + 32);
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

    protected int f(CharSequence r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L13;
        int r6 = b(r3, r4, r5);
        if (r6 < 0) goto L13;
        if (c(r6) != null) goto L13;
        if (Character.isSupplementaryCodePoint(r6) == false) goto L11;
        int r7 = 2;
    L12:
        r4 = r4 + r7;
        goto L2
    L11:
        r7 = 1;
    L13:
        return r4;
    }
}

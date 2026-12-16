package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class CharEscaper extends Escaper {
    protected CharEscaper() {
    }

    private static char[] d(char[] r3, int r4, int r5) {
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
    public String a(String r4) {
        Preconditions.t(r4);
        int r3 = r4.length();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        if (b(r4.charAt(r5)) != null) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return c(r4, r5);
    L9:
        return r4;
    }

    protected abstract char[] b(char r3);

    protected final String c(String r12, int r13) {
        int r3 = r12.length();
        char[] r4 = Platform.a();
        int r5 = r4.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r13 >= r3) goto L16;
        char[] r8 = b(r12.charAt(r13));
        if (r8 == null) goto L15;
        int r9 = r8.length;
        int r10 = r13 - r6;
        int r11 = r7 + r10;
        int r14 = r11 + r9;
        if (r5 >= r14) goto L10;
        r5 = ((r3 - r13) * 2) + r14;
        r4 = d(r4, r7, r5);
    L10:
        if (r10 <= 0) goto L12;
        r12.getChars(r6, r13, r4, r7);
        r7 = r11;
    L12:
        if (r9 <= 0) goto L14;
        System.arraycopy(r8, 0, r4, r7, r9);
        r7 = r7 + r9;
    L14:
        r6 = r13 + 1;
    L15:
        r13 = r13 + 1;
        goto L3
    L16:
        int r15 = r3 - r6;
        if (r15 <= 0) goto L23;
        int r16 = r15 + r7;
        if (r5 >= r16) goto L21;
        r4 = d(r4, r7, r16);
    L21:
        r12.getChars(r6, r3, r4, r7);
        r7 = r16;
    L23:
        return new String(r4, 0, r7);
    }
}

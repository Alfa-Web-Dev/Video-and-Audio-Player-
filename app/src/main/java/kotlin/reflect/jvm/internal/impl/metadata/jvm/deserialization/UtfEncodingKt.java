package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class UtfEncodingKt {
    public static final byte[] a(String[] r10) {
        Intrinsics.h(r10, "strings");
        int r3 = r10.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5 = r5 + r10[r4].length();
        r4 = r4 + 1;
        goto L3
    L5:
        byte[] r6 = new byte[r5];
        int r7 = r10.length;
        int r8 = 0;
        int r9 = 0;
    L6:
        if (r8 >= r7) goto L11;
        String r11 = r10[r8];
        int r12 = r11.length();
        int r13 = 0;
    L8:
        if (r13 >= r12) goto L10;
        r6[r9] = (byte) r11.charAt(r13);
        r13 = r13 + 1;
        r9 = r9 + 1;
        goto L8
    L10:
        r8 = r8 + 1;
        goto L6
    L11:
        return r6;
    }
}

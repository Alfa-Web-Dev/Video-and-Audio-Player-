package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CapitalizeDecapitalizeKt {
    public static final String a(String r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.length() != 0) goto L5;
        return r3;
    L5:
        char r4 = r3.charAt(0);
        if ('a' <= r4) goto L8;
        return r3;
    L8:
        if (r4 >= '{') goto L12;
        char r5 = Character.toUpperCase(r4);
        String r6 = r3.substring(1);
        Intrinsics.g(r6, "this as java.lang.String).substring(startIndex)");
        return r5 + r6;
    L12:
        return r3;
    }

    public static final String b(String r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.length() != 0) goto L5;
        return r3;
    L5:
        char r4 = r3.charAt(0);
        if ('A' <= r4) goto L8;
        return r3;
    L8:
        if (r4 >= '[') goto L12;
        char r5 = Character.toLowerCase(r4);
        String r6 = r3.substring(1);
        Intrinsics.g(r6, "this as java.lang.String).substring(startIndex)");
        return r5 + r6;
    L12:
        return r3;
    }

    public static final String c(String r6, boolean r7) {
        Intrinsics.h(r6, "<this>");
        if (r6.length() != 0) goto L6;
        return r6;
    L6:
        if (d(r6, 0, r7) == true) goto L9;
        return r6;
    L9:
        if (r6.length() != 1) goto L11;
    L26:
        if (r7 == false) goto L30;
        return b(r6);
    L30:
        if (r6.length() <= 0) goto L36;
        char r8 = Character.toLowerCase(r6.charAt(0));
        String r9 = r6.substring(1);
        Intrinsics.g(r9, "this as java.lang.String).substring(startIndex)");
        return r8 + r9;
    L36:
        return r6;
    L11:
        if (d(r6, 1, r7) == false) goto L26;
        Iterator<Integer> r3 = StringsKt.m0(r6).iterator();
    L15:
        if (r3.hasNext() == false) goto L19;
        Integer r4 = r3.next();
        if (d(r6, r4.intValue(), r7) == true) goto L15;
    L20:
        Integer r5 = r4;
        if (r5 == null) goto L25;
        int r10 = r5.intValue() - 1;
        StringBuilder r11 = new StringBuilder();
        String r12 = r6.substring(0, r10);
        Intrinsics.g(r12, "this as java.lang.String…ing(startIndex, endIndex)");
        r11.append(e(r12, r7));
        String r13 = r6.substring(r10);
        Intrinsics.g(r13, "this as java.lang.String).substring(startIndex)");
        r11.append(r13);
        return r11.toString();
    L25:
        return e(r6, r7);
    L19:
        r4 = null;
        goto L20
    }

    private static final boolean d(String r3, int r4, boolean r5) {
        char r6 = r3.charAt(r4);
        if (r5 == false) goto L12;
        if ('A' <= r6) goto L7;
    L10:
        return false;
    L7:
        if (r6 >= '[') goto L10;
        return true;
    L12:
        return Character.isUpperCase(r6);
    }

    private static final String e(String r3, boolean r4) {
        if (r4 == true) goto L4;
        String r5 = r3.toLowerCase(Locale.ROOT);
        Intrinsics.g(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return r5;
    L4:
        return f(r3);
    }

    public static final String f(String r5) {
        Intrinsics.h(r5, "<this>");
        StringBuilder r3 = new StringBuilder(r5.length());
        int r4 = r5.length();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L10;
        char r7 = r5.charAt(r6);
        if ('A' > r7) goto L9;
        if (r7 >= '[') goto L9;
        r7 = Character.toLowerCase(r7);
    L9:
        r3.append(r7);
        r6 = r6 + 1;
        goto L3
    L10:
        String r8 = r3.toString();
        Intrinsics.g(r8, "builder.toString()");
        return r8;
    }
}

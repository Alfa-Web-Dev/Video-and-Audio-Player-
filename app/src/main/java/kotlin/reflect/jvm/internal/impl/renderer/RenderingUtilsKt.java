package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RenderingUtilsKt {
    public static final String a(FqNameUnsafe r3) {
        Intrinsics.h(r3, "<this>");
        List r4 = r3.h();
        Intrinsics.g(r4, "pathSegments()");
        return c(r4);
    }

    public static final String b(Name r3) {
        Intrinsics.h(r3, "<this>");
        if (e(r3) == false) goto L6;
        StringBuilder r4 = new StringBuilder();
        String r5 = r3.d();
        Intrinsics.g(r5, "asString()");
        r4.append('`' + r5);
        r4.append('`');
        return r4.toString();
    L6:
        String r6 = r3.d();
        Intrinsics.g(r6, "asString()");
        return r6;
    }

    public static final String c(List r3) {
        Intrinsics.h(r3, "pathSegments");
        StringBuilder r4 = new StringBuilder();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Name r6 = (Name) r5.next();
        if (r4.length() <= 0) goto L8;
        r4.append(".");
    L8:
        r4.append(b(r6));
        goto L4
    L9:
        String r7 = r4.toString();
        Intrinsics.g(r7, "StringBuilder().apply(builderAction).toString()");
        return r7;
    }

    public static final String d(String r4, String r5, String r6, String r7, String r8) {
        Intrinsics.h(r4, "lowerRendered");
        Intrinsics.h(r5, "lowerPrefix");
        Intrinsics.h(r6, "upperRendered");
        Intrinsics.h(r7, "upperPrefix");
        Intrinsics.h(r8, "foldedPrefix");
        if (StringsKt.a0(r4, r5, false, 2, null) == true) goto L5;
    L13:
        return null;
    L5:
        if (StringsKt.a0(r6, r7, false, 2, null) == false) goto L13;
        String r9 = r4.substring(r5.length());
        Intrinsics.g(r9, "this as java.lang.String).substring(startIndex)");
        String r10 = r6.substring(r7.length());
        Intrinsics.g(r10, "this as java.lang.String).substring(startIndex)");
        String r11 = r8 + r9;
        if (Intrinsics.c(r9, r10) == false) goto L10;
        return r11;
    L10:
        if (f(r9, r10) == false) goto L13;
        return r11 + '!';
    }

    private static final boolean e(Name r4) {
        String r5 = r4.d();
        Intrinsics.g(r5, "asString()");
        if (KeywordStringsGenerated.f89643a.contains(r5) == true) goto L14;
        int r3 = 0;
    L6:
        if (r3 >= r5.length()) goto L13;
        char r6 = r5.charAt(r3);
        if (Character.isLetterOrDigit(r6) == true) goto L12;
        if (r6 == '_') goto L12;
        return true;
    L12:
        r3 = r3 + 1;
        goto L6
    L13:
        return false;
    L14:
        return true;
    }

    public static final boolean f(String r7, String r8) {
        Intrinsics.h(r7, "lower");
        Intrinsics.h(r8, "upper");
        if (Intrinsics.c(r7, StringsKt.U(r8, "?", "", false, 4, null)) == false) goto L5;
        return true;
    L5:
        if (StringsKt.K(r8, "?", false, 2, null) == false) goto L9;
        if (Intrinsics.c(r7 + '?', r8) == false) goto L9;
        return true;
    L9:
        if (Intrinsics.c('(' + r7 + ")?", r8) == true) goto L15;
        return false;
    L15:
        return true;
    }
}

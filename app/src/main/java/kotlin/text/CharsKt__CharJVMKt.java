package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "", "c", "(C)Z", "Ljava/util/Locale;", "locale", "", "e", "(CLjava/util/Locale;)Ljava/lang/String;", "d", "char", "", "radix", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(CI)I", "a", "(I)I", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/CharsKt")
class CharsKt__CharJVMKt {
    public static int a(int r4) {
        if (2 > r4) goto L8;
        if (r4 >= 37) goto L8;
        return r4;
    L8:
        throw new IllegalArgumentException("radix " + r4 + " was not in valid range " + new IntRange(2, 36));
    }

    public static final int b(char r3, int r4) {
        return Character.digit(r3, r4);
    }

    public static boolean c(char r3) {
        if (Character.isWhitespace(r3) == false) goto L5;
        return true;
    L5:
        if (Character.isSpaceChar(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static String d(char r3, Locale r4) {
        Intrinsics.h(r4, "locale");
        String r5 = e(r3, r4);
        if (r5.length() > 1) goto L5;
        String r6 = String.valueOf(r3);
        Intrinsics.f(r6, "null cannot be cast to non-null type java.lang.String");
        String r7 = r6.toUpperCase(Locale.ROOT);
        Intrinsics.g(r7, "toUpperCase(...)");
        if (Intrinsics.c(r5, r7) == true) goto L13;
    L11:
        return r5;
    L13:
        return String.valueOf(Character.toTitleCase(r3));
    L5:
        if (r3 == 329) goto L11;
        char r8 = r5.charAt(0);
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.String");
        String r9 = r5.substring(1);
        Intrinsics.g(r9, "substring(...)");
        Intrinsics.f(r9, "null cannot be cast to non-null type java.lang.String");
        String r10 = r9.toLowerCase(Locale.ROOT);
        Intrinsics.g(r10, "toLowerCase(...)");
        return r8 + r10;
    }

    public static String e(char r3, Locale r4) {
        Intrinsics.h(r4, "locale");
        String r5 = String.valueOf(r3);
        Intrinsics.f(r5, "null cannot be cast to non-null type java.lang.String");
        String r6 = r5.toUpperCase(r4);
        Intrinsics.g(r6, "toUpperCase(...)");
        return r6;
    }
}

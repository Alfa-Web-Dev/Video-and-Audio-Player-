package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "", "y", "(Ljava/lang/String;)Ljava/lang/Integer;", "radix", "z", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)Ljava/lang/Long;", "B", "(Ljava/lang/String;I)Ljava/lang/Long;", "input", "", "x", "(Ljava/lang/String;)Ljava/lang/Void;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
class StringsKt__StringNumberConversionsKt extends StringsKt__StringNumberConversionsJVMKt {
    public static Long A(String r3) {
        Intrinsics.h(r3, "<this>");
        return B(r3, 10);
    }

    public static final Long B(String r20, int r21) {
        Intrinsics.h(r20, "<this>");
        CharsKt__CharJVMKt.a(r21);
        int r3 = r20.length();
        Long r4 = null;
        if (r3 != 0) goto L5;
        return null;
    L5:
        int r5 = 0;
        char r6 = r20.charAt(0);
        long r7 = -9223372036854775807L;
        if (Intrinsics.j(r6, 48) >= 0) goto L17;
        boolean r8 = true;
        if (r3 != 1) goto L11;
        return null;
    L11:
        if (r6 != '+') goto L13;
        r8 = false;
        r5 = 1;
    L18:
        long r11 = 0;
        long r13 = -256204778801521550L;
    L19:
        if (r5 >= r3) goto L36;
        int r9 = CharsKt__CharJVMKt.b(r20.charAt(r5), r21);
        if (r9 < 0) goto L22;
        if (r11 < r13) goto L26;
    L30:
        Long r15 = r4;
        int r16 = r5;
        long r12 = r11 * ((long) r21);
        long r10 = r9;
        if (r12 < (r7 + r10)) goto L34;
        r11 = r12 - r10;
        r5 = r16 + 1;
        r4 = r15;
        goto L19
    L34:
        return r15;
    L26:
        if (r13 != (-256204778801521550L)) goto L31;
        r13 = r7 / ((long) r21);
        if (r11 >= r13) goto L30;
        return r4;
    L31:
        return r4;
    L22:
        return r4;
    L36:
        if (r8 == false) goto L40;
        return Long.valueOf(r11);
    L40:
        return Long.valueOf(-r11);
    L13:
        if (r6 == '-') goto L15;
        return null;
    L15:
        r7 = Long.MIN_VALUE;
        r5 = 1;
        goto L18
    L17:
        r8 = false;
        goto L18
    }

    public static final Void x(String r3) {
        Intrinsics.h(r3, "input");
        throw new NumberFormatException("Invalid number format: '" + r3 + '\'');
    }

    public static Integer y(String r3) {
        Intrinsics.h(r3, "<this>");
        return z(r3, 10);
    }

    public static final Integer z(String r10, int r11) {
        Intrinsics.h(r10, "<this>");
        CharsKt__CharJVMKt.a(r11);
        int r3 = r10.length();
        if (r3 != 0) goto L5;
        return null;
    L5:
        int r4 = 0;
        char r5 = r10.charAt(0);
        int r6 = Intrinsics.j(r5, 48);
        int r7 = C.RATE_UNSET_INT;
        if (r6 >= 0) goto L17;
        int r8 = 1;
        if (r3 != 1) goto L11;
        return null;
    L11:
        if (r5 != '+') goto L13;
        boolean r9 = false;
    L18:
        int r12 = -59652323;
    L19:
        if (r8 >= r3) goto L32;
        int r13 = CharsKt__CharJVMKt.b(r10.charAt(r8), r11);
        if (r13 < 0) goto L22;
        if (r4 >= r12) goto L28;
        if (r12 != (-59652323)) goto L27;
        r12 = r7 / r11;
        if (r4 >= r12) goto L28;
    L27:
        return null;
    L28:
        int r14 = r4 * r11;
        if (r14 < (r7 + r13)) goto L30;
        r4 = r14 - r13;
        r8 = r8 + 1;
        goto L19
    L30:
        return null;
    L22:
        return null;
    L32:
        if (r9 == false) goto L36;
        return Integer.valueOf(r4);
    L36:
        return Integer.valueOf(-r4);
    L13:
        if (r5 == '-') goto L15;
        return null;
    L15:
        r7 = Integer.MIN_VALUE;
        r9 = true;
        goto L18
    L17:
        r9 = false;
        r8 = 0;
        goto L18
    }
}

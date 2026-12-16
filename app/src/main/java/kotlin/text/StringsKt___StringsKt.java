package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.SlidingWindowKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0019\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\n\u001a\u0011\u0010\u000e\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u0019*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"", "", "H1", "(Ljava/lang/CharSequence;)C", "I1", "K1", "", "", "n", "F1", "(Ljava/lang/String;I)Ljava/lang/String;", "G1", "L1", "M1", "J1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "size", "", "E1", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "step", "", "partialWindows", "N1", "(Ljava/lang/CharSequence;IIZ)Ljava/util/List;", "R", "Lkotlin/Function1;", "transform", "O1", "(Ljava/lang/CharSequence;IIZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension
class StringsKt___StringsKt extends StringsKt___StringsJvmKt {
    public static /* synthetic */ String D1(CharSequence r3) {
        return P1(r3);
    }

    public static List E1(CharSequence r3, int r4) {
        Intrinsics.h(r3, "<this>");
        return N1(r3, r4, r4, true);
    }

    public static String F1(String r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L7;
        String r5 = r3.substring(RangesKt.h(r4, r3.length()));
        Intrinsics.g(r5, "substring(...)");
        return r5;
    L7:
        throw new IllegalArgumentException(("Requested character count " + r4 + " is less than zero.").toString());
    }

    public static String G1(String r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L7;
        return L1(r3, RangesKt.e(r3.length() - r4, 0));
    L7:
        throw new IllegalArgumentException(("Requested character count " + r4 + " is less than zero.").toString());
    }

    public static char H1(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.length() == 0) goto L7;
        return r3.charAt(0);
    L7:
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char I1(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.length() == 0) goto L7;
        return r3.charAt(StringsKt__StringsKt.n0(r3));
    L7:
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static CharSequence J1(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        return new StringBuilder(r3).reverse();
    }

    public static char K1(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.length();
        if (r4 == 0) goto L11;
        if (r4 != 1) goto L9;
        return r3.charAt(0);
    L9:
        throw new IllegalArgumentException("Char sequence has more than one element.");
    L11:
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String L1(String r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L7;
        String r5 = r3.substring(0, RangesKt.h(r4, r3.length()));
        Intrinsics.g(r5, "substring(...)");
        return r5;
    L7:
        throw new IllegalArgumentException(("Requested character count " + r4 + " is less than zero.").toString());
    }

    public static String M1(String r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L7;
        int r5 = r3.length();
        String r6 = r3.substring(r5 - RangesKt.h(r4, r5));
        Intrinsics.g(r6, "substring(...)");
        return r6;
    L7:
        throw new IllegalArgumentException(("Requested character count " + r4 + " is less than zero.").toString());
    }

    public static final List N1(CharSequence r3, int r4, int r5, boolean r6) {
        Intrinsics.h(r3, "<this>");
        return O1(r3, r4, r5, r6, new i());
    }

    public static final List O1(CharSequence r4, int r5, int r6, boolean r7, Function1 r8) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r8, "transform");
        SlidingWindowKt.a(r5, r6);
        int r3 = r4.length();
        int r9 = r3 / r6;
        int r10 = 0;
        if ((r3 % r6) != 0) goto L5;
        int r11 = 0;
    L6:
        ArrayList r12 = new ArrayList(r9 + r11);
    L7:
        if (r10 < 0) goto L15;
        if (r10 >= r3) goto L15;
        int r13 = r10 + r5;
        if (r13 < 0) goto L12;
        if (r13 > r3) goto L12;
    L14:
        r12.add(r8.invoke(r4.subSequence(r10, r13)));
        r10 = r10 + r6;
    L12:
        if (r7 == false) goto L15;
        r13 = r3;
    L15:
        return r12;
    L5:
        r11 = 1;
        goto L6
    }

    private static final String P1(CharSequence r3) {
        Intrinsics.h(r3, "it");
        return r3.toString();
    }
}

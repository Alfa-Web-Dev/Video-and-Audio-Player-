package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.unsigned.UArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"T", "", "other", "", "d", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "", "e", "([Ljava/lang/Object;)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "result", "", "processed", "", "f", "([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
@SourceDebugExtension
class ArraysKt__ArraysKt extends ArraysKt__ArraysJVMKt {
    public static boolean d(Object[] r7, Object[] r8) {
        if (r7 != r8) goto L6;
        return true;
    L6:
        if (r7 == null) goto L116;
        if (r8 == null) goto L116;
        if (r7.length != r8.length) goto L116;
        int r3 = r7.length;
        int r4 = 0;
    L12:
        if (r4 >= r3) goto L115;
        Object r5 = r7[r4];
        Object r6 = r8[r4];
        if (r5 == r6) goto L113;
        if (r5 == null) goto L114;
        if (r6 == null) goto L114;
        if ((r5 instanceof Object[]) == false) goto L27;
        if ((r6 instanceof Object[]) == false) goto L27;
        if (d((Object[]) r5, (Object[]) r6) == true) goto L113;
        return false;
    L27:
        if ((r5 instanceof byte[]) == false) goto L34;
        if ((r6 instanceof byte[]) == false) goto L34;
        if (Arrays.equals((byte[]) r5, (byte[]) r6) == true) goto L113;
        return false;
    L34:
        if ((r5 instanceof short[]) == false) goto L41;
        if ((r6 instanceof short[]) == false) goto L41;
        if (Arrays.equals((short[]) r5, (short[]) r6) == true) goto L113;
        return false;
    L41:
        if ((r5 instanceof int[]) == false) goto L48;
        if ((r6 instanceof int[]) == false) goto L48;
        if (Arrays.equals((int[]) r5, (int[]) r6) == true) goto L113;
        return false;
    L48:
        if ((r5 instanceof long[]) == false) goto L55;
        if ((r6 instanceof long[]) == false) goto L55;
        if (Arrays.equals((long[]) r5, (long[]) r6) == true) goto L113;
        return false;
    L55:
        if ((r5 instanceof float[]) == false) goto L62;
        if ((r6 instanceof float[]) == false) goto L62;
        if (Arrays.equals((float[]) r5, (float[]) r6) == true) goto L113;
        return false;
    L62:
        if ((r5 instanceof double[]) == false) goto L69;
        if ((r6 instanceof double[]) == false) goto L69;
        if (Arrays.equals((double[]) r5, (double[]) r6) == true) goto L113;
        return false;
    L69:
        if ((r5 instanceof char[]) == false) goto L76;
        if ((r6 instanceof char[]) == false) goto L76;
        if (Arrays.equals((char[]) r5, (char[]) r6) == true) goto L113;
        return false;
    L76:
        if ((r5 instanceof boolean[]) == false) goto L83;
        if ((r6 instanceof boolean[]) == false) goto L83;
        if (Arrays.equals((boolean[]) r5, (boolean[]) r6) == true) goto L113;
        return false;
    L83:
        if ((r5 instanceof UByteArray) == false) goto L90;
        if ((r6 instanceof UByteArray) == false) goto L90;
        if (UArraysKt.c(((UByteArray) r5).x(), ((UByteArray) r6).x()) == true) goto L113;
        return false;
    L90:
        if ((r5 instanceof UShortArray) == false) goto L97;
        if ((r6 instanceof UShortArray) == false) goto L97;
        if (UArraysKt.a(((UShortArray) r5).x(), ((UShortArray) r6).x()) == true) goto L113;
        return false;
    L97:
        if ((r5 instanceof UIntArray) == false) goto L104;
        if ((r6 instanceof UIntArray) == false) goto L104;
        if (UArraysKt.b(((UIntArray) r5).x(), ((UIntArray) r6).x()) == true) goto L113;
        return false;
    L104:
        if ((r5 instanceof ULongArray) == false) goto L111;
        if ((r6 instanceof ULongArray) == false) goto L111;
        if (UArraysKt.d(((ULongArray) r5).x(), ((ULongArray) r6).x()) == true) goto L113;
        return false;
    L111:
        if (Intrinsics.c(r5, r6) == true) goto L113;
        return false;
    L114:
        return false;
    L113:
        r4 = r4 + 1;
        goto L12
    L115:
        return true;
    L116:
        return false;
    }

    public static String e(Object[] r3) {
        if (r3 != null) goto L5;
        return "null";
    L5:
        StringBuilder r4 = new StringBuilder((RangesKt.h(r3.length, 429496729) * 5) + 2);
        f(r3, r4, new ArrayList());
        return r4.toString();
    }

    private static final void f(Object[] r5, StringBuilder r6, List r7) {
        if (r7.contains(r5) == false) goto L6;
        r6.append("[...]");
        return;
    L6:
        r7.add(r5);
        r6.append('[');
        int r3 = r5.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L54;
        if (r4 == 0) goto L10;
        r6.append(", ");
    L10:
        Object r8 = r5[r4];
        if (r8 != null) goto L14;
        r6.append("null");
    L53:
        r4 = r4 + 1;
        goto L7
    L14:
        if ((r8 instanceof Object[]) == false) goto L17;
        f((Object[]) r8, r6, r7);
        Unit r9 = Unit.f86163a;
        goto L53
    L17:
        if ((r8 instanceof byte[]) == false) goto L20;
        String r10 = Arrays.toString((byte[]) r8);
        Intrinsics.g(r10, "toString(...)");
        r6.append(r10);
        goto L53
    L20:
        if ((r8 instanceof short[]) == false) goto L23;
        String r11 = Arrays.toString((short[]) r8);
        Intrinsics.g(r11, "toString(...)");
        r6.append(r11);
        goto L53
    L23:
        if ((r8 instanceof int[]) == false) goto L26;
        String r12 = Arrays.toString((int[]) r8);
        Intrinsics.g(r12, "toString(...)");
        r6.append(r12);
        goto L53
    L26:
        if ((r8 instanceof long[]) == false) goto L29;
        String r13 = Arrays.toString((long[]) r8);
        Intrinsics.g(r13, "toString(...)");
        r6.append(r13);
        goto L53
    L29:
        if ((r8 instanceof float[]) == false) goto L32;
        String r14 = Arrays.toString((float[]) r8);
        Intrinsics.g(r14, "toString(...)");
        r6.append(r14);
        goto L53
    L32:
        if ((r8 instanceof double[]) == false) goto L35;
        String r15 = Arrays.toString((double[]) r8);
        Intrinsics.g(r15, "toString(...)");
        r6.append(r15);
        goto L53
    L35:
        if ((r8 instanceof char[]) == false) goto L38;
        String r16 = Arrays.toString((char[]) r8);
        Intrinsics.g(r16, "toString(...)");
        r6.append(r16);
        goto L53
    L38:
        if ((r8 instanceof boolean[]) == false) goto L41;
        String r17 = Arrays.toString((boolean[]) r8);
        Intrinsics.g(r17, "toString(...)");
        r6.append(r17);
        goto L53
    L41:
        if ((r8 instanceof UByteArray) == false) goto L44;
        r6.append(UArraysKt.e(((UByteArray) r8).x()));
        goto L53
    L44:
        if ((r8 instanceof UShortArray) == false) goto L47;
        r6.append(UArraysKt.g(((UShortArray) r8).x()));
        goto L53
    L47:
        if ((r8 instanceof UIntArray) == false) goto L50;
        r6.append(UArraysKt.f(((UIntArray) r8).x()));
        goto L53
    L50:
        if ((r8 instanceof ULongArray) == false) goto L52;
        r6.append(UArraysKt.h(((ULongArray) r8).x()));
        goto L53
    L52:
        r6.append(r8.toString());
        goto L53
    L54:
        r6.append(']');
        r7.remove(CollectionsKt__CollectionsKt.p(r7));
    }
}

package kotlin.text;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u000b\u0010\n\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\f\u0010\n\u001a#\u0010\u0010\u001a\u00020\b*\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0018\u001a\u00020\u0017*\u00020\bH\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%\u001a#\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b&\u0010#\u001a#\u0010'\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b'\u0010%\u001a#\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b(\u0010#\u001a#\u0010)\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b)\u0010%\u001a#\u0010*\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b*\u0010#\u001a#\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b+\u0010%\u001a)\u0010/\u001a\u00020\b*\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b/\u00100\u001a!\u00101\u001a\u00020\b*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b1\u00102\u001a\u0019\u00104\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u00020\b¢\u0006\u0004\b4\u00105\u001a\u0019\u00107\u001a\u00020\u0000*\u00020\u00002\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b7\u00105\u001a!\u00108\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u00020\b2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b8\u00109\u001a\u0019\u0010:\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b:\u00105\u001a;\u0010?\u001a\u00020\u0014*\u00020\b2\u0006\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u0014H\u0000¢\u0006\u0004\b?\u0010@\u001a#\u0010B\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bB\u0010C\u001a#\u0010D\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bD\u0010C\u001a#\u0010E\u001a\u00020\u0014*\u00020\b2\u0006\u00103\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bE\u0010F\u001a#\u0010G\u001a\u00020\u0014*\u00020\b2\u0006\u00106\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bG\u0010F\u001a-\u0010H\u001a\u00020\r*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bH\u0010I\u001a-\u0010J\u001a\u00020\r*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bJ\u0010I\u001a=\u0010L\u001a\u00020\r*\u00020\b2\u0006\u0010<\u001a\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00142\b\b\u0002\u0010K\u001a\u00020\u0014H\u0002¢\u0006\u0004\bL\u0010M\u001aG\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000\u0018\u00010P*\u00020\b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00000N2\u0006\u0010,\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00142\u0006\u0010K\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010R\u001a-\u0010S\u001a\u00020\r*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bS\u0010T\u001a-\u0010V\u001a\u00020\r*\u00020\b2\u0006\u0010U\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bV\u0010W\u001a-\u0010X\u001a\u00020\r*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bX\u0010T\u001a-\u0010Y\u001a\u00020\r*\u00020\b2\u0006\u0010U\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bY\u0010W\u001a&\u0010Z\u001a\u00020\u0014*\u00020\b2\u0006\u0010<\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\bZ\u0010F\u001a&\u0010[\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b[\u0010C\u001a?\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001a0^*\u00020\b2\u0006\u0010\\\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\b_\u0010`\u001aG\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001a0^*\u00020\b2\u000e\u0010\\\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000a2\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010e\u001a\u00020d2\u0006\u0010]\u001a\u00020\rH\u0000¢\u0006\u0004\be\u0010f\u001a?\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00000g*\u00020\b2\u0012\u0010\\\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000a\"\u00020\u00002\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\r¢\u0006\u0004\bh\u0010i\u001a7\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00000g*\u00020\b2\n\u0010\\\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\r¢\u0006\u0004\bj\u0010k\u001a1\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00000g*\u00020\b2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\bl\u0010m\u001a\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00000^*\u00020\b¢\u0006\u0004\bn\u0010o\u001a\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00000g*\u00020\b¢\u0006\u0004\bp\u0010q\u001a\u0015\u0010r\u001a\u0004\u0018\u00010\u0014*\u00020\u0000H\u0007¢\u0006\u0004\br\u0010s\"\u0015\u0010v\u001a\u00020\u001a*\u00020\b8F¢\u0006\u0006\u001a\u0004\bt\u0010u\"\u0015\u0010y\u001a\u00020\r*\u00020\b8F¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006z"}, d2 = {"", "", "", "chars", "y1", "(Ljava/lang/String;[C)Ljava/lang/String;", "C1", "A1", "", "x1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "B1", "z1", "", "length", "padChar", "F0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "G0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "w0", "(Ljava/lang/CharSequence;)Z", "Lkotlin/collections/CharIterator;", "x0", "(Ljava/lang/CharSequence;)Lkotlin/collections/CharIterator;", "Lkotlin/ranges/IntRange;", "range", "f1", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "e1", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/String;", TtmlNode.RUBY_DELIMITER, "missingDelimiterValue", "o1", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "p1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g1", "h1", "s1", "t1", "k1", "l1", "startIndex", "endIndex", "replacement", "S0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "T0", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "O0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "P0", "R0", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "Q0", "thisOffset", "other", "otherOffset", "ignoreCase", "N0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "a1", "(Ljava/lang/CharSequence;CZ)Z", "h0", "b1", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "i0", "u0", "(Ljava/lang/CharSequence;[CIZ)I", "C0", "last", "q0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "l0", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "o0", "(Ljava/lang/CharSequence;CIZ)I", TypedValues.Custom.S_STRING, "p0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "y0", "z0", "e0", "d0", "delimiters", "limit", "Lkotlin/sequences/Sequence;", "H0", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/Sequence;", "", "I0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", "", "U0", "(I)V", "", "W0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "V0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "X0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "D0", "(Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;", "E0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "w1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "m0", "(Ljava/lang/CharSequence;)Lkotlin/ranges/IntRange;", "indices", "n0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension
class StringsKt__StringsKt extends StringsKt__StringsJVMKt {
    public static /* synthetic */ int A0(CharSequence r3, char r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = n0(r3);
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = false;
    L9:
        return y0(r3, r4, r5, r6);
    }

    public static String A1(String r3, char... r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "chars");
        int r5 = r3.length() - 1;
        if (r5 < 0) goto L10;
    L4:
        int r6 = r5 - 1;
        if (ArraysKt.U(r4, r3.charAt(r5)) == false) goto L6;
        if (r6 < 0) goto L10;
        r5 = r6;
        goto L4
    L6:
        CharSequence r7 = r3.subSequence(0, r5 + 1);
    L12:
        return r7.toString();
    L10:
        r7 = "";
        goto L12
    }

    public static /* synthetic */ int B0(CharSequence r3, String r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = n0(r3);
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = false;
    L9:
        return z0(r3, r4, r5, r6);
    }

    public static CharSequence B1(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.length();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (CharsKt__CharJVMKt.c(r3.charAt(r5)) == false) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return r3.subSequence(r5, r3.length());
    L9:
        return "";
    }

    public static final int C0(CharSequence r4, char[] r5, int r6, boolean r7) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "chars");
        if (r7 == false) goto L5;
    L10:
        int r8 = RangesKt.h(r6, n0(r4));
    L12:
        if ((-1) >= r8) goto L20;
        char r3 = r4.charAt(r8);
        int r9 = r5.length;
        int r10 = 0;
    L14:
        if (r10 >= r9) goto L19;
        if (CharsKt__CharKt.g(r5[r10], r3, r7) == true) goto L17;
        r10 = r10 + 1;
        goto L14
    L17:
        return r8;
    L19:
        r8 = r8 - 1;
        goto L12
    L20:
        return -1;
    L5:
        if (r5.length != 1) goto L10;
        if ((r4 instanceof String) == false) goto L10;
        return ((String) r4).lastIndexOf(ArraysKt.S0(r5), r6);
    }

    public static String C1(String r3, char... r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "chars");
        int r5 = r3.length();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L8;
        if (ArraysKt.U(r4, r3.charAt(r6)) == false) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        CharSequence r7 = r3.subSequence(r6, r3.length());
    L10:
        return r7.toString();
    L8:
        r7 = "";
        goto L10
    }

    public static Sequence D0(final CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        return new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1(r3);
    }

    public static List E0(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        return SequencesKt.V(D0(r3));
    }

    public static final CharSequence F0(CharSequence r3, int r4, char r5) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L16;
        if (r4 <= r3.length()) goto L7;
        StringBuilder r6 = new StringBuilder(r4);
        int r7 = r4 - r3.length();
        int r8 = 1;
        if (1 > r7) goto L13;
    L10:
        r6.append(r5);
        if (r8 == r7) goto L13;
        r8 = r8 + 1;
    L13:
        r6.append(r3);
        return r6;
    L7:
        return r3.subSequence(0, r3.length());
    L16:
        throw new IllegalArgumentException("Desired length " + r4 + " is less than zero.");
    }

    public static String G0(String r3, int r4, char r5) {
        Intrinsics.h(r3, "<this>");
        return F0(r3, r4, r5).toString();
    }

    private static final Sequence H0(CharSequence r3, final char[] r4, int r5, final boolean r6, int r7) {
        U0(r7);
        return new DelimitedRangesSequence(r3, r5, r7, new g(r4, r6));
    }

    private static final Sequence I0(CharSequence r3, String[] r4, int r5, final boolean r6, int r7) {
        U0(r7);
        final List r8 = ArraysKt.h(r4);
        return new DelimitedRangesSequence(r3, r5, r7, new h(r8, r6));
    }

    static /* synthetic */ Sequence J0(CharSequence r3, char[] r4, int r5, boolean r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = false;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = 0;
    L12:
        return H0(r3, r4, r5, r6, r7);
    }

    static /* synthetic */ Sequence K0(CharSequence r3, String[] r4, int r5, boolean r6, int r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r6 = false;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r7 = 0;
    L12:
        return I0(r3, r4, r5, r6, r7);
    }

    private static final Pair L0(char[] r3, boolean r4, CharSequence r5, int r6) {
        Intrinsics.h(r5, "$this$DelimitedRangesSequence");
        int r7 = u0(r5, r3, r6, r4);
        if (r7 >= 0) goto L7;
        return null;
    L7:
        return TuplesKt.a(Integer.valueOf(r7), 1);
    }

    private static final Pair M0(List r3, boolean r4, CharSequence r5, int r6) {
        Intrinsics.h(r5, "$this$DelimitedRangesSequence");
        Pair r7 = l0(r5, r3, r6, r4, false);
        if (r7 != null) goto L5;
        return null;
    L5:
        return TuplesKt.a(r7.j(), Integer.valueOf(((String) r7.k()).length()));
    }

    public static final boolean N0(CharSequence r4, int r5, CharSequence r6, int r7, int r8, boolean r9) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r6, "other");
        if (r7 < 0) goto L18;
        if (r5 < 0) goto L18;
        if (r5 > (r4.length() - r8)) goto L18;
        if (r7 > (r6.length() - r8)) goto L18;
        int r3 = 0;
    L11:
        if (r3 >= r8) goto L16;
        if (CharsKt__CharKt.g(r4.charAt(r5 + r3), r6.charAt(r7 + r3), r9) == false) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return false;
    }

    public static String O0(String r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "prefix");
        if (d1(r3, r4, false, 2, null) == false) goto L6;
        String r5 = r3.substring(r4.length());
        Intrinsics.g(r5, "substring(...)");
        return r5;
    L6:
        return r3;
    }

    public static String P0(String r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "suffix");
        if (k0(r3, r4, false, 2, null) == false) goto L6;
        String r5 = r3.substring(0, r3.length() - r4.length());
        Intrinsics.g(r5, "substring(...)");
        return r5;
    L6:
        return r3;
    }

    public static String Q0(String r3, CharSequence r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, TtmlNode.RUBY_DELIMITER);
        return R0(r3, r4, r4);
    }

    public static final String R0(String r4, CharSequence r5, CharSequence r6) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "prefix");
        Intrinsics.h(r6, "suffix");
        if (r4.length() >= (r5.length() + r6.length())) goto L5;
        return r4;
    L5:
        if (d1(r4, r5, false, 2, null) == true) goto L7;
        return r4;
    L7:
        if (k0(r4, r6, false, 2, null) == false) goto L12;
        String r7 = r4.substring(r5.length(), r4.length() - r6.length());
        Intrinsics.g(r7, "substring(...)");
        return r7;
    L12:
        return r4;
    }

    public static final CharSequence S0(CharSequence r3, int r4, int r5, CharSequence r6) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r6, "replacement");
        if (r5 < r4) goto L7;
        StringBuilder r7 = new StringBuilder();
        r7.append(r3, 0, r4);
        Intrinsics.g(r7, "append(...)");
        r7.append(r6);
        r7.append(r3, r5, r3.length());
        Intrinsics.g(r7, "append(...)");
        return r7;
    L7:
        throw new IndexOutOfBoundsException("End index (" + r5 + ") is less than start index (" + r4 + ").");
    }

    public static CharSequence T0(CharSequence r3, IntRange r4, CharSequence r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "range");
        Intrinsics.h(r5, "replacement");
        return S0(r3, r4.p().intValue(), r4.o().intValue() + 1, r5);
    }

    public static final void U0(int r3) {
        if (r3 < 0) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + r3).toString());
    }

    public static final List V0(CharSequence r7, char[] r8, boolean r9, int r10) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, "delimiters");
        if (r8.length == 1) goto L5;
        Iterable r11 = SequencesKt.v(J0(r7, r8, 0, r9, r10, 2, null));
        ArrayList r12 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator r13 = r11.iterator();
    L8:
        if (r13.hasNext() == false) goto L10;
        r12.add(e1(r7, (IntRange) r13.next()));
        goto L8
    L10:
        return r12;
    L5:
        return X0(r7, String.valueOf(r8[0]), r9, r10);
    }

    public static final List W0(CharSequence r7, String[] r8, boolean r9, int r10) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, "delimiters");
        if (r8.length != 1) goto L9;
        String r3 = r8[0];
        if (r3.length() == 0) goto L9;
        return X0(r7, r3, r9, r10);
    L9:
        Iterable r11 = SequencesKt.v(K0(r7, r8, 0, r9, r10, 2, null));
        ArrayList r12 = new ArrayList(CollectionsKt.y(r11, 10));
        Iterator r13 = r11.iterator();
    L11:
        if (r13.hasNext() == false) goto L13;
        r12.add(e1(r7, (IntRange) r13.next()));
        goto L11
    L13:
        return r12;
    }

    private static final List X0(CharSequence r7, String r8, boolean r9, int r10) {
        U0(r10);
        int r3 = 0;
        int r4 = p0(r7, r8, 0, r9);
        if (r4 == (-1)) goto L23;
        if (r10 == 1) goto L23;
        if (r10 <= 0) goto L9;
        boolean r5 = true;
    L10:
        int r6 = 10;
        if (r5 == false) goto L13;
        r6 = RangesKt.h(r10, 10);
    L13:
        ArrayList r11 = new ArrayList(r6);
    L14:
        r11.add(r7.subSequence(r3, r4).toString());
        r3 = r8.length() + r4;
        if (r5 == true) goto L17;
    L18:
        r4 = p0(r7, r8, r3, r9);
        if (r4 != (-1)) goto L14;
    L20:
        r11.add(r7.subSequence(r3, r7.length()).toString());
        return r11;
    L17:
        if (r11.size() == (r10 - 1)) goto L20;
    L9:
        r5 = false;
    L23:
        return CollectionsKt.e(r7.toString());
    }

    public static /* synthetic */ List Y0(CharSequence r3, char[] r4, boolean r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = false;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        return V0(r3, r4, r5, r6);
    }

    public static /* synthetic */ List Z0(CharSequence r3, String[] r4, boolean r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = false;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = 0;
    L9:
        return W0(r3, r4, r5, r6);
    }

    public static final boolean a1(CharSequence r3, char r4, boolean r5) {
        Intrinsics.h(r3, "<this>");
        if (r3.length() > 0) goto L5;
    L8:
        return false;
    L5:
        if (CharsKt__CharKt.g(r3.charAt(0), r4, r5) == false) goto L8;
        return true;
    }

    public static /* synthetic */ Pair b0(List r3, boolean r4, CharSequence r5, int r6) {
        return M0(r3, r4, r5, r6);
    }

    public static final boolean b1(CharSequence r6, CharSequence r7, boolean r8) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "prefix");
        if (r8 == true) goto L11;
        if ((r6 instanceof String) == false) goto L11;
        if ((r7 instanceof String) == false) goto L11;
        return StringsKt__StringsJVMKt.a0((String) r6, (String) r7, false, 2, null);
    L11:
        return N0(r6, 0, r7, 0, r7.length(), r8);
    }

    public static /* synthetic */ Pair c0(char[] r3, boolean r4, CharSequence r5, int r6) {
        return L0(r3, r4, r5, r6);
    }

    public static /* synthetic */ boolean c1(CharSequence r3, char r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return a1(r3, r4, r5);
    }

    public static final boolean d0(CharSequence r7, char r8, boolean r9) {
        Intrinsics.h(r7, "<this>");
        if (s0(r7, r8, 0, r9, 2, null) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ boolean d1(CharSequence r3, CharSequence r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return b1(r3, r4, r5);
    }

    public static boolean e0(CharSequence r11, CharSequence r12, boolean r13) {
        Intrinsics.h(r11, "<this>");
        Intrinsics.h(r12, "other");
        if ((r12 instanceof String) == false) goto L9;
        if (t0(r11, (String) r12, 0, r13, 2, null) < 0) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r0(r11, r12, 0, r11.length(), r13, false, 16, null) < 0) goto L11;
        return true;
    L11:
        return false;
    }

    public static final String e1(CharSequence r3, IntRange r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "range");
        return r3.subSequence(r4.p().intValue(), r4.o().intValue() + 1).toString();
    }

    public static /* synthetic */ boolean f0(CharSequence r3, char r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return d0(r3, r4, r5);
    }

    public static String f1(String r3, IntRange r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "range");
        String r5 = r3.substring(r4.p().intValue(), r4.o().intValue() + 1);
        Intrinsics.g(r5, "substring(...)");
        return r5;
    }

    public static /* synthetic */ boolean g0(CharSequence r3, CharSequence r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return e0(r3, r4, r5);
    }

    public static String g1(String r7, char r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = s0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(r10 + 1, r7.length());
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    public static final boolean h0(CharSequence r3, char r4, boolean r5) {
        Intrinsics.h(r3, "<this>");
        if (r3.length() > 0) goto L5;
        return false;
    L5:
        if (CharsKt__CharKt.g(r3.charAt(n0(r3)), r4, r5) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static String h1(String r7, String r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, TtmlNode.RUBY_DELIMITER);
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = t0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(r10 + r8.length(), r7.length());
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    public static final boolean i0(CharSequence r8, CharSequence r9, boolean r10) {
        Intrinsics.h(r8, "<this>");
        Intrinsics.h(r9, "suffix");
        if (r10 == true) goto L11;
        if ((r8 instanceof String) == false) goto L11;
        if ((r9 instanceof String) == false) goto L11;
        return StringsKt__StringsJVMKt.K((String) r8, (String) r9, false, 2, null);
    L11:
        return N0(r8, r8.length() - r9.length(), r9, 0, r9.length(), r10);
    }

    public static /* synthetic */ String i1(String r3, char r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return g1(r3, r4, r5);
    }

    public static /* synthetic */ boolean j0(CharSequence r3, char r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return h0(r3, r4, r5);
    }

    public static /* synthetic */ String j1(String r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return h1(r3, r4, r5);
    }

    public static /* synthetic */ boolean k0(CharSequence r3, CharSequence r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return i0(r3, r4, r5);
    }

    public static String k1(String r7, char r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = A0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(r10 + 1, r7.length());
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    private static final Pair l0(CharSequence r9, Collection r10, int r11, boolean r12, boolean r13) {
        if (r12 == false) goto L5;
    L14:
        CharSequence r3 = r9;
        if (r13 == true) goto L17;
        IntProgression r14 = new IntRange(RangesKt.e(r11, 0), r3.length());
    L19:
        if ((r3 instanceof String) == false) goto L40;
        int r15 = r14.e();
        int r16 = r14.f();
        int r17 = r14.g();
        if (r17 <= 0) goto L23;
        if (r15 > r16) goto L23;
    L25:
        int r5 = r15;
    L26:
        Iterator r18 = r10.iterator();
    L28:
        if (r18.hasNext() == false) goto L33;
        Object r8 = r18.next();
        String r4 = (String) r8;
        boolean r7 = r12;
        if (StringsKt__StringsJVMKt.O(r4, 0, (String) r3, r5, r4.length(), r7) == true) goto L34;
        r12 = r7;
    L34:
        String r19 = (String) r8;
        if (r19 != null) goto L37;
        if (r5 == r16) goto L60;
        r5 = r5 + r17;
        r12 = r7;
    L60:
        return null;
    L37:
        return TuplesKt.a(Integer.valueOf(r5), r19);
    L33:
        r7 = r12;
        r8 = null;
    L23:
        if (r17 >= 0) goto L60;
        if (r16 > r15) goto L60;
    L40:
        boolean r20 = r12;
        int r21 = r14.e();
        int r110 = r14.f();
        int r111 = r14.g();
        if (r111 <= 0) goto L43;
        if (r21 > r110) goto L43;
    L45:
        int r6 = r21;
    L46:
        Iterator r22 = r10.iterator();
    L48:
        if (r22.hasNext() == false) goto L53;
        Object r112 = r22.next();
        String r23 = (String) r112;
        boolean r24 = r20;
        CharSequence r25 = r3;
        r20 = r24;
        if (N0(r23, 0, r25, r6, r23.length(), r24) == true) goto L54;
        r3 = r25;
    L54:
        String r113 = (String) r112;
        if (r113 != null) goto L57;
        if (r6 == r110) goto L60;
        r6 = r6 + r111;
        r3 = r25;
        goto L46
    L57:
        return TuplesKt.a(Integer.valueOf(r6), r113);
    L53:
        r25 = r3;
        r112 = null;
    L43:
        if (r111 >= 0) goto L60;
        if (r110 > r21) goto L60;
    L17:
        r14 = RangesKt.q(RangesKt.h(r11, n0(r3)), 0);
        goto L19
    L5:
        if (r10.size() != 1) goto L14;
        String r26 = (String) CollectionsKt.Q0(r10);
        if (r13 == true) goto L9;
        int r27 = t0(r9, r26, r11, false, 4, null);
    L10:
        if (r27 >= 0) goto L13;
        return null;
    L13:
        return TuplesKt.a(Integer.valueOf(r27), r26);
    L9:
        r27 = B0(r9, r26, r11, false, 4, null);
        goto L10
    }

    public static String l1(String r7, String r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, TtmlNode.RUBY_DELIMITER);
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = B0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(r10 + r8.length(), r7.length());
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    public static IntRange m0(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        return new IntRange(0, r3.length() - 1);
    }

    public static /* synthetic */ String m1(String r3, char r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return k1(r3, r4, r5);
    }

    public static int n0(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        return r3.length() - 1;
    }

    public static /* synthetic */ String n1(String r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return l1(r3, r4, r5);
    }

    public static final int o0(CharSequence r3, char r4, int r5, boolean r6) {
        Intrinsics.h(r3, "<this>");
        if (r6 == true) goto L10;
        if ((r3 instanceof String) == false) goto L10;
        return ((String) r3).indexOf(r4, r5);
    L10:
        return u0(r3, new char[]{r4}, r5, r6);
    }

    public static String o1(String r7, char r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = s0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(0, r10);
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    public static int p0(CharSequence r8, String r9, int r10, boolean r11) {
        Intrinsics.h(r8, "<this>");
        Intrinsics.h(r9, TypedValues.Custom.S_STRING);
        if (r11 == true) goto L10;
        if ((r8 instanceof String) == false) goto L10;
        return ((String) r8).indexOf(r9, r10);
    L10:
        return r0(r8, r9, r10, r8.length(), r11, false, 16, null);
    }

    public static String p1(String r7, String r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, TtmlNode.RUBY_DELIMITER);
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = t0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(0, r10);
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    private static final int q0(CharSequence r10, CharSequence r11, int r12, int r13, boolean r14, boolean r15) {
        if (r15 == true) goto L5;
        IntProgression r16 = new IntRange(RangesKt.e(r12, 0), RangesKt.h(r13, r10.length()));
    L7:
        if ((r10 instanceof String) == true) goto L9;
    L21:
        boolean r5 = r14;
        int r17 = r16.e();
        int r18 = r16.f();
        int r19 = r16.g();
        if (r19 <= 0) goto L24;
        if (r17 > r18) goto L24;
    L26:
        int r7 = r17;
    L27:
        boolean r9 = r5;
        CharSequence r6 = r10;
        CharSequence r4 = r11;
        r5 = r9;
        if (N0(r4, 0, r6, r7, r11.length(), r9) == true) goto L29;
        if (r7 == r18) goto L42;
        r7 = r7 + r19;
        r11 = r4;
        r10 = r6;
        goto L27
    L42:
        return -1;
    L29:
        return r7;
    L24:
        if (r19 >= 0) goto L39;
        if (r18 <= r17) goto L26;
        return -1;
    L39:
        return -1;
    L9:
        if ((r11 instanceof String) == false) goto L21;
        int r110 = r16.e();
        int r111 = r16.f();
        int r112 = r16.g();
        if (r112 <= 0) goto L13;
        if (r110 > r111) goto L13;
    L15:
        int r3 = r110;
    L16:
        String r8 = (String) r11;
        boolean r20 = r14;
        if (StringsKt__StringsJVMKt.O(r8, 0, (String) r10, r3, r8.length(), r20) == true) goto L18;
        if (r3 == r111) goto L41;
        r3 = r3 + r112;
        r14 = r20;
        goto L16
    L41:
        return -1;
    L18:
        return r3;
    L13:
        if (r112 >= 0) goto L32;
        if (r111 <= r110) goto L15;
        return -1;
    L32:
        return -1;
    L5:
        r16 = RangesKt.q(RangesKt.h(r12, n0(r10)), RangesKt.e(r13, 0));
        goto L7
    }

    public static /* synthetic */ String q1(String r3, char r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return o1(r3, r4, r5);
    }

    static /* synthetic */ int r0(CharSequence r6, CharSequence r7, int r8, int r9, boolean r10, boolean r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L6;
        r11 = false;
    L6:
        return q0(r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ String r1(String r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return p1(r3, r4, r5);
    }

    public static /* synthetic */ int s0(CharSequence r3, char r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = false;
    L9:
        return o0(r3, r4, r5, r6);
    }

    public static String s1(String r7, char r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = A0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(0, r10);
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    public static /* synthetic */ int t0(CharSequence r3, String r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = false;
    L9:
        return p0(r3, r4, r5, r6);
    }

    public static String t1(String r7, String r8, String r9) {
        Intrinsics.h(r7, "<this>");
        Intrinsics.h(r8, TtmlNode.RUBY_DELIMITER);
        Intrinsics.h(r9, "missingDelimiterValue");
        int r10 = B0(r7, r8, 0, false, 6, null);
        if (r10 != (-1)) goto L5;
        return r9;
    L5:
        String r11 = r7.substring(0, r10);
        Intrinsics.g(r11, "substring(...)");
        return r11;
    }

    public static final int u0(CharSequence r6, char[] r7, int r8, boolean r9) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, "chars");
        if (r9 == false) goto L5;
    L10:
        int r10 = RangesKt.e(r8, 0);
        int r3 = n0(r6);
        if (r10 > r3) goto L20;
    L12:
        char r4 = r6.charAt(r10);
        int r5 = r7.length;
        int r11 = 0;
    L13:
        if (r11 >= r5) goto L18;
        if (CharsKt__CharKt.g(r7[r11], r4, r9) == true) goto L16;
        r11 = r11 + 1;
        goto L13
    L16:
        return r10;
    L18:
        if (r10 == r3) goto L25;
        r10 = r10 + 1;
        goto L12
    L25:
        return -1;
    L20:
        return -1;
    L5:
        if (r7.length != 1) goto L10;
        if ((r6 instanceof String) == false) goto L10;
        return ((String) r6).indexOf(ArraysKt.S0(r7), r8);
    }

    public static /* synthetic */ String u1(String r3, char r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return s1(r3, r4, r5);
    }

    public static /* synthetic */ int v0(CharSequence r3, char[] r4, int r5, boolean r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = false;
    L9:
        return u0(r3, r4, r5, r6);
    }

    public static /* synthetic */ String v1(String r3, String r4, String r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = r3;
    L6:
        return t1(r3, r4, r5);
    }

    public static boolean w0(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = 0;
    L4:
        if (r4 >= r3.length()) goto L9;
        if (CharsKt__CharJVMKt.c(r3.charAt(r4)) == false) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    public static Boolean w1(String r3) {
        Intrinsics.h(r3, "<this>");
        if (Intrinsics.c(r3, "true") == false) goto L7;
        return Boolean.TRUE;
    L7:
        if (Intrinsics.c(r3, "false") == true) goto L9;
        return null;
    L9:
        return Boolean.FALSE;
    }

    public static final CharIterator x0(final CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        return new StringsKt__StringsKt$iterator$1(r3);
    }

    public static CharSequence x1(CharSequence r5) {
        Intrinsics.h(r5, "<this>");
        int r3 = r5.length() - 1;
        int r4 = 0;
        boolean r6 = false;
    L3:
        if (r4 > r3) goto L16;
        if (r6 == true) goto L6;
        int r7 = r4;
    L7:
        boolean r8 = CharsKt__CharJVMKt.c(r5.charAt(r7));
        if (r6 == false) goto L9;
        if (r8 == false) goto L16;
        r3 = r3 - 1;
        goto L3
    L9:
        if (r8 == false) goto L10;
        r4 = r4 + 1;
        goto L3
    L10:
        r6 = true;
        goto L3
    L6:
        r7 = r3;
    L16:
        return r5.subSequence(r4, r3 + 1);
    }

    public static final int y0(CharSequence r3, char r4, int r5, boolean r6) {
        Intrinsics.h(r3, "<this>");
        if (r6 == true) goto L10;
        if ((r3 instanceof String) == false) goto L10;
        return ((String) r3).lastIndexOf(r4, r5);
    L10:
        return C0(r3, new char[]{r4}, r5, r6);
    }

    public static String y1(String r5, char... r6) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "chars");
        int r3 = r5.length() - 1;
        int r4 = 0;
        boolean r7 = false;
    L3:
        if (r4 > r3) goto L16;
        if (r7 == true) goto L6;
        int r8 = r4;
    L7:
        boolean r9 = ArraysKt.U(r6, r5.charAt(r8));
        if (r7 == false) goto L9;
        if (r9 == false) goto L16;
        r3 = r3 - 1;
        goto L3
    L9:
        if (r9 == false) goto L10;
        r4 = r4 + 1;
        goto L3
    L10:
        r7 = true;
        goto L3
    L6:
        r8 = r3;
    L16:
        return r5.subSequence(r4, r3 + 1).toString();
    }

    public static final int z0(CharSequence r6, String r7, int r8, boolean r9) {
        Intrinsics.h(r6, "<this>");
        Intrinsics.h(r7, TypedValues.Custom.S_STRING);
        if (r9 == true) goto L10;
        if ((r6 instanceof String) == false) goto L10;
        return ((String) r6).lastIndexOf(r7, r8);
    L10:
        return q0(r6, r7, r8, 0, r9, true);
    }

    public static CharSequence z1(CharSequence r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.length() - 1;
        if (r4 < 0) goto L11;
    L4:
        int r5 = r4 - 1;
        if (CharsKt__CharJVMKt.c(r3.charAt(r4)) == false) goto L7;
        if (r5 < 0) goto L15;
        r4 = r5;
        goto L4
    L15:
        return "";
    L7:
        return r3.subSequence(0, r4 + 1);
    L11:
        return "";
    }
}

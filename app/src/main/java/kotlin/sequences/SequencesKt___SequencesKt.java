package kotlin.sequences;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a*\u0010\n\u001a\u00020\t\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\b\u001a+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0014\u0010\u0013\u001a)\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0015*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u000f\u001a7\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0019\u0010\u0013\u001a?\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010\u001c\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u001aj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010\u0001\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u0010\u0016*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u001f*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010 \u001a\u00028\u0001¢\u0006\u0004\b\u0001\u0010!\u001a-\u0010$\u001a\u0012\u0012\u0004\u0012\u00028\u00000\"j\b\u0012\u0004\u0012\u00028\u0000`#\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b$\u0010%\u001a#\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b'\u0010(\u001a#\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b*\u0010(\u001aC\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\u0010¢\u0006\u0004\b,\u0010\u0013\u001a=\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0004\b-\u0010\u0013\u001aC\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0018*\u00020\u0015*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0010¢\u0006\u0004\b.\u0010\u0013\u001a=\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010¢\u0006\u0004\b0\u0010\u0013\u001a\u001d\u00101\u001a\u00020\t\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b1\u00102\u001a\\\u00109\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u00103\u001a\u00028\u00012'\u00108\u001a#\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(7\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000104H\u0007¢\u0006\u0004\b9\u0010:\u001a.\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b;\u0010<\u001a4\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000=H\u0086\u0002¢\u0006\u0004\b?\u0010@\u001a}\u0010J\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\f\b\u0001\u0010\u0012*\u00060Aj\u0002`B*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010C\u001a\u00028\u00012\b\b\u0002\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020D2\b\b\u0002\u0010G\u001a\u00020D2\b\b\u0002\u0010H\u001a\u00020\t2\b\b\u0002\u0010I\u001a\u00020D2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020D\u0018\u00010\u0010¢\u0006\u0004\bJ\u0010K\u001ag\u0010M\u001a\u00020L\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020D2\b\b\u0002\u0010G\u001a\u00020D2\b\b\u0002\u0010H\u001a\u00020\t2\b\b\u0002\u0010I\u001a\u00020D2\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020D\u0018\u00010\u0010¢\u0006\u0004\bM\u0010N\u001a#\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000=\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bO\u0010P¨\u0006Q"}, d2 = {"Lkotlin/internal/OnlyInputTypes;", "T", "Lkotlin/sequences/Sequence;", "element", "", "w", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)Z", ExifInterface.LONGITUDE_EAST, "(Lkotlin/sequences/Sequence;)Ljava/lang/Object;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)I", "K", "n", "z", "(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;", "Lkotlin/Function1;", "predicate", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "B", "", "C", "(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;", "R", ExifInterface.LATITUDE_SOUTH, "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "Q", "(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;", "", "destination", "(Lkotlin/sequences/Sequence;Ljava/util/Collection;)Ljava/util/Collection;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "U", "(Lkotlin/sequences/Sequence;)Ljava/util/HashSet;", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lkotlin/sequences/Sequence;)Ljava/util/List;", "", ExifInterface.LONGITUDE_WEST, "transform", "F", "L", "M", "selector", "y", "x", "(Lkotlin/sequences/Sequence;)I", "initial", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "acc", "operation", "P", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;", "O", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "", "elements", "N", "(Lkotlin/sequences/Sequence;Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "H", "(Lkotlin/sequences/Sequence;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "I", "(Lkotlin/sequences/Sequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "v", "(Lkotlin/sequences/Sequence;)Ljava/lang/Iterable;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/sequences/SequencesKt")
@SourceDebugExtension
class SequencesKt___SequencesKt extends SequencesKt___SequencesJvmKt {
    public static Sequence A(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return new FilteringSequence(r3, true, r4);
    }

    public static Sequence B(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return new FilteringSequence(r3, false, r4);
    }

    public static Sequence C(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        Sequence r4 = B(r3, new e());
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return r4;
    }

    private static final boolean D(Object r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }

    public static Object E(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == true) goto L7;
        return null;
    L7:
        return r4.next();
    }

    public static Sequence F(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "transform");
        return new FlatteningSequence(r3, r4, SequencesKt___SequencesKt$flatMap$2.f90734b);
    }

    public static final int G(Sequence r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        Iterator r5 = r3.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L12;
        Object r7 = r5.next();
        if (r6 >= 0) goto L9;
        CollectionsKt.x();
    L9:
        if (Intrinsics.c(r4, r7) == true) goto L10;
        r6 = r6 + 1;
        goto L4
    L10:
        return r6;
    L12:
        return -1;
    }

    public static final Appendable H(Sequence r3, Appendable r4, CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, Function1 r10) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "buffer");
        Intrinsics.h(r5, "separator");
        Intrinsics.h(r6, "prefix");
        Intrinsics.h(r7, "postfix");
        Intrinsics.h(r9, "truncated");
        r4.append(r6);
        Iterator r11 = r3.iterator();
        int r12 = 0;
    L4:
        if (r11.hasNext() == false) goto L11;
        Object r13 = r11.next();
        r12 = r12 + 1;
        if (r12 <= 1) goto L8;
        r4.append(r5);
    L8:
        if (r8 < 0) goto L10;
        if (r12 > r8) goto L11;
    L10:
        StringsKt.a(r4, r13, r10);
    L11:
        if (r8 < 0) goto L14;
        if (r12 <= r8) goto L14;
        r4.append(r9);
    L14:
        r4.append(r7);
        return r4;
    }

    public static final String I(Sequence r9, CharSequence r10, CharSequence r11, CharSequence r12, int r13, CharSequence r14, Function1 r15) {
        Intrinsics.h(r9, "<this>");
        Intrinsics.h(r10, "separator");
        Intrinsics.h(r11, "prefix");
        Intrinsics.h(r12, "postfix");
        Intrinsics.h(r14, "truncated");
        return ((StringBuilder) H(r9, new StringBuilder(), r10, r11, r12, r13, r14, r15)).toString();
    }

    public static /* synthetic */ String J(Sequence r3, CharSequence r4, CharSequence r5, CharSequence r6, int r7, CharSequence r8, Function1 r9, int r10, Object r11) {
        if ((r10 & 1) == 0) goto L6;
        r4 = ", ";
    L6:
        if ((r10 & 2) == 0) goto L9;
        r5 = "";
    L9:
        if ((r10 & 4) == 0) goto L12;
        r6 = "";
    L12:
        if ((r10 & 8) == 0) goto L15;
        r7 = -1;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r8 = "...";
    L18:
        if ((r10 & 32) == 0) goto L20;
        r9 = null;
    L20:
        CharSequence r12 = r8;
        Function1 r13 = r9;
        CharSequence r14 = r6;
        int r15 = r7;
        return I(r3, r4, r5, r14, r15, r12, r13);
    }

    public static Object K(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L10;
        Object r5 = r4.next();
    L6:
        if (r4.hasNext() == false) goto L8;
        r5 = r4.next();
        goto L6
    L8:
        return r5;
    L10:
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static Sequence L(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "transform");
        return new TransformingSequence(r3, r4);
    }

    public static Sequence M(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "transform");
        return C(new TransformingSequence(r3, r4));
    }

    public static Sequence N(Sequence r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        return SequencesKt__SequencesKt.j(SequencesKt__SequencesKt.t(new Sequence[]{r3, CollectionsKt.c0(r4)}));
    }

    public static Sequence O(Sequence r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        return SequencesKt__SequencesKt.j(SequencesKt__SequencesKt.t(new Sequence[]{r3, SequencesKt__SequencesKt.s(r4)}));
    }

    public static Sequence P(Sequence r3, Object r4, Function2 r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r5, "operation");
        return SequencesKt__SequenceBuilderKt.b(new SequencesKt___SequencesKt$runningFold$1(r4, r3, r5, null));
    }

    public static Sequence Q(final Sequence r3, final Comparator r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "comparator");
        return new SequencesKt___SequencesKt$sortedWith$1(r3, r4);
    }

    public static Sequence R(Sequence r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L14;
        if (r4 != 0) goto L8;
        return SequencesKt__SequencesKt.i();
    L8:
        if ((r3 instanceof DropTakeSequence) == false) goto L12;
        return ((DropTakeSequence) r3).b(r4);
    L12:
        return new TakeSequence(r3, r4);
    L14:
        throw new IllegalArgumentException(("Requested element count " + r4 + " is less than zero.").toString());
    }

    public static Sequence S(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return new TakeWhileSequence(r3, r4);
    }

    public static final Collection T(Sequence r3, Collection r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(r5.next());
        goto L4
    L6:
        return r4;
    }

    public static HashSet U(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        return (HashSet) T(r3, new HashSet());
    }

    public static List V(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L5;
        Object r5 = r4.next();
        if (r4.hasNext() == false) goto L9;
        ArrayList r6 = new ArrayList();
        r6.add(r5);
    L12:
        if (r4.hasNext() == false) goto L14;
        r6.add(r4.next());
        goto L12
    L14:
        return r6;
    L9:
        return CollectionsKt.e(r5);
    L5:
        return CollectionsKt.n();
    }

    public static List W(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        return (List) T(r3, new ArrayList());
    }

    public static /* synthetic */ boolean u(Object r3) {
        return D(r3);
    }

    public static Iterable v(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        return new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(r3);
    }

    public static boolean w(Sequence r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        if (G(r3, r4) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static int x(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        Iterator r4 = r3.iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L8;
        r4.next();
        r5 = r5 + 1;
        if (r5 >= 0) goto L4;
        CollectionsKt.w();
        goto L4
    L8:
        return r5;
    }

    public static Sequence y(Sequence r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "selector");
        return new DistinctSequence(r3, r4);
    }

    public static Sequence z(Sequence r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 < 0) goto L13;
        if (r4 != 0) goto L7;
        return r3;
    L7:
        if ((r3 instanceof DropTakeSequence) == false) goto L11;
        return ((DropTakeSequence) r3).a(r4);
    L11:
        return new DropSequence(r3, r4);
    L13:
        throw new IllegalArgumentException(("Requested element count " + r4 + " is less than zero.").toString());
    }
}

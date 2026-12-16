package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u000b\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\r\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\r\u0010\u0006\u001a1\u0010\u0011\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0013\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0013\u0010\u0012\u001a;\u0010\u0015\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u0019\u001a!\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u0019\u001a1\u0010\u001d\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u001d\u0010\u001e\u001a1\u0010\u001f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u001f\u0010\u001e\u001a;\u0010 \u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"T", "", "", "elements", "", "D", "(Ljava/util/Collection;Ljava/lang/Iterable;)Z", "", ExifInterface.LONGITUDE_EAST, "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "", "F", "(Ljava/lang/Iterable;)Ljava/util/Collection;", "P", "", "Lkotlin/Function1;", "predicate", "I", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Z", "O", "predicateResultToRemove", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;Z)Z", "", "K", "(Ljava/util/List;)Ljava/lang/Object;", "L", "M", "N", "J", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z", "Q", "H", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Z)Z", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
class CollectionsKt__MutableCollectionsKt extends CollectionsKt__MutableCollectionsJVMKt {
    public static boolean D(Collection r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        if ((r4 instanceof Collection) == true) goto L5;
        Iterator r5 = r4.iterator();
        boolean r6 = false;
    L8:
        if (r5.hasNext() == false) goto L12;
        if (r3.add(r5.next()) == false) goto L8;
        r6 = true;
        goto L8
    L12:
        return r6;
    L5:
        return r3.addAll((Collection) r4);
    }

    public static boolean E(Collection r3, Object[] r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        return r3.addAll(ArraysKt___ArraysJvmKt.h(r4));
    }

    public static Collection F(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L7;
        return (Collection) r3;
    L7:
        return CollectionsKt___CollectionsKt.j1(r3);
    }

    private static final boolean G(Iterable r3, Function1 r4, boolean r5) {
        Iterator r6 = r3.iterator();
        boolean r7 = false;
    L4:
        if (r6.hasNext() == false) goto L8;
        if (((Boolean) r4.invoke(r6.next())).booleanValue() != r5) goto L4;
        r6.remove();
        r7 = true;
        goto L4
    L8:
        return r7;
    }

    private static final boolean H(List r6, Function1 r7, boolean r8) {
        if ((r6 instanceof RandomAccess) == true) goto L6;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
        return G(TypeIntrinsics.b(r6), r7, r8);
    L6:
        int r3 = CollectionsKt__CollectionsKt.p(r6);
        if (r3 < 0) goto L17;
        int r4 = 0;
        int r5 = 0;
    L9:
        Object r9 = r6.get(r4);
        if (((Boolean) r7.invoke(r9)).booleanValue() == r8) goto L15;
        if (r5 == r4) goto L14;
        r6.set(r5, r9);
    L14:
        r5 = r5 + 1;
    L15:
        if (r4 == r3) goto L19;
        r4 = r4 + 1;
    L19:
        if (r5 >= r6.size()) goto L27;
        int r10 = CollectionsKt__CollectionsKt.p(r6);
        if (r5 > r10) goto L25;
    L22:
        r6.remove(r10);
        if (r10 == r5) goto L30;
        r10 = r10 - 1;
        goto L22
    L30:
        return true;
    L25:
        return true;
    L27:
        return false;
    L17:
        r5 = 0;
        goto L19
    }

    public static boolean I(Iterable r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return G(r3, r4, true);
    }

    public static boolean J(List r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return H(r3, r4, true);
    }

    public static Object K(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == true) goto L7;
        return r3.remove(0);
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    public static Object L(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == false) goto L7;
        return null;
    L7:
        return r3.remove(0);
    }

    public static Object M(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == true) goto L7;
        return r3.remove(CollectionsKt__CollectionsKt.p(r3));
    L7:
        throw new NoSuchElementException("List is empty.");
    }

    public static Object N(List r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.isEmpty() == false) goto L7;
        return null;
    L7:
        return r3.remove(CollectionsKt__CollectionsKt.p(r3));
    }

    public static boolean O(Iterable r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return G(r3, r4, false);
    }

    public static final boolean P(Collection r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        return r3.retainAll(F(r4));
    }

    public static boolean Q(List r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "predicate");
        return H(r3, r4, false);
    }
}

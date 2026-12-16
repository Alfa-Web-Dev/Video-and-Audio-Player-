package kotlin.collections;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a7\u0010\f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\nj\b\u0012\u0004\u0012\u00028\u0000`\u000b\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\"\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"T", "", "e", "()Ljava/util/Set;", "", "elements", "j", "([Ljava/lang/Object;)Ljava/util/Set;", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "f", "([Ljava/lang/Object;)Ljava/util/HashSet;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "g", "([Ljava/lang/Object;)Ljava/util/LinkedHashSet;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Set;)Ljava/util/Set;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/SetsKt")
class SetsKt__SetsKt extends SetsKt__SetsJVMKt {
    public static Set e() {
        return EmptySet.f86251a;
    }

    public static HashSet f(Object... r3) {
        Intrinsics.h(r3, "elements");
        return (HashSet) ArraysKt___ArraysKt.i1(r3, new HashSet(MapsKt__MapsJVMKt.e(r3.length)));
    }

    public static LinkedHashSet g(Object... r3) {
        Intrinsics.h(r3, "elements");
        return (LinkedHashSet) ArraysKt___ArraysKt.i1(r3, new LinkedHashSet(MapsKt__MapsJVMKt.e(r3.length)));
    }

    public static Set h(Object... r3) {
        Intrinsics.h(r3, "elements");
        return (Set) ArraysKt___ArraysKt.i1(r3, new LinkedHashSet(MapsKt__MapsJVMKt.e(r3.length)));
    }

    public static final Set i(Set r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.size();
        if (r4 == 0) goto L10;
        if (r4 == 1) goto L8;
        return r3;
    L8:
        return SetsKt__SetsJVMKt.d(r3.iterator().next());
    L10:
        return e();
    }

    public static Set j(Object... r3) {
        Intrinsics.h(r3, "elements");
        return ArraysKt___ArraysKt.D1(r3);
    }
}

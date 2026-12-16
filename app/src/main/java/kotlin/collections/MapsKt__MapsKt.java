package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001aQ\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001aQ\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000b\u0010\t\u001aa\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\fj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001aa\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0011\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0014\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aI\u0010\u0018\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u001a\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u0018\u0010\u0019\u001aG\u0010\u001b\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001aG\u0010\u001e\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n2\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001d¢\u0006\u0004\b\u001e\u0010\u001f\u001a;\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001a¢\u0006\u0004\b \u0010!\u001aQ\u0010$\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\"*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001a2\u0006\u0010#\u001a\u00028\u0002¢\u0006\u0004\b$\u0010%\u001aS\u0010&\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\"*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0006\u0010#\u001a\u00028\u0002¢\u0006\u0004\b&\u0010'\u001a;\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001d¢\u0006\u0004\b(\u0010)\u001aQ\u0010*\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0018\b\u0002\u0010\"*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\n*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u001d2\u0006\u0010#\u001a\u00028\u0002¢\u0006\u0004\b*\u0010+\u001a9\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b,\u0010-\u001a9\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b.\u0010-\u001aN\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H\u0086\u0002¢\u0006\u0004\b0\u00101\u001aP\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0014\u00102\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0002¢\u0006\u0004\b3\u00104\u001aB\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0014\u001a\u00028\u0000H\u0087\u0002¢\u0006\u0004\b5\u00106\u001a7\u00107\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0000¢\u0006\u0004\b7\u0010-¨\u00068"}, d2 = {"K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "j", "()Ljava/util/Map;", "", "Lkotlin/Pair;", "pairs", "n", "([Lkotlin/Pair;)Ljava/util/Map;", "", "p", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.STREAM_TYPE_LIVE, "([Lkotlin/Pair;)Ljava/util/HashMap;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", CmcdData.OBJECT_TYPE_MANIFEST, "([Lkotlin/Pair;)Ljava/util/LinkedHashMap;", "key", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "", "v", "(Ljava/util/Map;[Lkotlin/Pair;)V", "", "t", "(Ljava/util/Map;Ljava/lang/Iterable;)V", "Lkotlin/sequences/Sequence;", "u", "(Ljava/util/Map;Lkotlin/sequences/Sequence;)V", "w", "(Ljava/lang/Iterable;)Ljava/util/Map;", "M", "destination", "x", "(Ljava/lang/Iterable;Ljava/util/Map;)Ljava/util/Map;", "B", "([Lkotlin/Pair;Ljava/util/Map;)Ljava/util/Map;", "z", "(Lkotlin/sequences/Sequence;)Ljava/util/Map;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlin/sequences/Sequence;Ljava/util/Map;)Ljava/util/Map;", "y", "(Ljava/util/Map;)Ljava/util/Map;", "C", "pair", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;", "map", "r", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "o", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;", CampaignEx.JSON_KEY_AD_Q, "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
class MapsKt__MapsKt extends MapsKt__MapsJVMKt {
    public static final Map A(Sequence r3, Map r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        u(r4, r3);
        return r4;
    }

    public static final Map B(Pair[] r3, Map r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        v(r4, r3);
        return r4;
    }

    public static Map C(Map r3) {
        Intrinsics.h(r3, "<this>");
        return new LinkedHashMap(r3);
    }

    public static Map j() {
        EmptyMap r3 = EmptyMap.f86250a;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return r3;
    }

    public static Object k(Map r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        return MapsKt__MapWithDefaultKt.a(r3, r4);
    }

    public static HashMap l(Pair... r3) {
        Intrinsics.h(r3, "pairs");
        HashMap r4 = new HashMap(MapsKt__MapsJVMKt.e(r3.length));
        v(r4, r3);
        return r4;
    }

    public static LinkedHashMap m(Pair... r3) {
        Intrinsics.h(r3, "pairs");
        return (LinkedHashMap) B(r3, new LinkedHashMap(MapsKt__MapsJVMKt.e(r3.length)));
    }

    public static Map n(Pair... r3) {
        Intrinsics.h(r3, "pairs");
        if (r3.length <= 0) goto L7;
        return B(r3, new LinkedHashMap(MapsKt__MapsJVMKt.e(r3.length)));
    L7:
        return j();
    }

    public static Map o(Map r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        Map r5 = C(r3);
        r5.remove(r4);
        return q(r5);
    }

    public static Map p(Pair... r3) {
        Intrinsics.h(r3, "pairs");
        LinkedHashMap r4 = new LinkedHashMap(MapsKt__MapsJVMKt.e(r3.length));
        v(r4, r3);
        return r4;
    }

    public static final Map q(Map r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.size();
        if (r4 == 0) goto L10;
        if (r4 == 1) goto L8;
        return r3;
    L8:
        return MapsKt__MapsJVMKt.h(r3);
    L10:
        return j();
    }

    public static Map r(Map r3, Map r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "map");
        LinkedHashMap r5 = new LinkedHashMap(r3);
        r5.putAll(r4);
        return r5;
    }

    public static Map s(Map r3, Pair r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "pair");
        if (r3.isEmpty() == true) goto L5;
        LinkedHashMap r5 = new LinkedHashMap(r3);
        r5.put(r4.j(), r4.k());
        return r5;
    L5:
        return MapsKt__MapsJVMKt.f(r4);
    }

    public static final void t(Map r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "pairs");
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Pair r6 = (Pair) r5.next();
        r3.put(r6.d(), r6.g());
        goto L4
    }

    public static final void u(Map r3, Sequence r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "pairs");
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Pair r6 = (Pair) r5.next();
        r3.put(r6.d(), r6.g());
        goto L4
    }

    public static final void v(Map r4, Pair[] r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "pairs");
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        Pair r7 = r5[r6];
        r4.put(r7.d(), r7.g());
        r6 = r6 + 1;
        goto L3
    }

    public static Map w(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == false) goto L20;
        Collection r4 = (Collection) r3;
        int r5 = r4.size();
        if (r5 == 0) goto L18;
        if (r5 == 1) goto L11;
        return x(r3, new LinkedHashMap(MapsKt__MapsJVMKt.e(r4.size())));
    L11:
        if ((r3 instanceof List) == false) goto L14;
        Object r6 = ((List) r3).get(0);
    L16:
        return MapsKt__MapsJVMKt.f((Pair) r6);
    L14:
        r6 = r4.iterator().next();
        goto L16
    L18:
        return j();
    L20:
        return q(x(r3, new LinkedHashMap()));
    }

    public static final Map x(Iterable r3, Map r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "destination");
        t(r4, r3);
        return r4;
    }

    public static Map y(Map r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.size();
        if (r4 == 0) goto L11;
        if (r4 == 1) goto L9;
        return C(r3);
    L9:
        return MapsKt__MapsJVMKt.h(r3);
    L11:
        return j();
    }

    public static Map z(Sequence r3) {
        Intrinsics.h(r3, "<this>");
        return q(A(r3, new LinkedHashMap()));
    }
}

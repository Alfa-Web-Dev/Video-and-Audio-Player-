package kotlin.collections;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0006\u001a.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a.\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0004\u001a4\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"T", "", "element", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "", "elements", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;", "n", CmcdData.OBJECT_TYPE_MANIFEST, "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/SetsKt")
@SourceDebugExtension
class SetsKt___SetsKt extends SetsKt__SetsKt {
    public static Set k(Set r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        Collection<?> r5 = CollectionsKt__MutableCollectionsKt.F(r4);
        if (r5.isEmpty() == false) goto L7;
        return CollectionsKt___CollectionsKt.o1(r3);
    L7:
        if ((r5 instanceof Set) == false) goto L15;
        LinkedHashSet r6 = new LinkedHashSet();
        Iterator r7 = r3.iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        Object r8 = r7.next();
        if (((Set) r5).contains(r8) == true) goto L10;
        r6.add(r8);
        goto L10
    L14:
        return r6;
    L15:
        LinkedHashSet r9 = new LinkedHashSet(r3);
        r9.removeAll(r5);
        return r9;
    }

    public static Set l(Set r6, Object r7) {
        Intrinsics.h(r6, "<this>");
        LinkedHashSet r3 = new LinkedHashSet(MapsKt__MapsJVMKt.e(r6.size()));
        Iterator r8 = r6.iterator();
        boolean r4 = false;
    L4:
        if (r8.hasNext() == false) goto L12;
        Object r5 = r8.next();
        boolean r9 = true;
        if (r4 == false) goto L8;
    L10:
        if (r9 == false) goto L4;
        r3.add(r5);
        goto L4
    L8:
        if (Intrinsics.c(r5, r7) == false) goto L10;
        r4 = true;
        r9 = false;
        goto L10
    L12:
        return r3;
    }

    public static Set m(Set r3, Iterable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "elements");
        Integer r5 = CollectionsKt__IterablesKt.z(r4);
        if (r5 == null) goto L5;
        int r6 = r5.intValue();
        int r7 = r3.size() + r6;
    L6:
        LinkedHashSet r8 = new LinkedHashSet(MapsKt__MapsJVMKt.e(r7));
        r8.addAll(r3);
        CollectionsKt__MutableCollectionsKt.D(r8, r4);
        return r8;
    L5:
        r7 = r3.size() * 2;
        goto L6
    }

    public static Set n(Set r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        LinkedHashSet r5 = new LinkedHashSet(MapsKt__MapsJVMKt.e(r3.size() + 1));
        r5.addAll(r3);
        r5.add(r4);
        return r5;
    }
}

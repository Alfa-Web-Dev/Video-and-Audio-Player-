package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\u001a=\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "", "Lkotlin/Pair;", ExifInterface.LONGITUDE_EAST, "(Ljava/util/Map;)Ljava/util/List;", "Lkotlin/sequences/Sequence;", "", "D", "(Ljava/util/Map;)Lkotlin/sequences/Sequence;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
class MapsKt___MapsKt extends MapsKt___MapsJvmKt {
    public static Sequence D(Map r3) {
        Intrinsics.h(r3, "<this>");
        return CollectionsKt___CollectionsKt.c0(r3.entrySet());
    }

    public static List E(Map r4) {
        Intrinsics.h(r4, "<this>");
        if (r4.size() == 0) goto L5;
        Iterator r3 = r4.entrySet().iterator();
        if (r3.hasNext() == false) goto L9;
        Map.Entry r5 = (Map.Entry) r3.next();
        if (r3.hasNext() == false) goto L13;
        ArrayList r6 = new ArrayList(r4.size());
        r6.add(new Pair(r5.getKey(), r5.getValue()));
    L15:
        Map.Entry r7 = (Map.Entry) r3.next();
        r6.add(new Pair(r7.getKey(), r7.getValue()));
        if (r3.hasNext() == true) goto L15;
        return r6;
    L13:
        return CollectionsKt__CollectionsJVMKt.e(new Pair(r5.getKey(), r5.getValue()));
    L9:
        return CollectionsKt__CollectionsKt.n();
    L5:
        return CollectionsKt__CollectionsKt.n();
    }
}

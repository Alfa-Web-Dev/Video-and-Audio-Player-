package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\u0006\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0005\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "", "", "z", "(Ljava/lang/Iterable;)Ljava/lang/Integer;", "default", "y", "(Ljava/lang/Iterable;I)I", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/Iterable;)Ljava/util/List;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
class CollectionsKt__IterablesKt extends CollectionsKt__CollectionsKt {
    public static List A(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        CollectionsKt__MutableCollectionsKt.D(r4, (Iterable) r5.next());
        goto L4
    L6:
        return r4;
    }

    public static int y(Iterable r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == true) goto L5;
        return r4;
    L5:
        return ((Collection) r3).size();
    }

    public static final Integer z(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof Collection) == true) goto L5;
        return null;
    L5:
        return Integer.valueOf(((Collection) r3).size());
    }
}

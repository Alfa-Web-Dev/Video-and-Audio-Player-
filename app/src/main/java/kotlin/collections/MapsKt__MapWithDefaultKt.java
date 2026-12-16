package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\u001a3\u0010\u0004\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "key", "a", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
class MapsKt__MapWithDefaultKt {
    public static final Object a(Map r3, Object r4) {
        Intrinsics.h(r3, "<this>");
        if ((r3 instanceof MapWithDefault) == true) goto L5;
        Object r5 = r3.get(r4);
        if (r5 == null) goto L9;
    L13:
        return r5;
    L9:
        if (r3.containsKey(r4) == true) goto L13;
        throw new NoSuchElementException("Key " + r4 + " is missing in the map.");
    L5:
        return ((MapWithDefault) r3).J(r4);
    }
}

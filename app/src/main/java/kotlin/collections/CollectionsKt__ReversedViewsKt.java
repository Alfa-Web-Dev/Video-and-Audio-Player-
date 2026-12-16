package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/util/List;I)I", "X", ExifInterface.LONGITUDE_WEST, "T", "", "U", "(Ljava/util/List;)Ljava/util/List;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
class CollectionsKt__ReversedViewsKt extends CollectionsKt__MutableCollectionsKt {
    public static final /* synthetic */ int R(List r3, int r4) {
        return V(r3, r4);
    }

    public static final /* synthetic */ int S(List r3, int r4) {
        return W(r3, r4);
    }

    public static final /* synthetic */ int T(List r3, int r4) {
        return X(r3, r4);
    }

    public static List U(List r3) {
        Intrinsics.h(r3, "<this>");
        return new ReversedList(r3);
    }

    private static final int V(List r3, int r4) {
        if (r4 < 0) goto L8;
        if (r4 > CollectionsKt__CollectionsKt.p(r3)) goto L8;
        return CollectionsKt__CollectionsKt.p(r3) - r4;
    L8:
        throw new IndexOutOfBoundsException("Element index " + r4 + " must be in range [" + new IntRange(0, CollectionsKt__CollectionsKt.p(r3)) + "].");
    }

    private static final int W(List r3, int r4) {
        return CollectionsKt__CollectionsKt.p(r3) - r4;
    }

    private static final int X(List r3, int r4) {
        if (r4 < 0) goto L8;
        if (r4 > r3.size()) goto L8;
        return r3.size() - r4;
    L8:
        throw new IndexOutOfBoundsException("Position index " + r4 + " must be in range [" + new IntRange(0, r3.size()) + "].");
    }
}

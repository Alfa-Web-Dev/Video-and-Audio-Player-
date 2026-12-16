package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0011\n\u0002\b\b\u001a9\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\u0001¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a;\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aG\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a[\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0001\u0010\u00012*\u0010\u0018\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0017\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a9\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u0010\u001a\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/Pair;", "pair", "", "f", "(Lkotlin/Pair;)Ljava/util/Map;", "", "c", "()Ljava/util/Map;", "", "capacity", "d", "(I)Ljava/util/Map;", "builder", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/Map;)Ljava/util/Map;", "Ljava/util/Comparator;", "comparator", "Ljava/util/SortedMap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/Map;Ljava/util/Comparator;)Ljava/util/SortedMap;", "", "", "pairs", "g", "([Lkotlin/Pair;)Ljava/util/SortedMap;", CmcdData.STREAMING_FORMAT_HLS, "expectedSize", "e", "(I)I", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/MapsKt")
@SourceDebugExtension
class MapsKt__MapsJVMKt extends MapsKt__MapWithDefaultKt {
    public static Map b(Map r3) {
        Intrinsics.h(r3, "builder");
        return ((MapBuilder) r3).o();
    }

    public static Map c() {
        return new MapBuilder();
    }

    public static Map d(int r3) {
        return new MapBuilder(r3);
    }

    public static int e(int r3) {
        if (r3 >= 0) goto L5;
        return r3;
    L5:
        if (r3 >= 3) goto L9;
        return r3 + 1;
    L9:
        if (r3 < 1073741824) goto L11;
        return Integer.MAX_VALUE;
    L11:
        return (int) ((r3 / 0.75f) + 1.0f);
    }

    public static Map f(Pair r3) {
        Intrinsics.h(r3, "pair");
        Map r4 = Collections.singletonMap(r3.j(), r3.k());
        Intrinsics.g(r4, "singletonMap(...)");
        return r4;
    }

    public static SortedMap g(Pair... r3) {
        Intrinsics.h(r3, "pairs");
        TreeMap r4 = new TreeMap();
        MapsKt__MapsKt.v(r4, r3);
        return r4;
    }

    public static final Map h(Map r3) {
        Intrinsics.h(r3, "<this>");
        Map.Entry r4 = (Map.Entry) r3.entrySet().iterator().next();
        Map r5 = Collections.singletonMap(r4.getKey(), r4.getValue());
        Intrinsics.g(r5, "with(...)");
        return r5;
    }

    public static SortedMap i(Map r3, Comparator r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "comparator");
        TreeMap r5 = new TreeMap(r4);
        r5.putAll(r3);
        return r5;
    }
}

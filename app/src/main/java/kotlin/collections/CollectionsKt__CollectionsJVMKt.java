package kotlin.collections;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00052\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0017\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0\u0018\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00182\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"T", "element", "", "e", "(Ljava/lang/Object;)Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "", "c", "()Ljava/util/List;", "", "capacity", "d", "(I)Ljava/util/List;", "builder", "a", "(Ljava/util/List;)Ljava/util/List;", "", "f", "(Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/util/Random;", "random", "g", "(Ljava/lang/Iterable;Ljava/util/Random;)Ljava/util/List;", "collectionSize", "", "array", CmcdData.STREAMING_FORMAT_HLS, "(I[Ljava/lang/Object;)[Ljava/lang/Object;", "", "isVarargs", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([Ljava/lang/Object;Z)[Ljava/lang/Object;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
class CollectionsKt__CollectionsJVMKt {
    public static List a(List r3) {
        Intrinsics.h(r3, "builder");
        return ((ListBuilder) r3).y();
    }

    public static final Object[] b(Object[] r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 == true) goto L5;
    L7:
        Object[] r5 = Arrays.copyOf(r3, r3.length, Object[].class);
        Intrinsics.g(r5, "copyOf(...)");
        return r5;
    L5:
        if (Intrinsics.c(r3.getClass(), Object[].class) == false) goto L7;
        return r3;
    }

    public static List c() {
        int r3 = 0;
        return new ListBuilder(r3, 1, null);
    }

    public static List d(int r3) {
        return new ListBuilder(r3);
    }

    public static List e(Object r3) {
        List r4 = Collections.singletonList(r3);
        Intrinsics.g(r4, "singletonList(...)");
        return r4;
    }

    public static List f(Iterable r3) {
        Intrinsics.h(r3, "<this>");
        List r4 = CollectionsKt___CollectionsKt.l1(r3);
        Collections.shuffle(r4);
        return r4;
    }

    public static List g(Iterable r3, Random r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "random");
        List r5 = CollectionsKt___CollectionsKt.l1(r3);
        Collections.shuffle(r5, r4);
        return r5;
    }

    public static Object[] h(int r3, Object[] r4) {
        Intrinsics.h(r4, "array");
        if (r3 >= r4.length) goto L5;
        r4[r3] = null;
    L5:
        return r4;
    }
}

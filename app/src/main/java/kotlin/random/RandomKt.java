package kotlin.random;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\u0000*\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"", "seed", "Lkotlin/random/Random;", "a", "(I)Lkotlin/random/Random;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Lkotlin/random/Random;", "Lkotlin/ranges/IntRange;", "range", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlin/random/Random;Lkotlin/ranges/IntRange;)I", "value", "g", "(I)I", "bitCount", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)I", TypedValues.TransitionType.S_FROM, "until", "", "e", "(II)V", "f", "(JJ)V", "", "d", "(DD)V", "", "", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class RandomKt {
    public static final Random a(int r3) {
        return new XorWowRandom(r3, r3 >> 31);
    }

    public static final Random b(long r3) {
        return new XorWowRandom((int) r3, (int) (r3 >> 32));
    }

    public static final String c(Object r3, Object r4) {
        Intrinsics.h(r3, TypedValues.TransitionType.S_FROM);
        Intrinsics.h(r4, "until");
        return "Random range is empty: [" + r3 + ", " + r4 + ").";
    }

    public static final void d(double r3, double r4) {
        if (r4 <= r3) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(c(Double.valueOf(r3), Double.valueOf(r4)).toString());
    }

    public static final void e(int r3, int r4) {
        if (r4 <= r3) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(c(Integer.valueOf(r3), Integer.valueOf(r4)).toString());
    }

    public static final void f(long r3, long r4) {
        if (r4 <= r3) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(c(Long.valueOf(r3), Long.valueOf(r4)).toString());
    }

    public static final int g(int r3) {
        return 31 - Integer.numberOfLeadingZeros(r3);
    }

    public static final int h(Random r3, IntRange r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "range");
        if (r4.isEmpty() == true) goto L15;
        if (r4.f() >= Integer.MAX_VALUE) goto L9;
        return r3.q(r4.e(), r4.f() + 1);
    L9:
        if (r4.e() <= Integer.MIN_VALUE) goto L13;
        return r3.q(r4.e() - 1, r4.f()) + 1;
    L13:
        return r3.o();
    L15:
        throw new IllegalArgumentException("Cannot get random in empty range: " + r4);
    }

    public static final int i(int r3, int r4) {
        return (r3 >>> (32 - r4)) & ((-r4) >> 31);
    }
}

package kotlin.ranges;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0007*\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\r\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\f\u001a\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0018\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u00020\u001a*\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a)\u0010 \u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001d*\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u0000¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010\u0013\u001a\u0019\u0010#\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u0016\u001a\u0019\u0010$\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b$\u0010\u0019\u001a!\u0010%\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b'\u0010(\u001a!\u0010)\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b)\u0010*\u001a1\u0010-\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001e*\b\u0012\u0004\u0012\u00028\u00000\u001d*\u00028\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0007¢\u0006\u0004\b-\u0010.\u001a\u001f\u00100\u001a\u00020\u0003*\u00020\u00032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030/¢\u0006\u0004\b0\u00101\u001a\u001f\u00102\u001a\u00020\u0014*\u00020\u00142\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00140/¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Lkotlin/ranges/IntRange;", "Lkotlin/random/Random;", "random", "", "r", "(Lkotlin/ranges/IntRange;Lkotlin/random/Random;)I", TypedValues.TransitionType.S_TO, "Lkotlin/ranges/IntProgression;", CampaignEx.JSON_KEY_AD_Q, "(II)Lkotlin/ranges/IntProgression;", CmcdData.STREAMING_FORMAT_SS, "(Lkotlin/ranges/IntProgression;)Lkotlin/ranges/IntProgression;", "step", "t", "(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;", "u", "(II)Lkotlin/ranges/IntRange;", "minimumValue", "e", "(II)I", "", "f", "(JJ)J", "", "d", "(FF)F", "", "c", "(DD)D", "", "T", "maximumValue", "j", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.STREAM_TYPE_LIVE, "(III)I", "n", "(JJJ)J", CampaignEx.JSON_KEY_AD_K, "(FFF)F", "Lkotlin/ranges/ClosedFloatingPointRange;", "range", "p", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "Lkotlin/ranges/ClosedRange;", CmcdData.OBJECT_TYPE_MANIFEST, "(ILkotlin/ranges/ClosedRange;)I", "o", "(JLkotlin/ranges/ClosedRange;)J", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/ranges/RangesKt")
@SourceDebugExtension
class RangesKt___RangesKt extends RangesKt__RangesKt {
    public static double c(double r3, double r4) {
        if (r3 >= r4) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static float d(float r3, float r4) {
        if (r3 >= r4) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static int e(int r3, int r4) {
        if (r3 >= r4) goto L4;
        return r4;
    L4:
        return r3;
    }

    public static long f(long r3, long r4) {
        if (r3 >= r4) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static float g(float r3, float r4) {
        if (r3 <= r4) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static int h(int r3, int r4) {
        if (r3 <= r4) goto L4;
        return r4;
    L4:
        return r3;
    }

    public static long i(long r3, long r4) {
        if (r3 <= r4) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static Comparable j(Comparable r3, Comparable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "maximumValue");
        if (r3.compareTo(r4) <= 0) goto L5;
        return r4;
    L5:
        return r3;
    }

    public static float k(float r3, float r4, float r5) {
        if (r4 > r5) goto L12;
        if (r3 >= r4) goto L8;
        return r4;
    L8:
        if (r3 <= r5) goto L10;
        return r5;
    L10:
        return r3;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r5 + " is less than minimum " + r4 + '.');
    }

    public static int l(int r3, int r4, int r5) {
        if (r4 > r5) goto L9;
        if (r3 >= r4) goto L5;
        return r4;
    L5:
        if (r3 <= r5) goto L7;
        return r5;
    L7:
        return r3;
    L9:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r5 + " is less than minimum " + r4 + '.');
    }

    public static int m(int r3, ClosedRange r4) {
        Intrinsics.h(r4, "range");
        if ((r4 instanceof ClosedFloatingPointRange) == false) goto L7;
        return ((Number) p(Integer.valueOf(r3), (ClosedFloatingPointRange) r4)).intValue();
    L7:
        if (r4.isEmpty() == true) goto L17;
        if (r3 >= ((Number) r4.getStart()).intValue()) goto L13;
        return ((Number) r4.getStart()).intValue();
    L13:
        if (r3 > ((Number) r4.getEndInclusive()).intValue()) goto L15;
        return r3;
    L15:
        return ((Number) r4.getEndInclusive()).intValue();
    L17:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + r4 + '.');
    }

    public static long n(long r3, long r4, long r5) {
        if (r4 > r5) goto L12;
        if (r3 >= r4) goto L8;
        return r4;
    L8:
        if (r3 <= r5) goto L10;
        return r5;
    L10:
        return r3;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r5 + " is less than minimum " + r4 + '.');
    }

    public static long o(long r3, ClosedRange r4) {
        Intrinsics.h(r4, "range");
        if ((r4 instanceof ClosedFloatingPointRange) == false) goto L7;
        return ((Number) p(Long.valueOf(r3), (ClosedFloatingPointRange) r4)).longValue();
    L7:
        if (r4.isEmpty() == true) goto L17;
        if (r3 >= ((Number) r4.getStart()).longValue()) goto L13;
        return ((Number) r4.getStart()).longValue();
    L13:
        if (r3 > ((Number) r4.getEndInclusive()).longValue()) goto L15;
        return r3;
    L15:
        return ((Number) r4.getEndInclusive()).longValue();
    L17:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + r4 + '.');
    }

    public static final Comparable p(Comparable r3, ClosedFloatingPointRange r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "range");
        if (r4.isEmpty() == true) goto L17;
        if (r4.a(r3, r4.getStart()) == false) goto L11;
        if (r4.a(r4.getStart(), r3) == true) goto L11;
        return r4.getStart();
    L11:
        if (r4.a(r4.getEndInclusive(), r3) == true) goto L13;
        return r3;
    L13:
        if (r4.a(r3, r4.getEndInclusive()) == false) goto L15;
        return r3;
    L15:
        return r4.getEndInclusive();
    L17:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + r4 + '.');
    }

    public static IntProgression q(int r3, int r4) {
        return IntProgression.f86695d.a(r3, r4, -1);
    }

    public static int r(IntRange r3, Random r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "random");
        return RandomKt.h(r4, r3);
    L5:
        e = move-exception;
        throw new NoSuchElementException(e.getMessage());
    }

    public static IntProgression s(IntProgression r3) {
        Intrinsics.h(r3, "<this>");
        return IntProgression.f86695d.a(r3.f(), r3.e(), -r3.g());
    }

    public static IntProgression t(IntProgression r3, int r4) {
        Intrinsics.h(r3, "<this>");
        if (r4 <= 0) goto L5;
        boolean r5 = true;
    L6:
        RangesKt__RangesKt.a(r5, Integer.valueOf(r4));
        IntProgression.Companion r6 = IntProgression.f86695d;
        int r7 = r3.e();
        int r8 = r3.f();
        if (r3.g() > 0) goto L11;
        r4 = -r4;
    L11:
        return r6.a(r7, r8, r4);
    L5:
        r5 = false;
        goto L6
    }

    public static IntRange u(int r3, int r4) {
        if (r4 > Integer.MIN_VALUE) goto L7;
        return IntRange.f86703e.a();
    L7:
        return new IntRange(r3, r4 - 1);
    }
}

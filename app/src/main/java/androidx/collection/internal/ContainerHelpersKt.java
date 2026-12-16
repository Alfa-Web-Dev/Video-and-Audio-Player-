package androidx.collection.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0000\u001a \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0000\u001a\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0000\u001a\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0000X\u0081\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0016"}, d2 = {"EMPTY_INTS", "", "EMPTY_LONGS", "", "EMPTY_OBJECTS", "", "", "[Ljava/lang/Object;", "binarySearch", "", "array", "size", "value", "", "equal", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "idealByteArraySize", "need", "idealIntArraySize", "idealLongArraySize", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContainerHelpersKt {

    @JvmField
    @NotNull
    public static final int[] EMPTY_INTS = null;

    @JvmField
    @NotNull
    public static final long[] EMPTY_LONGS = null;

    @JvmField
    @NotNull
    public static final Object[] EMPTY_OBJECTS = null;

    static {
        EMPTY_INTS = new int[0];
        EMPTY_LONGS = new long[0];
        EMPTY_OBJECTS = new Object[0];
    }

    public static final int binarySearch(@NotNull int[] r3, int r4, int r5) {
        Intrinsics.h(r3, "array");
        int r6 = r4 - 1;
        int r7 = 0;
    L3:
        if (r7 > r6) goto L11;
        int r8 = (r7 + r6) >>> 1;
        int r9 = r3[r8];
        if (r9 < r5) goto L6;
        if (r9 <= r5) goto L9;
        r6 = r8 - 1;
        goto L3
    L9:
        return r8;
    L6:
        r7 = r8 + 1;
        goto L3
    L11:
        return ~r7;
    }

    public static final boolean equal(@Nullable Object r3, @Nullable Object r4) {
        return Intrinsics.c(r3, r4);
    }

    public static final int idealByteArraySize(int r3) {
        int r4 = 4;
    L4:
        if (r4 >= 32) goto L9;
        int r5 = (1 << r4) - 12;
        if (r3 <= r5) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return r3;
    }

    public static final int idealIntArraySize(int r3) {
        return idealByteArraySize(r3 * 4) / 4;
    }

    public static final int idealLongArraySize(int r3) {
        return idealByteArraySize(r3 * 8) / 8;
    }

    public static final int binarySearch(@NotNull long[] r4, int r5, long r6) {
        Intrinsics.h(r4, "array");
        int r7 = r5 - 1;
        int r3 = 0;
    L3:
        if (r3 > r7) goto L11;
        int r8 = (r3 + r7) >>> 1;
        long r9 = r4[r8];
        if (r9 < r6) goto L6;
        if (r9 <= r6) goto L9;
        r7 = r8 - 1;
        goto L3
    L9:
        return r8;
    L6:
        r3 = r8 + 1;
        goto L3
    L11:
        return ~r3;
    }
}

package com.example.common_player.equalizer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\u000e\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"", "xsHz", "ys", "", "hz", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([I[II)I", "values", "count", "c", "([II)[I", "a", "[I", "()[I", "REFERENCE_FREQS_HZ", "common_player_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VideoEqPresetsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f29507a = null;

    static {
        f29507a = new int[]{60, 230, 910, 3600, 14000};
    }

    public static final int[] a() {
        return f29507a;
    }

    public static final int b(int[] r9, int[] r10, int r11) {
        Intrinsics.h(r9, "xsHz");
        Intrinsics.h(r10, "ys");
        int r3 = 0;
        if (r9.length != 0) goto L6;
    L7:
        return 0;
    L6:
        if (r10.length == 0) goto L7;
        if (r11 > ArraysKt.c0(r9)) goto L13;
        return ArraysKt.c0(r10);
    L13:
        if (r11 >= ArraysKt.E0(r9)) goto L15;
        double r4 = Math.log(r11);
        int r12 = r9.length - 1;
    L17:
        if (r3 >= r12) goto L24;
        double r5 = Math.log(r9[r3]);
        int r6 = r3 + 1;
        double r7 = Math.log(r9[r6]);
        if (r4 <= r7) goto L20;
        r3 = r6;
        goto L17
    L20:
        double r8 = (r4 - r5) / (r7 - r5);
        int r13 = r10[r3];
        return MathKt.c(((double) r13) + (r8 * ((double) (r10[r6] - r13))));
    L24:
        return ArraysKt.E0(r10);
    L15:
        return ArraysKt.E0(r10);
    }

    public static final int[] c(int[] r9, int r10) {
        Intrinsics.h(r9, "values");
        int r3 = 0;
        if (r10 > 0) goto L7;
        return new int[0];
    L7:
        if (r9.length != 0) goto L11;
        return new int[r10];
    L11:
        if (r9.length != r10) goto L15;
        int[] r11 = Arrays.copyOf(r9, r9.length);
        Intrinsics.g(r11, "copyOf(...)");
        return r11;
    L15:
        if (r9.length == 1) goto L22;
        if (r10 == 1) goto L22;
        int[] r4 = new int[r10];
    L19:
        if (r3 >= r10) goto L21;
        double r5 = (((double) r3) * ((double) (r9.length - 1))) / ((double) (r10 - 1));
        int r6 = RangesKt.h((int) r5, r9.length - 1);
        int r7 = RangesKt.h(r6 + 1, r9.length - 1);
        double r8 = r5 - ((double) r6);
        int r12 = r9[r6];
        r4[r3] = MathKt.c(((double) r12) + (r8 * ((double) (r9[r7] - r12))));
        r3 = r3 + 1;
        goto L19
    L21:
        return r4;
    L22:
        int[] r13 = new int[r10];
        int r14 = 0;
    L23:
        if (r14 >= r10) goto L25;
        r13[r14] = r9[0];
        r14 = r14 + 1;
        goto L23
    L25:
        return r13;
    }
}

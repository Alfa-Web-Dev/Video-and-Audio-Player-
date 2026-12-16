package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class O7 {
    public static byte[] A0G;

    @MetaExoPlayerCustomization
    public int A00;

    @MetaExoPlayerCustomization
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;

    @MetaExoPlayerCustomization
    public int A0C;
    public int A0D;

    @MetaExoPlayerCustomization
    public int A0E;
    public long A0F;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0G, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A0G = new byte[]{113, 80, 86, 90, 81, 80, 71, 118, 90, 64, 91, 65, 80, 71, 70, 21, 78, 63, 21, 81, 80, 86, 90, 81, 80, 71, 124, 91, 92, 65, 70, 8, 16, 70, 25, 63, 21, 81, 80, 86, 90, 81, 80, 71, 103, 80, 89, 80, 84, 70, 80, 70, 8, 16, 70, 63, 21, 68, 64, 80, 64, 80, 81, 124, 91, 69, 64, 65, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 70, 94, 92, 69, 69, 80, 81, 124, 91, 69, 64, 65, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 71, 80, 91, 81, 80, 71, 80, 81, 122, 64, 65, 69, 64, 65, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 70, 94, 92, 69, 69, 80, 81, 122, 64, 65, 69, 64, 65, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 81, 71, 90, 69, 69, 80, 81, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 81, 71, 90, 69, 69, 80, 81, 124, 91, 69, 64, 65, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 88, 84, 77, 118, 90, 91, 70, 80, 86, 64, 65, 92, 67, 80, 113, 71, 90, 69, 69, 80, 81, 119, 64, 83, 83, 80, 71, 70, 8, 16, 70, 63, 21, 81, 71, 90, 69, 69, 80, 81, 97, 90, 126, 80, 76, 83, 71, 84, 88, 80, 112, 67, 80, 91, 65, 70, 8, 16, 70, 63, 21, 65, 90, 65, 84, 89, 99, 92, 81, 80, 90, 115, 71, 84, 88, 80, 101, 71, 90, 86, 80, 70, 70, 92, 91, 82, 122, 83, 83, 70, 80, 65, 96, 70, 8, 16, 70, 63, 21, 67, 92, 81, 80, 90, 115, 71, 84, 88, 80, 101, 71, 90, 86, 80, 70, 70, 92, 91, 82, 122, 83, 83, 70, 80, 65, 118, 90, 64, 91, 65, 8, 16, 70, 63, 72};
    }

    public O7() {
    }

    public final synchronized void A02() {
        monitor-enter(this);
        monitor-exit(this);
    }

    @MetaExoPlayerCustomization
    public final void A03(long r3) {
        if (this.A09 != 0) goto L7;
        int r4 = -1;
    L5:
        this.A01 = r4;
        return;
    L7:
        r4 = (int) (r3 / ((long) this.A09));
        goto L5
    }

    @MetaExoPlayerCustomization
    public final void A04(Pair<Long, Integer> newSamplePerFrameDecodeTimeAndCount) {
        long r4 = ((long) this.A0C) * ((long) this.A00);
        this.A0C += ((Integer) newSamplePerFrameDecodeTimeAndCount.second).intValue();
        long updatedTotalDecodeTime = ((Long) newSamplePerFrameDecodeTimeAndCount.first).longValue() + r4;
        if (this.A0C != 0) goto L7;
        int r3 = -1;
    L5:
        this.A00 = r3;
        return;
    L7:
        long currentTotalDecodeTime = this.A0C;
        r3 = (int) (updatedTotalDecodeTime / currentTotalDecodeTime);
        goto L5
    }

    public final String toString() {
        return N1.A0n(A00(0, 333, 75), new Object[]{Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A08), Integer.valueOf(this.A0A), Integer.valueOf(this.A09), Integer.valueOf(this.A0B), Integer.valueOf(this.A04), Integer.valueOf(this.A05), Integer.valueOf(this.A07), Integer.valueOf(this.A06), Long.valueOf(this.A0F), Integer.valueOf(this.A0D)});
    }
}

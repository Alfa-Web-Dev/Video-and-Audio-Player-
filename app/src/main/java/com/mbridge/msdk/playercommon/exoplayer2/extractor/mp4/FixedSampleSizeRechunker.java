package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.FixedSampleSizeRechunker$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        /* synthetic */ Results(long[] r3, int[] r4, int r5, long[] r6, int[] r7, long r8, AnonymousClass1 r9) {
            this(r3, r4, r5, r6, r7, r8);
        }

        private Results(long[] r3, int[] r4, int r5, long[] r6, int[] r7, long r8) {
            this.offsets = r3;
            this.sizes = r4;
            this.maximumSize = r5;
            this.timestamps = r6;
            this.flags = r7;
            this.duration = r8;
        }
    }

    private FixedSampleSizeRechunker() {
    }

    public static Results rechunk(int r16, long[] r17, int[] r18, long r19) {
        int r3 = 8192 / r16;
        int r4 = r18.length;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r7 = r7 + Util.ceilDivide(r18[r6], r3);
        r6 = r6 + 1;
        goto L3
    L5:
        long[] r8 = new long[r7];
        int[] r9 = new int[r7];
        long[] r10 = new long[r7];
        int[] r11 = new int[r7];
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
    L7:
        if (r5 >= r18.length) goto L13;
        int r15 = r18[r5];
        long r110 = r17[r5];
    L9:
        if (r15 <= 0) goto L11;
        int r20 = Math.min(r3, r15);
        r8[r13] = r110;
        int r111 = r16 * r20;
        r9[r13] = r111;
        r14 = Math.max(r14, r111);
        r10[r13] = ((long) r12) * r19;
        r11[r13] = 1;
        r110 = r110 + ((long) r9[r13]);
        r12 = r12 + r20;
        r15 = r15 - r20;
        r13 = r13 + 1;
        goto L9
    L11:
        r5 = r5 + 1;
        goto L7
    L13:
        return new Results(r8, r9, r14, r10, r11, r19 * ((long) r12), null);
    }
}

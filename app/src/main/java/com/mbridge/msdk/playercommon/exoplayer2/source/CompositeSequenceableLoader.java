package com.mbridge.msdk.playercommon.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public class CompositeSequenceableLoader implements SequenceableLoader {
    protected final SequenceableLoader[] loaders;

    public CompositeSequenceableLoader(SequenceableLoader[] r3) {
        this.loaders = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r18) {
        boolean r3 = false;
    L3:
        long r4 = getNextLoadPositionUs();
        if (r4 == Long.MIN_VALUE) goto L5;
        SequenceableLoader[] r9 = this.loaders;
        int r10 = r9.length;
        int r11 = 0;
        boolean r12 = false;
    L7:
        if (r11 >= r10) goto L19;
        SequenceableLoader r13 = r9[r11];
        long r14 = r13.getNextLoadPositionUs();
        if (r14 != Long.MIN_VALUE) goto L11;
    L13:
        boolean r16 = false;
    L15:
        if (r14 == r4) goto L17;
        if (r16 == true) goto L17;
    L18:
        r11 = r11 + 1;
    L17:
        r12 = r12 | r13.continueLoading(r18);
        goto L18
    L11:
        if (r14 > r18) goto L13;
        r16 = true;
        goto L15
    L19:
        r3 = r3 | r12;
        if (r12 == true) goto L3;
        return r3;
    L5:
        return r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public final long getBufferedPositionUs() {
        SequenceableLoader[] r3 = this.loaders;
        int r4 = r3.length;
        int r5 = 0;
        long r6 = Long.MAX_VALUE;
    L4:
        if (r5 >= r4) goto L10;
        long r9 = r3[r5].getBufferedPositionUs();
        if (r9 == Long.MIN_VALUE) goto L8;
        r6 = Math.min(r6, r9);
    L8:
        r5 = r5 + 1;
        goto L4
    L10:
        if (r6 != Long.MAX_VALUE) goto L12;
        return Long.MIN_VALUE;
    L12:
        return r6;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public final long getNextLoadPositionUs() {
        SequenceableLoader[] r3 = this.loaders;
        int r4 = r3.length;
        int r5 = 0;
        long r6 = Long.MAX_VALUE;
    L4:
        if (r5 >= r4) goto L10;
        long r9 = r3[r5].getNextLoadPositionUs();
        if (r9 == Long.MIN_VALUE) goto L8;
        r6 = Math.min(r6, r9);
    L8:
        r5 = r5 + 1;
        goto L4
    L10:
        if (r6 != Long.MAX_VALUE) goto L12;
        return Long.MIN_VALUE;
    L12:
        return r6;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public final void reevaluateBuffer(long r5) {
        SequenceableLoader[] r3 = this.loaders;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6].reevaluateBuffer(r5);
        r6 = r6 + 1;
        goto L3
    }
}

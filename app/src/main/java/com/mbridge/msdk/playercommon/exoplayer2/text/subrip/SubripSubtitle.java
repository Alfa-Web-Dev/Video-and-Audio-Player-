package com.mbridge.msdk.playercommon.exoplayer2.text.subrip;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class SubripSubtitle implements Subtitle {
    private final long[] cueTimesUs;
    private final Cue[] cues;

    public SubripSubtitle(Cue[] r3, long[] r4) {
        this.cues = r3;
        this.cueTimesUs = r4;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public List<Cue> getCues(long r4) {
        int r5 = Util.binarySearchFloor(this.cueTimesUs, r4, true, false);
        if (r5 == (-1)) goto L10;
        Cue r6 = this.cues[r5];
        if (r6 == null) goto L10;
        return Collections.singletonList(r6);
    L10:
        return Collections.EMPTY_LIST;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public long getEventTime(int r4) {
        boolean r3 = false;
        if (r4 < 0) goto L5;
        boolean r5 = true;
    L6:
        Assertions.checkArgument(r5);
        if (r4 >= this.cueTimesUs.length) goto L9;
        r3 = true;
    L9:
        Assertions.checkArgument(r3);
        return this.cueTimesUs[r4];
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.cueTimesUs.length;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
        int r4 = Util.binarySearchCeil(this.cueTimesUs, r3, false, false);
        if (r4 >= this.cueTimesUs.length) goto L5;
        return r4;
    L5:
        return -1;
    }
}

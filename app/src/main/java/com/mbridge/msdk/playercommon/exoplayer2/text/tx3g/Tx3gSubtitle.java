package com.mbridge.msdk.playercommon.exoplayer2.text.tx3g;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class Tx3gSubtitle implements Subtitle {
    public static final Tx3gSubtitle EMPTY = null;
    private final List<Cue> cues;

    static {
        EMPTY = new Tx3gSubtitle();
    }

    public Tx3gSubtitle(Cue r3) {
        this.cues = Collections.singletonList(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public List<Cue> getCues(long r3) {
        if (r3 < 0) goto L7;
        return this.cues;
    L7:
        return Collections.EMPTY_LIST;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public long getEventTime(int r3) {
        if (r3 != 0) goto L4;
        boolean r4 = true;
    L5:
        Assertions.checkArgument(r4);
        return 0;
    L4:
        r4 = false;
        goto L5
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return 1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
        if (r3 >= 0) goto L6;
        return 0;
    L6:
        return -1;
    }

    private Tx3gSubtitle() {
        this.cues = Collections.EMPTY_LIST;
    }
}

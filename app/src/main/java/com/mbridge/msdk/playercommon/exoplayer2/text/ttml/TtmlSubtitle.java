package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlSubtitle implements Subtitle {
    private final long[] eventTimesUs;
    private final Map<String, TtmlStyle> globalStyles;
    private final Map<String, TtmlRegion> regionMap;
    private final TtmlNode root;

    public TtmlSubtitle(TtmlNode r3, Map<String, TtmlStyle> r4, Map<String, TtmlRegion> r5) {
        this.root = r3;
        this.regionMap = r5;
        if (r4 == null) goto L5;
        Map<String, TtmlStyle> r6 = Collections.unmodifiableMap(r4);
    L6:
        this.globalStyles = r6;
        this.eventTimesUs = r3.getEventTimesUs();
        return;
    L5:
        r6 = Collections.EMPTY_MAP;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public List<Cue> getCues(long r4) {
        return this.root.getCues(r4, this.globalStyles, this.regionMap);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public long getEventTime(int r4) {
        return this.eventTimesUs[r4];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.eventTimesUs.length;
    }

    Map<String, TtmlStyle> getGlobalStyles() {
        return this.globalStyles;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
        int r4 = Util.binarySearchCeil(this.eventTimesUs, r3, false, false);
        if (r4 >= this.eventTimesUs.length) goto L5;
        return r4;
    L5:
        return -1;
    }

    TtmlNode getRoot() {
        return this.root;
    }
}

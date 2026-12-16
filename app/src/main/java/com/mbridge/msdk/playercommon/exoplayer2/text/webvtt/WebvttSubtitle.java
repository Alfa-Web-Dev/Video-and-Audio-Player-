package com.mbridge.msdk.playercommon.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.mbridge.msdk.playercommon.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class WebvttSubtitle implements Subtitle {
    private final long[] cueTimesUs;
    private final List<WebvttCue> cues;
    private final int numCues;
    private final long[] sortedCueTimesUs;

    public WebvttSubtitle(List<WebvttCue> r7) {
        this.cues = r7;
        int r3 = r7.size();
        this.numCues = r3;
        this.cueTimesUs = new long[r3 * 2];
        int r4 = 0;
    L4:
        if (r4 >= this.numCues) goto L6;
        WebvttCue r5 = r7.get(r4);
        int r6 = r4 * 2;
        long[] r8 = this.cueTimesUs;
        r8[r6] = r5.startTime;
        r8[r6 + 1] = r5.endTime;
        r4 = r4 + 1;
        goto L4
    L6:
        long[] r9 = this.cueTimesUs;
        long[] r10 = Arrays.copyOf(r9, r9.length);
        this.sortedCueTimesUs = r10;
        Arrays.sort(r10);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public List<Cue> getCues(long r9) {
        SpannableStringBuilder r3 = null;
        ArrayList r4 = null;
        int r5 = 0;
        WebvttCue r6 = null;
    L4:
        if (r5 >= this.numCues) goto L21;
        long[] r7 = this.cueTimesUs;
        int r8 = r5 * 2;
        if (r7[r8] > r9) goto L20;
        if (r9 >= r7[r8 + 1]) goto L20;
        if (r4 != null) goto L11;
        r4 = new ArrayList();
    L11:
        WebvttCue r10 = this.cues.get(r5);
        if (r10.isNormalCue() == false) goto L19;
        if (r6 != null) goto L16;
        r6 = r10;
        goto L20
    L16:
        if (r3 != null) goto L18;
        r3 = new SpannableStringBuilder();
        r3.append(r6.text).append("\n").append(r10.text);
        goto L20
    L18:
        r3.append("\n").append(r10.text);
        goto L20
    L19:
        r4.add(r10);
    L20:
        r5 = r5 + 1;
        goto L4
    L21:
        if (r3 == null) goto L23;
        r4.add(new WebvttCue(r3));
    L25:
        if (r4 == null) goto L28;
        return r4;
    L28:
        return Collections.EMPTY_LIST;
    L23:
        if (r6 == null) goto L25;
        r4.add(r6);
        goto L25
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public long getEventTime(int r4) {
        boolean r3 = false;
        if (r4 < 0) goto L5;
        boolean r5 = true;
    L6:
        Assertions.checkArgument(r5);
        if (r4 >= this.sortedCueTimesUs.length) goto L9;
        r3 = true;
    L9:
        Assertions.checkArgument(r3);
        return this.sortedCueTimesUs[r4];
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getEventTimeCount() {
        return this.sortedCueTimesUs.length;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle
    public int getNextEventTimeIndex(long r3) {
        int r4 = Util.binarySearchCeil(this.sortedCueTimesUs, r3, false, false);
        if (r4 >= this.sortedCueTimesUs.length) goto L5;
        return r4;
    L5:
        return -1;
    }
}

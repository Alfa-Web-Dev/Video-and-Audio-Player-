package com.mbridge.msdk.playercommon.exoplayer2.text;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Subtitle {
    List<Cue> getCues(long r3);

    long getEventTime(int r3);

    int getEventTimeCount();

    int getNextEventTimeIndex(long r3);
}

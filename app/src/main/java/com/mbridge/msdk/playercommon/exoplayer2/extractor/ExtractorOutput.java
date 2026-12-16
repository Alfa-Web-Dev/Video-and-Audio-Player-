package com.mbridge.msdk.playercommon.exoplayer2.extractor;

/* JADX INFO: loaded from: classes5.dex */
public interface ExtractorOutput {
    void endTracks();

    void seekMap(SeekMap r3);

    TrackOutput track(int r3, int r4);
}

package androidx.media3.exoplayer.text;

import androidx.media3.common.text.Cue;
import androidx.media3.extractor.text.CuesWithTiming;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes2.dex */
interface CuesResolver {
    boolean addCues(CuesWithTiming r3, long r4);

    void clear();

    void discardCuesBeforeTimeUs(long r3);

    ImmutableList<Cue> getCuesAtTimeUs(long r3);

    long getNextCueChangeTimeUs(long r3);

    long getPreviousCueChangeTimeUs(long r3);
}

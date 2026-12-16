package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class CuesWithTiming {
    public final ImmutableList<Cue> cues;
    public final long durationUs;
    public final long endTimeUs;
    public final long startTimeUs;

    public CuesWithTiming(List<Cue> r3, long r4, long r6) {
        this.cues = ImmutableList.y(r3);
        this.startTimeUs = r4;
        this.durationUs = r6;
        long r5 = -9223372036854775807L;
        if (r4 != (-9223372036854775807L)) goto L5;
    L8:
        this.endTimeUs = r5;
        return;
    L5:
        if (r6 == (-9223372036854775807L)) goto L8;
        r5 = r4 + r6;
        goto L8
    }
}

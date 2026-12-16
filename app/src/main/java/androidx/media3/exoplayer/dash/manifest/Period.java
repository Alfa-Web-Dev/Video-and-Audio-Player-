package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class Period {
    public final List<AdaptationSet> adaptationSets;

    @Nullable
    public final Descriptor assetIdentifier;
    public final List<EventStream> eventStreams;

    @Nullable
    public final String id;
    public final long startMs;

    public Period(@Nullable String r8, long r9, List<AdaptationSet> r11) {
        this(r8, r9, r11, Collections.EMPTY_LIST, null);
    }

    public int getAdaptationSetIndex(int r4) {
        int r3 = this.adaptationSets.size();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L8;
        if (this.adaptationSets.get(r5).type == r4) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    public Period(@Nullable String r8, long r9, List<AdaptationSet> r11, List<EventStream> r12) {
        this(r8, r9, r11, r12, null);
    }

    public Period(@Nullable String r3, long r4, List<AdaptationSet> r5, List<EventStream> r6, @Nullable Descriptor r7) {
        this.id = r3;
        this.startMs = r4;
        this.adaptationSets = Collections.unmodifiableList(r5);
        this.eventStreams = Collections.unmodifiableList(r6);
        this.assetIdentifier = r7;
    }
}

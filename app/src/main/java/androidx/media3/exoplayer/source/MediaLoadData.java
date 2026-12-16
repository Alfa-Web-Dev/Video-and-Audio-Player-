package androidx.media3.exoplayer.source;

import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MediaLoadData {
    public final int dataType;
    public final long mediaEndTimeMs;
    public final long mediaStartTimeMs;

    @Nullable
    public final Format trackFormat;

    @Nullable
    public final Object trackSelectionData;
    public final int trackSelectionReason;
    public final int trackType;

    public MediaLoadData(int r11) {
        this(r11, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public MediaLoadData(int r3, int r4, @Nullable Format r5, int r6, @Nullable Object r7, long r8, long r9) {
        this.dataType = r3;
        this.trackType = r4;
        this.trackFormat = r5;
        this.trackSelectionReason = r6;
        this.trackSelectionData = r7;
        this.mediaStartTimeMs = r8;
        this.mediaEndTimeMs = r9;
    }
}

package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ProgressiveDownloadHelper extends DownloadHelper {

    @Nullable
    private final String customCacheKey;
    private final Uri uri;

    public ProgressiveDownloadHelper(Uri r3) {
        this(r3, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadHelper
    public DownloadAction getDownloadAction(@Nullable byte[] r4, List<TrackKey> r5) {
        return new ProgressiveDownloadAction(this.uri, false, r4, this.customCacheKey);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadHelper
    public int getPeriodCount() {
        return 1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadHelper
    public DownloadAction getRemoveAction(@Nullable byte[] r5) {
        return new ProgressiveDownloadAction(this.uri, true, r5, this.customCacheKey);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadHelper
    public TrackGroupArray getTrackGroups(int r3) {
        return TrackGroupArray.EMPTY;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadHelper
    protected void prepareInternal() {
    }

    public ProgressiveDownloadHelper(Uri r3, @Nullable String r4) {
        this.uri = r3;
        this.customCacheKey = r4;
    }
}

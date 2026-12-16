package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DownloadHelper {

    public interface Callback {
        void onPrepareError(DownloadHelper r3, IOException r4);

        void onPrepared(DownloadHelper r3);
    }

    public DownloadHelper() {
    }

    public abstract DownloadAction getDownloadAction(@Nullable byte[] r3, List<TrackKey> r4);

    public abstract int getPeriodCount();

    public abstract DownloadAction getRemoveAction(@Nullable byte[] r3);

    public abstract TrackGroupArray getTrackGroups(int r3);

    public void prepare(final Callback r3) {
        if (Looper.myLooper() == null) goto L5;
        Looper r4 = Looper.myLooper();
    L6:
        final Handler r5 = new Handler(r4);
        new AnonymousClass1(this, r5, r3).start();
        return;
    L5:
        r4 = Looper.getMainLooper();
        goto L6
    }

    protected abstract void prepareInternal() throws IOException;
}

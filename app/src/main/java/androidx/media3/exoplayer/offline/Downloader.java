package androidx.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Downloader {

    public interface ProgressListener {
        void onProgress(long r3, long r4, float r5);
    }

    void cancel();

    void download(@Nullable ProgressListener r3) throws IOException, InterruptedException;

    void remove();
}

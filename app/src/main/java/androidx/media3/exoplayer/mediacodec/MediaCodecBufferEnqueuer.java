package androidx.media3.exoplayer.mediacodec;

import android.os.Bundle;
import androidx.media3.decoder.CryptoInfo;

/* JADX INFO: loaded from: classes2.dex */
interface MediaCodecBufferEnqueuer {
    void flush();

    void maybeThrowException();

    void queueInputBuffer(int r3, int r4, int r5, long r6, int r7);

    void queueSecureInputBuffer(int r3, int r4, CryptoInfo r5, long r6, int r7);

    void setParameters(Bundle r3);

    void shutdown();

    void start();

    void waitUntilQueueingComplete() throws InterruptedException;
}

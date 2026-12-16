package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BufferInfo {
    public final int flags;
    public final long presentationTimeUs;
    public final int size;

    public BufferInfo(long r3, int r4, int r5) {
        this.presentationTimeUs = r3;
        this.size = r4;
        this.flags = r5;
    }
}

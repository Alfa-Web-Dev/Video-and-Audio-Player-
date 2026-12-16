package androidx.media3.muxer;

import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MuxerException extends Exception {
    static {
        MediaLibraryInfo.registerModule("media3.muxer");
    }

    public MuxerException(String r3, Throwable r4) {
        super(r3, r4);
    }
}

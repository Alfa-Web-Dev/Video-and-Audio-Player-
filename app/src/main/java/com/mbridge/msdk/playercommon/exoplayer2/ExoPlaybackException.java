package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public final class ExoPlaybackException extends Exception {
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    public final int rendererIndex;
    public final int type;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Type {
    }

    private ExoPlaybackException(int r3, String r4, Throwable r5, int r6) {
        super(r4, r5);
        this.type = r3;
        this.rendererIndex = r6;
    }

    public static ExoPlaybackException createForRenderer(Exception r3, int r4) {
        return new ExoPlaybackException(1, null, r3, r4);
    }

    public static ExoPlaybackException createForSource(IOException r4) {
        return new ExoPlaybackException(0, null, r4, -1);
    }

    static ExoPlaybackException createForUnexpected(RuntimeException r4) {
        return new ExoPlaybackException(2, null, r4, -1);
    }

    public Exception getRendererException() {
        boolean r3 = true;
        if (this.type == 1) goto L6;
        r3 = false;
    L6:
        Assertions.checkState(r3);
        return (Exception) getCause();
    }

    public IOException getSourceException() {
        if (this.type != 0) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        return (IOException) getCause();
    L5:
        r3 = false;
        goto L6
    }

    public RuntimeException getUnexpectedException() {
        if (this.type != 2) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        return (RuntimeException) getCause();
    L5:
        r3 = false;
        goto L6
    }
}

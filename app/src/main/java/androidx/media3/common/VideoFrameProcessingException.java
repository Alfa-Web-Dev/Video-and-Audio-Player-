package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class VideoFrameProcessingException extends Exception {
    public final long presentationTimeUs;

    public VideoFrameProcessingException(String r3) {
        this(r3, -9223372036854775807L);
    }

    public static VideoFrameProcessingException from(Exception r3) {
        return from(r3, -9223372036854775807L);
    }

    private static String getPresentationTimeUsString(long r3) {
        if (r3 != (-9223372036854775807L)) goto L7;
        return " @UNSET";
    L7:
        return " @" + r3;
    }

    public VideoFrameProcessingException(String r3, long r4) {
        super(r3 + getPresentationTimeUsString(r4));
        this.presentationTimeUs = r4;
    }

    public static VideoFrameProcessingException from(Exception r3, long r4) {
        if ((r3 instanceof VideoFrameProcessingException) == false) goto L7;
        return (VideoFrameProcessingException) r3;
    L7:
        return new VideoFrameProcessingException(r3, r4);
    }

    public VideoFrameProcessingException(String r3, Throwable r4) {
        this(r3, r4, -9223372036854775807L);
    }

    public VideoFrameProcessingException(String r3, Throwable r4, long r5) {
        super(r3 + getPresentationTimeUsString(r5), r4);
        this.presentationTimeUs = r5;
    }

    public VideoFrameProcessingException(Throwable r3) {
        this(r3, -9223372036854775807L);
    }

    public VideoFrameProcessingException(Throwable r3, long r4) {
        super(getPresentationTimeUsString(r4), r3);
        this.presentationTimeUs = r4;
    }
}

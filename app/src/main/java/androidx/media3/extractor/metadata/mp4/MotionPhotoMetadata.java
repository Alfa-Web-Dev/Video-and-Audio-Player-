package androidx.media3.extractor.metadata.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
@Deprecated
public class MotionPhotoMetadata implements Metadata.Entry {
    public final long photoPresentationTimestampUs;
    public final long photoSize;
    public final long photoStartPosition;
    public final long videoSize;
    public final long videoStartPosition;

    public MotionPhotoMetadata(long r3, long r4, long r5, long r7, long r9) {
        this.photoStartPosition = r3;
        this.photoSize = r4;
        this.photoPresentationTimestampUs = r5;
        this.videoStartPosition = r7;
        this.videoSize = r9;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L21:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L21;
        MotionPhotoMetadata r8 = (MotionPhotoMetadata) r7;
        if (this.photoStartPosition != r8.photoStartPosition) goto L21;
        if (this.photoSize != r8.photoSize) goto L21;
        if (this.photoPresentationTimestampUs != r8.photoPresentationTimestampUs) goto L21;
        if (this.videoStartPosition != r8.videoStartPosition) goto L21;
        if (this.videoSize != r8.videoSize) goto L21;
        return true;
    }

    public int hashCode() {
        return ((((((((527 + Longs.g(this.photoStartPosition)) * 31) + Longs.g(this.photoSize)) * 31) + Longs.g(this.photoPresentationTimestampUs)) * 31) + Longs.g(this.videoStartPosition)) * 31) + Longs.g(this.videoSize);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.photoStartPosition + ", photoSize=" + this.photoSize + ", photoPresentationTimestampUs=" + this.photoPresentationTimestampUs + ", videoStartPosition=" + this.videoStartPosition + ", videoSize=" + this.videoSize;
    }
}

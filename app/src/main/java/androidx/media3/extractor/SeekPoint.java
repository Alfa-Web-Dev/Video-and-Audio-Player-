package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SeekPoint {
    public static final SeekPoint START = null;
    public final long position;
    public final long timeUs;

    static {
        START = new SeekPoint(0, 0);
    }

    public SeekPoint(long r3, long r4) {
        this.timeUs = r3;
        this.position = r4;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L15:
        return false;
    L8:
        if (SeekPoint.class != r7.getClass()) goto L15;
        SeekPoint r8 = (SeekPoint) r7;
        if (this.timeUs != r8.timeUs) goto L15;
        if (this.position != r8.position) goto L15;
        return true;
    }

    public int hashCode() {
        return (((int) this.timeUs) * 31) + ((int) this.position);
    }

    public String toString() {
        return "[timeUs=" + this.timeUs + ", position=" + this.position + "]";
    }
}

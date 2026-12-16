package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Mp4TimestampData implements Metadata.Entry {
    public static final int TIMESCALE_UNSET = -1;
    private static final int UNIX_EPOCH_TO_MP4_TIME_DELTA_SECONDS = 2082844800;
    public final long creationTimestampSeconds;
    public final long modificationTimestampSeconds;
    public final long timescale;

    public Mp4TimestampData(long r3, long r4) {
        this.creationTimestampSeconds = r3;
        this.modificationTimestampSeconds = r4;
        this.timescale = -1;
    }

    public static long unixTimeToMp4TimeSeconds(long r3) {
        return (r3 / 1000) + 2082844800;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Mp4TimestampData) == true) goto L8;
        return false;
    L8:
        Mp4TimestampData r9 = (Mp4TimestampData) r8;
        if (this.creationTimestampSeconds == r9.creationTimestampSeconds) goto L11;
    L15:
        return false;
    L11:
        if (this.modificationTimestampSeconds != r9.modificationTimestampSeconds) goto L15;
        if (this.timescale != r9.timescale) goto L15;
        return true;
    }

    public int hashCode() {
        return ((((527 + Longs.g(this.creationTimestampSeconds)) * 31) + Longs.g(this.modificationTimestampSeconds)) * 31) + Longs.g(this.timescale);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.creationTimestampSeconds + ", modification time=" + this.modificationTimestampSeconds + ", timescale=" + this.timescale;
    }

    public Mp4TimestampData(long r3, long r4, long r5) {
        this.creationTimestampSeconds = r3;
        this.modificationTimestampSeconds = r4;
        this.timescale = r5;
    }
}

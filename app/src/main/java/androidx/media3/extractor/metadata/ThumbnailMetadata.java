package androidx.media3.extractor.metadata;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Longs;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ThumbnailMetadata implements Metadata.Entry {
    public final long presentationTimeUs;

    public ThumbnailMetadata(long r3) {
        this.presentationTimeUs = r3;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L13:
        return false;
    L8:
        if (ThumbnailMetadata.class != r7.getClass()) goto L13;
        if (this.presentationTimeUs != ((ThumbnailMetadata) r7).presentationTimeUs) goto L13;
        return true;
    }

    public int hashCode() {
        return 527 + Longs.g(this.presentationTimeUs);
    }

    public String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.presentationTimeUs;
    }
}

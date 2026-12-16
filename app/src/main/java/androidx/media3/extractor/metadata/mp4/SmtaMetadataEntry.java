package androidx.media3.extractor.metadata.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.primitives.Floats;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SmtaMetadataEntry implements Metadata.Entry {
    public final float captureFrameRate;
    public final int svcTemporalLayerCount;

    public SmtaMetadataEntry(float r3, int r4) {
        this.captureFrameRate = r3;
        this.svcTemporalLayerCount = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (SmtaMetadataEntry.class != r5.getClass()) goto L15;
        SmtaMetadataEntry r6 = (SmtaMetadataEntry) r5;
        if (this.captureFrameRate != r6.captureFrameRate) goto L15;
        if (this.svcTemporalLayerCount != r6.svcTemporalLayerCount) goto L15;
        return true;
    }

    public int hashCode() {
        return ((527 + Floats.c(this.captureFrameRate)) * 31) + this.svcTemporalLayerCount;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.captureFrameRate + ", svcTemporalLayerCount=" + this.svcTemporalLayerCount;
    }
}

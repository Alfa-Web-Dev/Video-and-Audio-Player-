package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class MlltFrame extends Id3Frame {
    public static final String ID = "MLLT";
    public final int bytesBetweenReference;
    public final int[] bytesDeviations;
    public final int millisecondsBetweenReference;
    public final int[] millisecondsDeviations;
    public final int mpegFramesBetweenReference;

    public MlltFrame(int r3, int r4, int r5, int[] r6, int[] r7) {
        super("MLLT");
        this.mpegFramesBetweenReference = r3;
        this.bytesBetweenReference = r4;
        this.millisecondsBetweenReference = r5;
        this.bytesDeviations = r6;
        this.millisecondsDeviations = r7;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (MlltFrame.class != r5.getClass()) goto L21;
        MlltFrame r6 = (MlltFrame) r5;
        if (this.mpegFramesBetweenReference != r6.mpegFramesBetweenReference) goto L21;
        if (this.bytesBetweenReference != r6.bytesBetweenReference) goto L21;
        if (this.millisecondsBetweenReference != r6.millisecondsBetweenReference) goto L21;
        if (Arrays.equals(this.bytesDeviations, r6.bytesDeviations) == false) goto L21;
        if (Arrays.equals(this.millisecondsDeviations, r6.millisecondsDeviations) == false) goto L21;
        return true;
    }

    public int hashCode() {
        return ((((((((527 + this.mpegFramesBetweenReference) * 31) + this.bytesBetweenReference) * 31) + this.millisecondsBetweenReference) * 31) + Arrays.hashCode(this.bytesDeviations)) * 31) + Arrays.hashCode(this.millisecondsDeviations);
    }
}

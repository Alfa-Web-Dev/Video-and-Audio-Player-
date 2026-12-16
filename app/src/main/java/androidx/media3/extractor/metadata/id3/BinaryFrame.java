package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class BinaryFrame extends Id3Frame {
    public final byte[] data;

    public BinaryFrame(String r3, byte[] r4) {
        super(r3);
        this.data = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (BinaryFrame.class != r5.getClass()) goto L15;
        BinaryFrame r6 = (BinaryFrame) r5;
        if (this.id.equals(r6.id) == false) goto L15;
        if (Arrays.equals(this.data, r6.data) == false) goto L15;
        return true;
    }

    public int hashCode() {
        return ((527 + this.id.hashCode()) * 31) + Arrays.hashCode(this.data);
    }
}

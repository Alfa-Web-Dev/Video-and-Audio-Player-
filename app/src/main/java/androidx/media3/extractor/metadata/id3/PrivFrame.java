package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class PrivFrame extends Id3Frame {
    public static final String ID = "PRIV";
    public final String owner;
    public final byte[] privateData;

    public PrivFrame(String r3, byte[] r4) {
        super("PRIV");
        this.owner = r3;
        this.privateData = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (PrivFrame.class != r5.getClass()) goto L15;
        PrivFrame r6 = (PrivFrame) r5;
        if (Objects.equals(this.owner, r6.owner) == false) goto L15;
        if (Arrays.equals(this.privateData, r6.privateData) == false) goto L15;
        return true;
    }

    public int hashCode() {
        String r3 = this.owner;
        if (r3 == null) goto L5;
        int r4 = r3.hashCode();
    L7:
        return ((527 + r4) * 31) + Arrays.hashCode(this.privateData);
    L5:
        r4 = 0;
        goto L7
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": owner=" + this.owner;
    }
}

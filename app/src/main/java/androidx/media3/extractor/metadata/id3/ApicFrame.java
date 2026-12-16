package androidx.media3.extractor.metadata.id3;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ApicFrame extends Id3Frame {
    public static final String ID = "APIC";

    @Nullable
    public final String description;
    public final String mimeType;
    public final byte[] pictureData;
    public final int pictureType;

    public ApicFrame(String r3, @Nullable String r4, int r5, byte[] r6) {
        super("APIC");
        this.mimeType = r3;
        this.description = r4;
        this.pictureType = r5;
        this.pictureData = r6;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (ApicFrame.class != r5.getClass()) goto L19;
        ApicFrame r6 = (ApicFrame) r5;
        if (this.pictureType != r6.pictureType) goto L19;
        if (Objects.equals(this.mimeType, r6.mimeType) == false) goto L19;
        if (Objects.equals(this.description, r6.description) == false) goto L19;
        if (Arrays.equals(this.pictureData, r6.pictureData) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r3 = (527 + this.pictureType) * 31;
        String r4 = this.mimeType;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.description;
        if (r8 == null) goto L10;
        r5 = r8.hashCode();
    L10:
        return ((r7 + r5) * 31) + Arrays.hashCode(this.pictureData);
    L5:
        r6 = 0;
        goto L6
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder r3) {
        r3.maybeSetArtworkData(this.pictureData, this.pictureType);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": mimeType=" + this.mimeType + ", description=" + this.description;
    }
}

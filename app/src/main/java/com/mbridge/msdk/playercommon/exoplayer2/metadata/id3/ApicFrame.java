package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = null;
    public static final String ID = "APIC";
    public final String description;
    public final String mimeType;
    public final byte[] pictureData;
    public final int pictureType;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ApicFrame(String r3, String r4, int r5, byte[] r6) {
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
        if (Util.areEqual(this.mimeType, r6.mimeType) == false) goto L19;
        if (Util.areEqual(this.description, r6.description) == false) goto L19;
        if (Arrays.equals(this.pictureData, r6.pictureData) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r3 = (this.pictureType + 527) * 31;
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

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": mimeType=" + this.mimeType + ", description=" + this.description;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.mimeType);
        r3.writeString(this.description);
        r3.writeInt(this.pictureType);
        r3.writeByteArray(this.pictureData);
    }

    ApicFrame(Parcel r3) {
        super("APIC");
        this.mimeType = r3.readString();
        this.description = r3.readString();
        this.pictureType = r3.readInt();
        this.pictureData = r3.createByteArray();
    }
}

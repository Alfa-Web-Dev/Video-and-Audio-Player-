package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = null;
    public static final String ID = "GEOB";
    public final byte[] data;
    public final String description;
    public final String filename;
    public final String mimeType;

    static {
        CREATOR = new AnonymousClass1();
    }

    public GeobFrame(String r3, String r4, String r5, byte[] r6) {
        super("GEOB");
        this.mimeType = r3;
        this.filename = r4;
        this.description = r5;
        this.data = r6;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (GeobFrame.class != r5.getClass()) goto L19;
        GeobFrame r6 = (GeobFrame) r5;
        if (Util.areEqual(this.mimeType, r6.mimeType) == false) goto L19;
        if (Util.areEqual(this.filename, r6.filename) == false) goto L19;
        if (Util.areEqual(this.description, r6.description) == false) goto L19;
        if (Arrays.equals(this.data, r6.data) == false) goto L19;
        return true;
    }

    public int hashCode() {
        String r3 = this.mimeType;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = (r5 + 527) * 31;
        String r7 = this.filename;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.description;
        if (r10 == null) goto L14;
        r4 = r10.hashCode();
    L14:
        return ((r9 + r4) * 31) + Arrays.hashCode(this.data);
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": mimeType=" + this.mimeType + ", filename=" + this.filename + ", description=" + this.description;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.mimeType);
        r3.writeString(this.filename);
        r3.writeString(this.description);
        r3.writeByteArray(this.data);
    }

    GeobFrame(Parcel r3) {
        super("GEOB");
        this.mimeType = r3.readString();
        this.filename = r3.readString();
        this.description = r3.readString();
        this.data = r3.createByteArray();
    }
}

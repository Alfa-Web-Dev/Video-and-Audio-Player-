package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = null;
    public final byte[] data;

    static {
        CREATOR = new AnonymousClass1();
    }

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
        return ((this.id.hashCode() + 527) * 31) + Arrays.hashCode(this.data);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.id);
        r3.writeByteArray(this.data);
    }

    BinaryFrame(Parcel r3) {
        super(r3.readString());
        this.data = r3.createByteArray();
    }
}

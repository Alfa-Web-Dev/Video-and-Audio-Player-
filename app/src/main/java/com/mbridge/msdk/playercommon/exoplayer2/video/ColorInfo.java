package com.mbridge.msdk.playercommon.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator<ColorInfo> CREATOR = null;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    private int hashCode;
    public final byte[] hdrStaticInfo;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ColorInfo(int r3, int r4, int r5, byte[] r6) {
        this.colorSpace = r3;
        this.colorRange = r4;
        this.colorTransfer = r5;
        this.hdrStaticInfo = r6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (ColorInfo.class != r5.getClass()) goto L19;
        ColorInfo r6 = (ColorInfo) r5;
        if (this.colorSpace != r6.colorSpace) goto L19;
        if (this.colorRange != r6.colorRange) goto L19;
        if (this.colorTransfer != r6.colorTransfer) goto L19;
        if (Arrays.equals(this.hdrStaticInfo, r6.hdrStaticInfo) == false) goto L19;
        return true;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = ((((((this.colorSpace + 527) * 31) + this.colorRange) * 31) + this.colorTransfer) * 31) + Arrays.hashCode(this.hdrStaticInfo);
    L6:
        return this.hashCode;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("ColorInfo(");
        r3.append(this.colorSpace);
        r3.append(", ");
        r3.append(this.colorRange);
        r3.append(", ");
        r3.append(this.colorTransfer);
        r3.append(", ");
        if (this.hdrStaticInfo == null) goto L5;
        boolean r4 = true;
    L6:
        r3.append(r4);
        r3.append(")");
        return r3.toString();
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.colorSpace);
        r3.writeInt(this.colorRange);
        r3.writeInt(this.colorTransfer);
        if (this.hdrStaticInfo == null) goto L5;
        boolean r5 = true;
    L6:
        Util.writeBoolean(r3, r5);
        byte[] r6 = this.hdrStaticInfo;
        if (r6 == null) goto L10;
        r3.writeByteArray(r6);
        return;
    L10:
        return;
    L5:
        r5 = false;
        goto L6
    }

    ColorInfo(Parcel r3) {
        this.colorSpace = r3.readInt();
        this.colorRange = r3.readInt();
        this.colorTransfer = r3.readInt();
        if (Util.readBoolean(r3) == false) goto L5;
        byte[] r4 = r3.createByteArray();
    L6:
        this.hdrStaticInfo = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }
}

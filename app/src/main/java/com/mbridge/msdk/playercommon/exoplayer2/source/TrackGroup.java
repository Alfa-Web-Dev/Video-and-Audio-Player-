package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = null;
    private final Format[] formats;
    private int hashCode;
    public final int length;

    static {
        CREATOR = new AnonymousClass1();
    }

    public TrackGroup(Format... r3) {
        if (r3.length <= 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.formats = r3;
        this.length = r3.length;
        return;
    L5:
        r4 = false;
        goto L6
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
    L15:
        return false;
    L8:
        if (TrackGroup.class != r5.getClass()) goto L15;
        TrackGroup r6 = (TrackGroup) r5;
        if (this.length != r6.length) goto L15;
        if (Arrays.equals(this.formats, r6.formats) == false) goto L15;
        return true;
    }

    public Format getFormat(int r3) {
        return this.formats[r3];
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = Arrays.hashCode(this.formats) + 527;
    L6:
        return this.hashCode;
    }

    public int indexOf(Format r4) {
        int r3 = 0;
    L3:
        Format[] r5 = this.formats;
        if (r3 >= r5.length) goto L9;
        if (r4 == r5[r3]) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return r3;
    L9:
        return -1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.length);
        int r5 = 0;
    L4:
        if (r5 >= this.length) goto L6;
        r3.writeParcelable(this.formats[r5], 0);
        r5 = r5 + 1;
        goto L4
    }

    TrackGroup(Parcel r4) {
        int r3 = r4.readInt();
        this.length = r3;
        this.formats = new Format[r3];
        int r5 = 0;
    L4:
        if (r5 >= this.length) goto L6;
        this.formats[r5] = (Format) r4.readParcelable(Format.class.getClassLoader());
        r5 = r5 + 1;
        goto L4
    }
}

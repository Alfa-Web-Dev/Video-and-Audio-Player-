package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class TrackGroupArray implements Parcelable {
    public static final Parcelable.Creator<TrackGroupArray> CREATOR = null;
    public static final TrackGroupArray EMPTY = null;
    private int hashCode;
    public final int length;
    private final TrackGroup[] trackGroups;

    static {
        EMPTY = new TrackGroupArray(new TrackGroup[0]);
        CREATOR = new AnonymousClass1();
    }

    public TrackGroupArray(TrackGroup... r3) {
        this.trackGroups = r3;
        this.length = r3.length;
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
        if (TrackGroupArray.class != r5.getClass()) goto L15;
        TrackGroupArray r6 = (TrackGroupArray) r5;
        if (this.length != r6.length) goto L15;
        if (Arrays.equals(this.trackGroups, r6.trackGroups) == false) goto L15;
        return true;
    }

    public TrackGroup get(int r3) {
        return this.trackGroups[r3];
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = Arrays.hashCode(this.trackGroups);
    L6:
        return this.hashCode;
    }

    public int indexOf(TrackGroup r3) {
        int r4 = 0;
    L4:
        if (r4 >= this.length) goto L9;
        if (this.trackGroups[r4] == r3) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return -1;
    }

    public boolean isEmpty() {
        if (this.length != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.length);
        int r5 = 0;
    L4:
        if (r5 >= this.length) goto L6;
        r3.writeParcelable(this.trackGroups[r5], 0);
        r5 = r5 + 1;
        goto L4
    }

    TrackGroupArray(Parcel r4) {
        int r3 = r4.readInt();
        this.length = r3;
        this.trackGroups = new TrackGroup[r3];
        int r5 = 0;
    L4:
        if (r5 >= this.length) goto L6;
        this.trackGroups[r5] = (TrackGroup) r4.readParcelable(TrackGroup.class.getClassLoader());
        r5 = r5 + 1;
        goto L4
    }
}

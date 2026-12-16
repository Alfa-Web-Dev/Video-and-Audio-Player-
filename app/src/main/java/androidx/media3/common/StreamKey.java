package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = null;
    private static final String FIELD_GROUP_INDEX = null;
    private static final String FIELD_PERIOD_INDEX = null;
    private static final String FIELD_STREAM_INDEX = null;
    public final int groupIndex;
    public final int periodIndex;
    public final int streamIndex;

    static {
        CREATOR = new AnonymousClass1();
        FIELD_PERIOD_INDEX = Util.intToStringMaxRadix(0);
        FIELD_GROUP_INDEX = Util.intToStringMaxRadix(1);
        FIELD_STREAM_INDEX = Util.intToStringMaxRadix(2);
    }

    public StreamKey(int r3, int r4) {
        this(0, r3, r4);
    }

    public static StreamKey fromBundle(Bundle r5) {
        return new StreamKey(r5.getInt(FIELD_PERIOD_INDEX, 0), r5.getInt(FIELD_GROUP_INDEX, 0), r5.getInt(FIELD_STREAM_INDEX, 0));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(StreamKey r3) {
        return compareTo2(r3);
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
    L17:
        return false;
    L8:
        if (StreamKey.class != r5.getClass()) goto L17;
        StreamKey r6 = (StreamKey) r5;
        if (this.periodIndex != r6.periodIndex) goto L17;
        if (this.groupIndex != r6.groupIndex) goto L17;
        if (this.streamIndex != r6.streamIndex) goto L17;
        return true;
    }

    public int hashCode() {
        return (((this.periodIndex * 31) + this.groupIndex) * 31) + this.streamIndex;
    }

    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        int r4 = this.periodIndex;
        if (r4 == 0) goto L5;
        r3.putInt(FIELD_PERIOD_INDEX, r4);
    L5:
        int r5 = this.groupIndex;
        if (r5 == 0) goto L8;
        r3.putInt(FIELD_GROUP_INDEX, r5);
    L8:
        int r6 = this.streamIndex;
        if (r6 == 0) goto L11;
        r3.putInt(FIELD_STREAM_INDEX, r6);
    L11:
        return r3;
    }

    public String toString() {
        return this.periodIndex + "." + this.groupIndex + "." + this.streamIndex;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.periodIndex);
        r3.writeInt(this.groupIndex);
        r3.writeInt(this.streamIndex);
    }

    public StreamKey(int r3, int r4, int r5) {
        this.periodIndex = r3;
        this.groupIndex = r4;
        this.streamIndex = r5;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(StreamKey r3) {
        int r4 = this.periodIndex - r3.periodIndex;
        if (r4 != 0) goto L8;
        int r5 = this.groupIndex - r3.groupIndex;
        if (r5 == 0) goto L7;
        return r5;
    L7:
        return this.streamIndex - r3.streamIndex;
    L8:
        return r4;
    }

    StreamKey(Parcel r3) {
        this.periodIndex = r3.readInt();
        this.groupIndex = r3.readInt();
        this.streamIndex = r3.readInt();
    }
}

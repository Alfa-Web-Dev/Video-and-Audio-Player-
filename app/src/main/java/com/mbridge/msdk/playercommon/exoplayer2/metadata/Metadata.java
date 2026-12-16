package com.mbridge.msdk.playercommon.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = null;
    private final Entry[] entries;

    public interface Entry extends Parcelable {
    }

    static {
        CREATOR = new AnonymousClass1();
    }

    public Metadata(Entry... r3) {
        if (r3 != null) goto L5;
        r3 = new Entry[0];
    L5:
        this.entries = r3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (Metadata.class == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.entries, ((Metadata) r3).entries);
    }

    public Entry get(int r3) {
        return this.entries[r3];
    }

    public int hashCode() {
        return Arrays.hashCode(this.entries);
    }

    public int length() {
        return this.entries.length;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r5, int r6) {
        r5.writeInt(this.entries.length);
        Entry[] r7 = this.entries;
        int r3 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5.writeParcelable(r7[r4], 0);
        r4 = r4 + 1;
        goto L3
    }

    public Metadata(List<? extends Entry> r3) {
        if (r3 == null) goto L6;
        Entry[] r4 = new Entry[r3.size()];
        this.entries = r4;
        r3.toArray(r4);
        return;
    L6:
        this.entries = new Entry[0];
    }

    Metadata(Parcel r4) {
        this.entries = new Entry[r4.readInt()];
        int r3 = 0;
    L3:
        Entry[] r5 = this.entries;
        if (r3 >= r5.length) goto L6;
        r5[r3] = (Entry) r4.readParcelable(Entry.class.getClassLoader());
        r3 = r3 + 1;
        goto L3
    }
}

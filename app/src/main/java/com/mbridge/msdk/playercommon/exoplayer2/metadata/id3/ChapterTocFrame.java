package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = null;
    public static final String ID = "CTOC";
    public final String[] children;
    public final String elementId;
    public final boolean isOrdered;
    public final boolean isRoot;
    private final Id3Frame[] subFrames;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ChapterTocFrame(String r3, boolean r4, boolean r5, String[] r6, Id3Frame[] r7) {
        super("CTOC");
        this.elementId = r3;
        this.isRoot = r4;
        this.isOrdered = r5;
        this.children = r6;
        this.subFrames = r7;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (ChapterTocFrame.class != r5.getClass()) goto L21;
        ChapterTocFrame r6 = (ChapterTocFrame) r5;
        if (this.isRoot != r6.isRoot) goto L21;
        if (this.isOrdered != r6.isOrdered) goto L21;
        if (Util.areEqual(this.elementId, r6.elementId) == false) goto L21;
        if (Arrays.equals(this.children, r6.children) == false) goto L21;
        if (Arrays.equals(this.subFrames, r6.subFrames) == false) goto L21;
        return true;
    }

    public Id3Frame getSubFrame(int r3) {
        return this.subFrames[r3];
    }

    public int getSubFrameCount() {
        return this.subFrames.length;
    }

    public int hashCode() {
        int r3 = ((((this.isRoot ? 1 : 0) + 527) * 31) + (this.isOrdered ? 1 : 0)) * 31;
        String r4 = this.elementId;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r5, int r6) {
        r5.writeString(this.elementId);
        r5.writeByte(this.isRoot ? 1 : 0);
        r5.writeByte(this.isOrdered ? 1 : 0);
        r5.writeStringArray(this.children);
        r5.writeInt(this.subFrames.length);
        Id3Frame[] r7 = this.subFrames;
        int r3 = r7.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        r5.writeParcelable(r7[r4], 0);
        r4 = r4 + 1;
        goto L3
    }

    ChapterTocFrame(Parcel r5) {
        super("CTOC");
        this.elementId = r5.readString();
        int r3 = 0;
        boolean r4 = true;
        if (r5.readByte() == 0) goto L5;
        boolean r6 = true;
    L6:
        this.isRoot = r6;
        if (r5.readByte() != 0) goto L10;
        r4 = false;
    L10:
        this.isOrdered = r4;
        this.children = r5.createStringArray();
        int r7 = r5.readInt();
        this.subFrames = new Id3Frame[r7];
    L11:
        if (r3 >= r7) goto L13;
        this.subFrames[r3] = (Id3Frame) r5.readParcelable(Id3Frame.class.getClassLoader());
        r3 = r3 + 1;
        goto L11
    L13:
        return;
    L5:
        r6 = false;
        goto L6
    }
}

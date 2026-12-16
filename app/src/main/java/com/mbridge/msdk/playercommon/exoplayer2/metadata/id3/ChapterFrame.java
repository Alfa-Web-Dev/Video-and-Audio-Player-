package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = null;
    public static final String ID = "CHAP";
    public final String chapterId;
    public final long endOffset;
    public final int endTimeMs;
    public final long startOffset;
    public final int startTimeMs;
    private final Id3Frame[] subFrames;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ChapterFrame(String r3, int r4, int r5, long r6, long r7, Id3Frame[] r9) {
        super("CHAP");
        this.chapterId = r3;
        this.startTimeMs = r4;
        this.endTimeMs = r5;
        this.startOffset = r6;
        this.endOffset = r7;
        this.subFrames = r9;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L23:
        return false;
    L8:
        if (ChapterFrame.class != r7.getClass()) goto L23;
        ChapterFrame r8 = (ChapterFrame) r7;
        if (this.startTimeMs != r8.startTimeMs) goto L23;
        if (this.endTimeMs != r8.endTimeMs) goto L23;
        if (this.startOffset != r8.startOffset) goto L23;
        if (this.endOffset != r8.endOffset) goto L23;
        if (Util.areEqual(this.chapterId, r8.chapterId) == false) goto L23;
        if (Arrays.equals(this.subFrames, r8.subFrames) == false) goto L23;
        return true;
    }

    public Id3Frame getSubFrame(int r3) {
        return this.subFrames[r3];
    }

    public int getSubFrameCount() {
        return this.subFrames.length;
    }

    public int hashCode() {
        int r3 = (((((((this.startTimeMs + 527) * 31) + this.endTimeMs) * 31) + ((int) this.startOffset)) * 31) + ((int) this.endOffset)) * 31;
        String r4 = this.chapterId;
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
        r5.writeString(this.chapterId);
        r5.writeInt(this.startTimeMs);
        r5.writeInt(this.endTimeMs);
        r5.writeLong(this.startOffset);
        r5.writeLong(this.endOffset);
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

    ChapterFrame(Parcel r5) {
        super("CHAP");
        this.chapterId = r5.readString();
        this.startTimeMs = r5.readInt();
        this.endTimeMs = r5.readInt();
        this.startOffset = r5.readLong();
        this.endOffset = r5.readLong();
        int r3 = r5.readInt();
        this.subFrames = new Id3Frame[r3];
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.subFrames[r4] = (Id3Frame) r5.readParcelable(Id3Frame.class.getClassLoader());
        r4 = r4 + 1;
        goto L3
    }
}

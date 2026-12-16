package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = null;
    public final long playbackPositionUs;
    public final long ptsTime;

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ TimeSignalCommand(long r3, long r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    static TimeSignalCommand parseFromSection(ParsableByteArray r3, long r4, TimestampAdjuster r5) {
        long r6 = parseSpliceTime(r3, r4);
        return new TimeSignalCommand(r6, r5.adjustTsTimestamp(r6));
    }

    static long parseSpliceTime(ParsableByteArray r6, long r7) {
        long r3 = r6.readUnsignedByte();
        if ((128 & r3) != 0) goto L5;
        return -9223372036854775807L;
    L5:
        return 8589934591L & ((((r3 & 1) << 32) | r6.readUnsignedInt()) + r7);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.ptsTime);
        r3.writeLong(this.playbackPositionUs);
    }

    private TimeSignalCommand(long r3, long r4) {
        this.ptsTime = r3;
        this.playbackPositionUs = r4;
    }
}

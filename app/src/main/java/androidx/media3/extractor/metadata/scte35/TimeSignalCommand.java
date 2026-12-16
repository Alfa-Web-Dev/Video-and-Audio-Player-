package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TimeSignalCommand extends SpliceCommand {
    public final long playbackPositionUs;
    public final long ptsTime;

    private TimeSignalCommand(long r3, long r4) {
        this.ptsTime = r3;
        this.playbackPositionUs = r4;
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

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.ptsTime + ", playbackPositionUs= " + this.playbackPositionUs + " }";
    }
}

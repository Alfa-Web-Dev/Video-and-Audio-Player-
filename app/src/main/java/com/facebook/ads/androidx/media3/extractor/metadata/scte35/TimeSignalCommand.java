package com.facebook.ads.androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1084Mk;
import com.facebook.ads.redexgen.X.C1092Ms;
import com.facebook.ads.redexgen.X.C1439aO;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = null;
    public final long A00;
    public final long A01;

    static {
        CREATOR = new C1439aO();
    }

    public TimeSignalCommand(long r3, long r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public /* synthetic */ TimeSignalCommand(long r3, long r4, C1439aO r5) {
        this(r3, r4);
    }

    public static long A00(C1084Mk r10, long r11) {
        long r8 = r10.A0I();
        if ((128 & r8) == 0) goto L6;
        long ptsTime = 1 & r8;
        long firstByte = r10.A0Q();
        return (((ptsTime << 32) | firstByte) + r11) & 8589934591L;
    L6:
        return -9223372036854775807L;
    }

    public static TimeSignalCommand A01(C1084Mk r3, long r4, C1092Ms r5) {
        long r6 = A00(r3, r4);
        return new TimeSignalCommand(r6, r5.A06(r6));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.A01);
        r3.writeLong(this.A00);
    }
}

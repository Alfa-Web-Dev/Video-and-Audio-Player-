package com.mbridge.msdk.playercommon.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = null;
    public final byte[] commandBytes;
    public final long identifier;
    public final long ptsAdjustment;

    static {
        CREATOR = new AnonymousClass1();
    }

    /* synthetic */ PrivateCommand(Parcel r3, AnonymousClass1 r4) {
        this(r3);
    }

    static PrivateCommand parseFromSection(ParsableByteArray r6, int r7, long r8) {
        long r3 = r6.readUnsignedInt();
        int r9 = r7 - 4;
        byte[] r4 = new byte[r9];
        r6.readBytes(r4, 0, r9);
        return new PrivateCommand(r3, r4, r8);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.ptsAdjustment);
        r3.writeLong(this.identifier);
        r3.writeInt(this.commandBytes.length);
        r3.writeByteArray(this.commandBytes);
    }

    private PrivateCommand(long r3, byte[] r4, long r5) {
        this.ptsAdjustment = r5;
        this.identifier = r3;
        this.commandBytes = r4;
    }

    private PrivateCommand(Parcel r3) {
        this.ptsAdjustment = r3.readLong();
        this.identifier = r3.readLong();
        byte[] r4 = new byte[r3.readInt()];
        this.commandBytes = r4;
        r3.readByteArray(r4);
    }
}

package com.facebook.ads.androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1084Mk;
import com.facebook.ads.redexgen.X.C1432aH;
import com.facebook.ads.redexgen.X.N1;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = null;
    public final long A00;
    public final long A01;
    public final byte[] A02;

    static {
        CREATOR = new C1432aH();
    }

    public PrivateCommand(long r3, byte[] r4, long r5) {
        this.A01 = r5;
        this.A00 = r3;
        this.A02 = r4;
    }

    public PrivateCommand(Parcel r3) {
        this.A01 = r3.readLong();
        this.A00 = r3.readLong();
        this.A02 = (byte[]) N1.A0f(r3.createByteArray());
    }

    public /* synthetic */ PrivateCommand(Parcel r3, C1432aH r4) {
        this(r3);
    }

    public static PrivateCommand A00(C1084Mk r5, int r6, long r7) {
        long r3 = r5.A0Q();
        byte[] r4 = new byte[r6 - 4];
        r5.A0k(r4, 0, r4.length);
        return new PrivateCommand(r3, r4, r7);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.A01);
        r3.writeLong(this.A00);
        r3.writeByteArray(this.A02);
    }
}

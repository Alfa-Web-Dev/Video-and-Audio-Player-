package com.facebook.ads.androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1084Mk;
import com.facebook.ads.redexgen.X.C1436aL;
import com.facebook.ads.redexgen.X.C1438aN;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = null;
    public final List<C1438aN> A00;

    static {
        CREATOR = new C1436aL();
    }

    public SpliceScheduleCommand(Parcel r5) {
        int r3 = r5.readInt();
        ArrayList r4 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4.add(C1438aN.A01(r5));
        r6 = r6 + 1;
        goto L3
    L5:
        this.A00 = Collections.unmodifiableList(r4);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel r3, C1436aL r4) {
        this(r3);
    }

    public SpliceScheduleCommand(List<C1438aN> r3) {
        this.A00 = Collections.unmodifiableList(r3);
    }

    public static SpliceScheduleCommand A00(C1084Mk r4) {
        int r3 = r4.A0I();
        ArrayList r5 = new ArrayList(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L6;
        r5.add(C1438aN.A03(r4));
        r6 = r6 + 1;
        goto L3
    L6:
        return new SpliceScheduleCommand(r5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r3 = this.A00.size();
        r4.writeInt(r3);
        int i3 = 0;
    L3:
        if (i3 >= r3) goto L5;
        C1438aN.A05(this.A00.get(i3), r4);
        i3 = i3 + 1;
        goto L3
    }
}

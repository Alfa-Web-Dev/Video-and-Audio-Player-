package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.emsg.EventMessage;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1401Zl implements Parcelable.Creator<EventMessage> {
    public C1401Zl() {
    }

    private final EventMessage A00(Parcel r3) {
        return new EventMessage(r3);
    }

    private final EventMessage[] A01(int r3) {
        return new EventMessage[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ EventMessage createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ EventMessage[] newArray(int r3) {
        return A01(r3);
    }
}

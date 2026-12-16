package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbp extends zzl implements zzbq {
    public zzbp() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzl
    protected final boolean N(int r3, Parcel r4, Parcel r5, int r6) {
        switch(r3) {
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L6;
            case 13: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        Bundle r7 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        zze(r7);
        return true;
    L6:
        Bundle r8 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        s(r8);
        return true;
    L7:
        Bundle r9 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        D(r9);
        return true;
    L8:
        Bundle r10 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        zzm(r10);
        return true;
    L9:
        Bundle r11 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        a(r11);
        return true;
    L10:
        Bundle r12 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        zzf(r12);
        return true;
    L11:
        ArrayList r13 = r4.createTypedArrayList(Bundle.CREATOR);
        zzm.b(r4);
        x(r13);
        return true;
    L12:
        Bundle r14 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        z(r14);
        return true;
    L13:
        int r15 = r4.readInt();
        Bundle r16 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        E(r15, r16);
        return true;
    L14:
        int r17 = r4.readInt();
        Bundle r18 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        zzb(r17, r18);
        return true;
    L15:
        int r19 = r4.readInt();
        Bundle r20 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        y(r19, r20);
        return true;
    L16:
        int r21 = r4.readInt();
        Bundle r22 = (Bundle) zzm.a(r4, Bundle.CREATOR);
        zzm.b(r4);
        C(r21, r22);
        return true;
    }
}

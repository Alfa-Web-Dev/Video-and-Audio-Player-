package com.google.android.play.core.appupdate.internal;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzg extends zzb implements zzh {
    public zzg() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // com.google.android.play.core.appupdate.internal.zzb
    protected final boolean N(int r3, Parcel r4, Parcel r5, int r6) {
        if (r3 != 2) goto L5;
        Bundle r7 = (Bundle) zzc.a(r4, Bundle.CREATOR);
        zzc.b(r4);
        a(r7);
        return true;
    L5:
        if (r3 == 3) goto L8;
        return false;
    L8:
        Bundle r8 = (Bundle) zzc.a(r4, Bundle.CREATOR);
        zzc.b(r4);
        zzb(r8);
        return true;
    }
}

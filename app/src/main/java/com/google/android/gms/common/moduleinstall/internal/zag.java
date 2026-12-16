package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zag extends com.google.android.gms.internal.base.zab implements zah {
    public zag() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // com.google.android.gms.internal.base.zab
    protected final boolean zaa(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        ModuleInstallStatusUpdate r7 = (ModuleInstallStatusUpdate) com.google.android.gms.internal.base.zac.zaa(r4, ModuleInstallStatusUpdate.CREATOR);
        com.google.android.gms.internal.base.zac.zad(r4);
        zab(r7);
        return true;
    L6:
        return false;
    }
}

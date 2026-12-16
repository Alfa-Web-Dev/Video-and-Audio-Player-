package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zab implements Comparator {
    static final /* synthetic */ zab zaa = null;

    static {
        zaa = new zab();
    }

    private /* synthetic */ zab() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r3, Object r4) {
        Feature r5 = (Feature) r4;
        Feature r6 = (Feature) r3;
        Parcelable.Creator<ApiFeatureRequest> r7 = ApiFeatureRequest.CREATOR;
        if (r6.getName().equals(r5.getName()) == true) goto L7;
        return r6.getName().compareTo(r5.getName());
    L7:
        return Long.compare(r6.getVersion(), r5.getVersion());
    }
}

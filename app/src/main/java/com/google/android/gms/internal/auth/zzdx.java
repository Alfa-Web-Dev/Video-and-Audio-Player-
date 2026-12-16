package com.google.android.gms.internal.auth;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzdx implements Comparator {
    zzdx() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r5, Object r6) {
        zzef r7 = (zzef) r5;
        zzef r8 = (zzef) r6;
        zzdw r3 = new zzdw(r7);
        zzdw r4 = new zzdw(r8);
    L4:
        if (r3.hasNext() == false) goto L11;
        if (r4.hasNext() == false) goto L11;
        int r9 = Integer.valueOf(r3.zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED).compareTo(Integer.valueOf(r4.zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        if (r9 == 0) goto L4;
        return r9;
    L11:
        return Integer.valueOf(r7.zzd()).compareTo(Integer.valueOf(r8.zzd()));
    }
}

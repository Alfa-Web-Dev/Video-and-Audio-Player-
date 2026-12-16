package com.google.android.gms.internal.cast;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzre implements Comparator {
    zzre() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r5, Object r6) {
        zzrm r7 = (zzrm) r5;
        zzrm r8 = (zzrm) r6;
        zzrd r3 = new zzrd(r7);
        zzrd r4 = new zzrd(r8);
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

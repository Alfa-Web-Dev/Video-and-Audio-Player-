package com.google.android.gms.common.api.internal;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zacu {
    public static final Status zaa = null;

    @VisibleForTesting
    final Set zab;
    private final zact zac;

    static {
        zaa = new Status(8, "The connection to Google Play services was lost");
    }

    public zacu() {
        this.zab = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.zac = new zact(this);
    }

    final void zaa(BasePendingResult r3) {
        this.zab.add(r3);
        r3.zan(this.zac);
    }

    public final void zab() {
        Set r3 = this.zab;
        int r4 = 0;
        BasePendingResult[] r5 = (BasePendingResult[]) r3.toArray(new BasePendingResult[0]);
        int r6 = r5.length;
    L3:
        if (r4 >= r6) goto L8;
        BasePendingResult r7 = r5[r4];
        r7.zan(null);
        if (r7.zaj() == false) goto L7;
        r3.remove(r7);
    L7:
        r4 = r4 + 1;
        goto L3
    }
}

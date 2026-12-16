package com.google.android.gms.auth.api.accounttransfer;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr implements Api.ApiOptions.Optional {
    public static final zzr zza = null;
    private final Bundle zzb;

    static {
        Bundle r3 = new Bundle();
        if (r3.containsKey("accountTypes") == true) goto L5;
        r3.putStringArrayList("accountTypes", new ArrayList(0));
    L5:
        zza = new zzr(r3, null);
    }

    /* synthetic */ zzr(Bundle r3, zzq r4) {
        this.zzb = r3;
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof zzr) == true) goto L8;
        return false;
    L8:
        Bundle r3 = zza();
        Bundle r8 = ((zzr) r7).zza();
        if (r3.size() == r8.size()) goto L11;
        return false;
    L11:
        Iterator<String> r4 = r3.keySet().iterator();
    L13:
        if (r4.hasNext() == false) goto L20;
        String r5 = r4.next();
        if (r8.containsKey(r5) == false) goto L16;
        if (Objects.equal(r3.get(r5), r8.get(r5)) == true) goto L13;
        return false;
    L16:
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        Bundle r3 = zza();
        int r4 = r3.size();
        ArrayList r5 = new ArrayList(r4 + r4);
        ArrayList r6 = new ArrayList(r3.keySet());
        Collections.sort(r6);
        int r7 = r6.size();
        int r8 = 0;
    L3:
        if (r8 >= r7) goto L6;
        String r9 = (String) r6.get(r8);
        r5.add(r9);
        r5.add(r3.get(r9));
        r8 = r8 + 1;
        goto L3
    L6:
        return Objects.hashCode(new Object[]{r5});
    }

    public final Bundle zza() {
        return new Bundle(this.zzb);
    }
}

package com.google.android.gms.auth.api.signin.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class HashAccumulator {
    private int zaa;

    public HashAccumulator() {
        this.zaa = 1;
    }

    @NonNull
    @KeepForSdk
    public HashAccumulator addObject(@Nullable Object r3) {
        int r4 = this.zaa * 31;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        this.zaa = r4 + r5;
        return this;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @KeepForSdk
    public int hash() {
        return this.zaa;
    }

    @NonNull
    public final HashAccumulator zaa(boolean r3) {
        this.zaa = (this.zaa * 31) + (r3 ? 1 : 0);
        return this;
    }
}

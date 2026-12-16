package com.google.android.gms.auth.api.identity;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zbb {
    private String zba;

    private zbb() {
    }

    public static final zbb zbc(zbc r3) {
        String r4 = r3.zbb();
        zbb r5 = new zbb();
        if (r4 == null) goto L5;
        r5.zba = Preconditions.checkNotEmpty(r4);
    L5:
        return r5;
    }

    public final zbb zba(@NonNull String r3) {
        this.zba = Preconditions.checkNotEmpty(r3);
        return this;
    }

    public final zbc zbb() {
        return new zbc(this.zba);
    }

    /* synthetic */ zbb(zba r3) {
    }
}

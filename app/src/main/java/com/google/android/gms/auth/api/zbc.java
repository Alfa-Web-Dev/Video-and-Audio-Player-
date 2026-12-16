package com.google.android.gms.auth.api;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zbc {
    protected Boolean zba;

    @Nullable
    protected String zbb;

    public zbc() {
        this.zba = Boolean.FALSE;
    }

    @ShowFirstParty
    public final zbc zba(String r3) {
        this.zbb = r3;
        return this;
    }

    @ShowFirstParty
    public zbc(zbd r3) {
        this.zba = Boolean.FALSE;
        zbd.zbb(r3);
        this.zba = Boolean.valueOf(zbd.zbd(r3));
        this.zbb = zbd.zbc(r3);
    }
}

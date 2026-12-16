package com.google.android.gms.auth.api;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zbd implements Api.ApiOptions.Optional {
    public static final zbd zba = null;
    private final String zbb;
    private final boolean zbc;

    @Nullable
    private final String zbd;

    static {
        zba = new zbd(new zbc());
    }

    public zbd(zbc r3) {
        this.zbb = null;
        this.zbc = r3.zba.booleanValue();
        this.zbd = r3.zbb;
    }

    static /* bridge */ /* synthetic */ String zbb(zbd r3) {
        String r4 = r3.zbb;
        return null;
    }

    static /* bridge */ /* synthetic */ String zbc(zbd r3) {
        return r3.zbd;
    }

    static /* bridge */ /* synthetic */ boolean zbd(zbd r3) {
        return r3.zbc;
    }

    public final boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zbd) == true) goto L8;
        return false;
    L8:
        zbd r6 = (zbd) r5;
        if (Objects.equal(null, null) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.zbc != r6.zbc) goto L15;
        if (Objects.equal(this.zbd, r6.zbd) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{null, Boolean.valueOf(this.zbc), this.zbd});
    }

    public final Bundle zba() {
        Bundle r3 = new Bundle();
        r3.putString("consumer_package", null);
        r3.putBoolean("force_save_dialog", this.zbc);
        r3.putString("log_session_id", this.zbd);
        return r3;
    }
}

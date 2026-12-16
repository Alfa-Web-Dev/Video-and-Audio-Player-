package com.google.android.gms.auth.api.identity;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zbc implements Api.ApiOptions.Optional {
    private final String zba;

    public zbc(String r3) {
        this.zba = r3;
    }

    public final boolean equals(@Nullable Object r3) {
        return r3 instanceof zbc;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{zbc.class});
    }

    public final Bundle zba() {
        Bundle r3 = new Bundle();
        r3.putString("session_id", this.zba);
        return r3;
    }

    public final String zbb() {
        return this.zba;
    }
}

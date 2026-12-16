package com.google.android.gms.common.internal.service;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes3.dex */
public final class Common {

    @NonNull
    @KeepForSdk
    public static final Api<Api.ApiOptions.NoOptions> API = null;

    @NonNull
    @KeepForSdk
    public static final Api.ClientKey<zai> CLIENT_KEY = null;
    public static final zaf zaa = null;
    private static final Api.AbstractClientBuilder zab = null;

    static {
        Api.ClientKey<zai> r3 = new Api.ClientKey();
        CLIENT_KEY = r3;
        zac r4 = new zac();
        zab = r4;
        API = new Api("Common.API", r4, r3);
        zaa = new zaf();
    }

    public Common() {
    }
}

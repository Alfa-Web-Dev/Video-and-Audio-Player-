package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.common.R;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class StringResourceValueReader {
    private final Resources zza;
    private final String zzb;

    public StringResourceValueReader(@NonNull Context r3) {
        Preconditions.checkNotNull(r3);
        Resources r4 = r3.getResources();
        this.zza = r4;
        this.zzb = r4.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    @Nullable
    @KeepForSdk
    public String getString(@NonNull String r4) {
        String r3 = this.zzb;
        Resources r5 = this.zza;
        int r6 = r5.getIdentifier(r4, TypedValues.Custom.S_STRING, r3);
        if (r6 != 0) goto L7;
        return null;
    L7:
        return r5.getString(r6);
    }
}

package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.gms.common.R;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhu {
    public static String zza(Context r3) {
        return r3.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    L5:
        return r3.getPackageName();
    }

    @Nullable
    public static final String zzb(String r3, Resources r4, String r5) {
        int r6 = r4.getIdentifier(AndroidGoogleAppIdDataSource.GOOGLE_APP_ID_RESOURCE_NAME, TypedValues.Custom.S_STRING, r5);
        if (r6 != 0) goto L8;
        return null;
    L8:
        return r4.getString(r6);
    L7:
        return null;
    }

    @Nullable
    public static final Boolean zzc(String r3, Resources r4, String r5) {
        int r6 = r4.getIdentifier("google_analytics_force_disable_updates", "bool", r5);
        if (r6 != 0) goto L8;
        return null;
    L8:
        return Boolean.valueOf(r4.getBoolean(r6));
    L7:
        return null;
    }
}

package com.google.android.gms.cast;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.cast.internal.CastUtils;
import java.util.Collection;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class CastMediaControlIntent {

    @NonNull
    public static final String ACTION_SYNC_STATUS = "com.google.android.gms.cast.ACTION_SYNC_STATUS";

    @NonNull
    public static final String DEFAULT_MEDIA_RECEIVER_APPLICATION_ID = "CC1AD845";
    public static final int ERROR_CODE_REQUEST_FAILED = 1;
    public static final int ERROR_CODE_SESSION_START_FAILED = 2;
    public static final int ERROR_CODE_TEMPORARILY_DISCONNECTED = 3;

    @NonNull
    public static final String EXTRA_CAST_APPLICATION_ID = "com.google.android.gms.cast.EXTRA_CAST_APPLICATION_ID";

    @NonNull
    public static final String EXTRA_CAST_LANGUAGE_CODE = "com.google.android.gms.cast.EXTRA_CAST_LANGUAGE_CODE";

    @NonNull
    public static final String EXTRA_CAST_RELAUNCH_APPLICATION = "com.google.android.gms.cast.EXTRA_CAST_RELAUNCH_APPLICATION";

    @NonNull
    public static final String EXTRA_CAST_STOP_APPLICATION_WHEN_SESSION_ENDS = "com.google.android.gms.cast.EXTRA_CAST_STOP_APPLICATION_WHEN_SESSION_ENDS";

    @NonNull
    public static final String EXTRA_CUSTOM_DATA = "com.google.android.gms.cast.EXTRA_CUSTOM_DATA";

    @NonNull
    public static final String EXTRA_DEBUG_LOGGING_ENABLED = "com.google.android.gms.cast.EXTRA_DEBUG_LOGGING_ENABLED";

    @NonNull
    public static final String EXTRA_ERROR_CODE = "com.google.android.gms.cast.EXTRA_ERROR_CODE";

    private CastMediaControlIntent() {
    }

    @NonNull
    public static String categoryForCast(@NonNull String r3) throws IllegalArgumentException {
        if (r3 == null) goto L6;
        zzu r4 = new zzu(null);
        zzu.zza(r4, r3);
        return zzw.zza(zzu.zzd(r4));
    L6:
        throw new IllegalArgumentException("applicationId cannot be null");
    }

    @NonNull
    public static String categoryForRemotePlayback() {
        zzu r3 = new zzu(null);
        zzu.zzb(r3, "com.google.android.gms.cast.CATEGORY_CAST_REMOTE_PLAYBACK");
        return zzw.zza(zzu.zzd(r3));
    }

    @NonNull
    public static String languageTagForLocale(@NonNull Locale r3) {
        return CastUtils.zzb(r3);
    }

    @NonNull
    public static String categoryForRemotePlayback(@NonNull String r3) throws IllegalArgumentException {
        if (TextUtils.isEmpty(r3) == true) goto L7;
        zzu r4 = new zzu(null);
        zzu.zzb(r4, "com.google.android.gms.cast.CATEGORY_CAST_REMOTE_PLAYBACK");
        zzu.zza(r4, r3);
        return zzw.zza(zzu.zzd(r4));
    L7:
        throw new IllegalArgumentException("applicationId cannot be null or empty");
    }

    @NonNull
    public static String categoryForCast(@NonNull String r3, @NonNull Collection<String> r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        zzu r5 = new zzu(null);
        zzu.zza(r5, r3);
        zzu.zzc(r5, r4);
        return zzw.zza(zzu.zzd(r5));
    L7:
        throw new IllegalArgumentException("namespaces cannot be null");
    L9:
        throw new IllegalArgumentException("applicationId cannot be null");
    }

    @NonNull
    public static String categoryForCast(@NonNull Collection<String> r3) throws IllegalArgumentException {
        if (r3 == null) goto L6;
        zzu r4 = new zzu(null);
        zzu.zzc(r4, r3);
        return zzw.zza(zzu.zzd(r4));
    L6:
        throw new IllegalArgumentException("namespaces cannot be null");
    }
}

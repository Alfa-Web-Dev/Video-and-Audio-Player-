package com.google.android.gms.common.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class GmsLogger {
    private final String zza;

    @Nullable
    private final String zzb;

    @KeepForSdk
    public GmsLogger(@NonNull String r3) {
        this(r3, null);
    }

    private final String zza(String r3) {
        String r4 = this.zzb;
        if (r4 != null) goto L6;
        return r3;
    L6:
        return r4.concat(r3);
    }

    private final String zzb(String r3, Object... r4) {
        String r5 = this.zzb;
        String r6 = String.format(r3, r4);
        if (r5 != null) goto L6;
        return r6;
    L6:
        return r5.concat(r6);
    }

    @KeepForSdk
    public boolean canLog(int r3) {
        return Log.isLoggable(this.zza, r3);
    }

    @KeepForSdk
    public boolean canLogPii() {
        return false;
    }

    @KeepForSdk
    public void d(@NonNull String r3, @NonNull String r4) {
        if (canLog(3) == false) goto L6;
        Log.d(r3, zza(r4));
        return;
    }

    @KeepForSdk
    public void e(@NonNull String r3, @NonNull String r4) {
        if (canLog(6) == false) goto L6;
        Log.e(r3, zza(r4));
        return;
    }

    @KeepForSdk
    public void efmt(@NonNull String r3, @NonNull String r4, @NonNull Object... r5) {
        if (canLog(6) == false) goto L6;
        Log.e(r3, zzb(r4, r5));
        return;
    }

    @KeepForSdk
    public void i(@NonNull String r3, @NonNull String r4) {
        if (canLog(4) == false) goto L6;
        Log.i(r3, zza(r4));
        return;
    }

    @KeepForSdk
    public void pii(@NonNull String r3, @NonNull String r4) {
    }

    @KeepForSdk
    public void v(@NonNull String r3, @NonNull String r4) {
        if (canLog(2) == false) goto L6;
        Log.v(r3, zza(r4));
        return;
    }

    @KeepForSdk
    public void w(@NonNull String r3, @NonNull String r4) {
        if (canLog(5) == false) goto L6;
        Log.w(r3, zza(r4));
        return;
    }

    @KeepForSdk
    public void wfmt(@NonNull String r3, @NonNull String r4, @NonNull Object... r5) {
        if (canLog(5) == false) goto L6;
        Log.w(this.zza, zzb(r4, r5));
        return;
    }

    @KeepForSdk
    public void wtf(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
        if (canLog(7) == false) goto L6;
        Log.e(r3, zza(r4), r5);
        Log.wtf(r3, zza(r4), r5);
        return;
    }

    @KeepForSdk
    public GmsLogger(@NonNull String r4, @Nullable String r5) {
        Preconditions.checkNotNull(r4, "log tag cannot be null");
        Object[] r3 = {r4, 23};
        if (r4.length() > 23) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.checkArgument(r6, "tag \"%s\" is longer than the %d character maximum", r3);
        this.zza = r4;
        if (r5 != null) goto L9;
    L10:
        r5 = null;
    L11:
        this.zzb = r5;
        return;
    L9:
        if (r5.length() > 0) goto L11;
    L5:
        r6 = false;
        goto L6
    }

    @KeepForSdk
    public void pii(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
    }

    @KeepForSdk
    public void d(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
        if (canLog(3) == false) goto L6;
        Log.d(r3, zza(r4), r5);
        return;
    }

    @KeepForSdk
    public void e(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
        if (canLog(6) == false) goto L6;
        Log.e(r3, zza(r4), r5);
        return;
    }

    @KeepForSdk
    public void i(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
        if (canLog(4) == false) goto L6;
        Log.i(r3, zza(r4), r5);
        return;
    }

    @KeepForSdk
    public void v(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
        if (canLog(2) == false) goto L6;
        Log.v(r3, zza(r4), r5);
        return;
    }

    @KeepForSdk
    public void w(@NonNull String r3, @NonNull String r4, @NonNull Throwable r5) {
        if (canLog(5) == false) goto L6;
        Log.w(r3, zza(r4), r5);
        return;
    }
}

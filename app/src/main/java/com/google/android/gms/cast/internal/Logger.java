package com.google.android.gms.cast.internal;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class Logger {

    @NonNull
    protected final String zza;
    private final boolean zzb;
    private boolean zzc;
    private final String zzd;

    @KeepForSdk
    public Logger(@NonNull String r3) {
        this(r3, null);
    }

    @KeepForSdk
    public void d(@NonNull String r3, @NonNull Object... r4) {
        if (zzc() == true) goto L5;
        return;
    L5:
        Log.d(this.zza, zza(r3, r4));
    }

    @KeepForSdk
    public void e(@NonNull String r3, @NonNull Object... r4) {
        Log.e(this.zza, zza(r3, r4));
    }

    @KeepForSdk
    public void i(@NonNull String r3, @NonNull Object... r4) {
        Log.i(this.zza, zza(r3, r4));
    }

    @KeepForSdk
    public void v(@NonNull String r3, @NonNull Object... r4) {
    }

    @KeepForSdk
    public void w(@NonNull String r3, @NonNull Object... r4) {
        Log.w(this.zza, zza(r3, r4));
    }

    @NonNull
    protected final String zza(@NonNull String r3, @NonNull Object... r4) {
        if (r4.length == 0) goto L6;
        r3 = String.format(Locale.ROOT, r3, r4);
    L6:
        if (TextUtils.isEmpty(this.zzd) == false) goto L8;
        return r3;
    L8:
        return String.valueOf(this.zzd).concat(String.valueOf(r3));
    }

    public final void zzb(boolean r3) {
        this.zzc = true;
    }

    public final boolean zzc() {
        if (Build.TYPE.equals("user") == false) goto L5;
        return false;
    L5:
        if (this.zzc == false) goto L7;
        return true;
    L7:
        if (this.zzb == true) goto L9;
        return false;
    L9:
        if (Log.isLoggable(this.zza, 3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    protected Logger(@NonNull String r3, @NonNull String r4) {
        Preconditions.checkNotEmpty(r3, "The log tag cannot be null or empty.");
        this.zza = r3;
        if (r3.length() > 23) goto L5;
        boolean r5 = true;
    L6:
        this.zzb = r5;
        this.zzc = false;
        String r6 = null;
        if (TextUtils.isEmpty(null) == true) goto L10;
        r6 = String.format("[%s] ", new Object[]{null});
    L10:
        this.zzd = r6;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @KeepForSdk
    public void e(@NonNull Throwable r3, @NonNull String r4, @NonNull Object... r5) {
        Log.e(this.zza, zza(r4, r5), r3);
    }

    @KeepForSdk
    public void i(@NonNull Throwable r3, @NonNull String r4, @NonNull Object... r5) {
        Log.i(this.zza, zza(r4, r5), r3);
    }

    @KeepForSdk
    public void w(@NonNull Throwable r3, @NonNull String r4, @NonNull Object... r5) {
        Log.w(this.zza, zza(r4, r5), r3);
    }

    @KeepForSdk
    public void d(@NonNull Throwable r3, @NonNull String r4, @NonNull Object... r5) {
        if (zzc() == true) goto L5;
        return;
    L5:
        Log.d(this.zza, zza(r4, r5), r3);
    }
}

package com.google.android.gms.common.logging;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class Logger {
    private final String zza;
    private final String zzb;
    private final GmsLogger zzc;
    private final int zzd;

    @KeepForSdk
    public Logger(@NonNull String r7, @NonNull String... r8) {
        int r3 = r8.length;
        if (r3 != 0) goto L5;
        String r9 = "";
    L12:
        this.zzb = r9;
        this.zza = r7;
        this.zzc = new GmsLogger(r7);
        int r10 = 2;
    L14:
        if (r10 > 7) goto L18;
        if (Log.isLoggable(this.zza, r10) == true) goto L18;
        r10 = r10 + 1;
    L18:
        this.zzd = r10;
        return;
    L5:
        StringBuilder r4 = new StringBuilder();
        r4.append('[');
        int r5 = 0;
    L6:
        if (r5 >= r3) goto L11;
        String r6 = r8[r5];
        if (r4.length() <= 1) goto L10;
        r4.append(",");
    L10:
        r4.append(r6);
        r5 = r5 + 1;
        goto L6
    L11:
        r4.append("] ");
        r9 = r4.toString();
        goto L12
    }

    @KeepForSdk
    public void d(@NonNull String r3, @NonNull Object... r4) {
        if (isLoggable(3) == false) goto L6;
        Log.d(this.zza, format(r3, r4));
        return;
    }

    @KeepForSdk
    public void e(@NonNull String r3, @NonNull Throwable r4, @NonNull Object... r5) {
        Log.e(this.zza, format(r3, r5), r4);
    }

    @NonNull
    @KeepForSdk
    protected String format(@NonNull String r3, @NonNull Object... r4) {
        if (r4 == null) goto L7;
        if (r4.length <= 0) goto L7;
        r3 = String.format(Locale.US, r3, r4);
    L7:
        return this.zzb.concat(r3);
    }

    @NonNull
    @KeepForSdk
    public String getTag() {
        return this.zza;
    }

    @KeepForSdk
    public void i(@NonNull String r3, @NonNull Object... r4) {
        Log.i(this.zza, format(r3, r4));
    }

    @KeepForSdk
    public boolean isLoggable(int r3) {
        if (this.zzd > r3) goto L6;
        return true;
    L6:
        return false;
    }

    @KeepForSdk
    public void v(@NonNull String r3, @NonNull Throwable r4, @NonNull Object... r5) {
        if (isLoggable(2) == false) goto L6;
        Log.v(this.zza, format(r3, r5), r4);
        return;
    }

    @KeepForSdk
    public void w(@NonNull String r3, @NonNull Object... r4) {
        Log.w(this.zza, format(r3, r4));
    }

    @KeepForSdk
    public void wtf(@NonNull String r3, @NonNull Throwable r4, @NonNull Object... r5) {
        Log.wtf(this.zza, format(r3, r5), r4);
    }

    @KeepForSdk
    public void e(@NonNull String r3, @NonNull Object... r4) {
        Log.e(this.zza, format(r3, r4));
    }

    @KeepForSdk
    public void wtf(@NonNull Throwable r3) {
        Log.wtf(this.zza, r3);
    }

    @KeepForSdk
    public void v(@NonNull String r3, @NonNull Object... r4) {
        if (isLoggable(2) == false) goto L6;
        Log.v(this.zza, format(r3, r4));
        return;
    }
}

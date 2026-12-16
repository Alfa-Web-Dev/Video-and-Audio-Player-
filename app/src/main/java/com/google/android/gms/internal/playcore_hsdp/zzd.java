package com.google.android.gms.internal.playcore_hsdp;

import android.os.Process;
import android.util.Log;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {
    private final String zza;

    public zzd(String r4) {
        this.zza = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat("PhoneskyVerificationUtils");
    }

    public final int zza(String r3, @Nullable Object... r4) {
        if (Log.isLoggable("PlayCore", 5) == true) goto L5;
        return 0;
    L5:
        return Log.w("PlayCore", this.zza + " : " + r3);
    }
}

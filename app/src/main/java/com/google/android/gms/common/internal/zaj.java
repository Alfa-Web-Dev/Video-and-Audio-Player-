package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zaj implements DialogInterface.OnClickListener {
    public zaj() {
    }

    public static zaj zab(Activity r3, @Nullable Intent r4, int r5) {
        return new zag(r4, r3, r5);
    }

    public static zaj zac(@NonNull Fragment r3, @Nullable Intent r4, int r5) {
        return new zah(r4, r3, r5);
    }

    public static zaj zad(@NonNull LifecycleFragment r3, @Nullable Intent r4, int r5) {
        return new zai(r4, r3, 2);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r5, int r6) {
        zaa();     // Catch: Throwable -> L4 ActivityNotFoundException -> L6
    L11:
        r5.dismiss();
        return;
    L6:
        e = move-exception;
        String r3 = "Failed to start resolution intent.";
        if (true != Build.FINGERPRINT.contains("generic")) goto L10;
        r3 = "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
    L10:
        Log.e("DialogRedirect", r3, e);     // Catch: Throwable -> L4
    L4:
        th = move-exception;
        r5.dismiss();
        throw th;
    }

    protected abstract void zaa();
}

package com.google.android.gms.common.api.internal;

import ads_mobile_sdk.dh4;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zap extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean zaa;
    protected final AtomicReference zab;
    protected final GoogleApiAvailability zac;
    private final Handler zad;

    @VisibleForTesting
    zap(LifecycleFragment r3, GoogleApiAvailability r4) {
        super(r3);
        this.zab = new AtomicReference(null);
        this.zad = new com.google.android.gms.internal.base.zao(Looper.getMainLooper());
        this.zac = r4;
    }

    private final void zaa() {
        this.zab.set(null);
        zae();
    }

    private final void zab(ConnectionResult r3, int r4) {
        this.zab.set(null);
        zad(r3, r4);
    }

    private static final int zac(@Nullable zam r3) {
        if (r3 != null) goto L6;
        return -1;
    L6:
        return r3.zaa();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int r3, int r4, @Nullable Intent r5) {
        zam r6 = (zam) this.zab.get();
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L27;
        int r7 = this.zac.isGooglePlayServicesAvailable(getActivity());
        if (r7 != 0) goto L11;
        zaa();
        return;
    L11:
        if (r6 != null) goto L13;
        return;
    L13:
        if (r6.zab().getErrorCode() != 18) goto L27;
        if (r7 != 18) goto L27;
        return;
    L27:
        if (r6 == null) goto L32;
        zab(r6.zab(), r6.zaa());
        return;
    L32:
        return;
    L17:
        if (r4 != (-1)) goto L20;
        zaa();
        return;
    L20:
        if (r4 != 0) goto L27;
        if (r6 == null) goto L31;
        int r8 = 13;
        if (r5 == null) goto L25;
        r8 = r5.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
    L25:
        zab(new ConnectionResult(r8, null, r6.zab().toString()), zac(r6));
        return;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r3) {
        zab(new ConnectionResult(13, null), zac((zam) this.zab.get()));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        if (r5 == null) goto L10;
        AtomicReference r3 = this.zab;
        if (r5.getBoolean("resolving_error", false) == false) goto L7;
        zam r4 = new zam(new ConnectionResult(r5.getInt("failed_status"), (PendingIntent) r5.getParcelable("failed_resolution")), r5.getInt("failed_client_id", -1));
    L8:
        r3.set(r4);
        return;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle r4) {
        super.onSaveInstanceState(r4);
        zam r3 = (zam) this.zab.get();
        if (r3 != null) goto L5;
        return;
    L5:
        r4.putBoolean("resolving_error", true);
        r4.putInt("failed_client_id", r3.zaa());
        r4.putInt("failed_status", r3.zab().getErrorCode());
        r4.putParcelable("failed_resolution", r3.zab().getResolution());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.zaa = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.zaa = false;
    }

    protected abstract void zad(ConnectionResult r3, int r4);

    protected abstract void zae();

    public final void zaf(ConnectionResult r3, int r4) {
        zam r5 = new zam(r3, r4);
        if (dh4.a(this.zab, null, r5) == false) goto L6;
        this.zad.post(new zao(this, r5));
        return;
    }

    final /* synthetic */ void zag() {
        zaa();
    }

    final /* synthetic */ void zah(ConnectionResult r3, int r4) {
        zab(r3, r4);
    }
}

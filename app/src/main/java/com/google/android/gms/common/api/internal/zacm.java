package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zacm extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private static final Api.AbstractClientBuilder zaa = null;
    private final Context zab;
    private final Handler zac;
    private final Api.AbstractClientBuilder zad;
    private final Set zae;
    private final ClientSettings zaf;
    private com.google.android.gms.signin.zae zag;
    private zacl zah;

    static {
        zaa = com.google.android.gms.signin.zad.zac;
    }

    @WorkerThread
    public zacm(Context r3, Handler r4, @NonNull ClientSettings r5) {
        Api.AbstractClientBuilder r6 = zaa;
        this.zab = r3;
        this.zac = r4;
        this.zaf = (ClientSettings) Preconditions.checkNotNull(r5, "ClientSettings must not be null");
        this.zae = r5.getRequiredScopes();
        this.zad = r6;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    @WorkerThread
    public final void onConnected(@Nullable Bundle r3) {
        this.zag.zaa(this);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult r3) {
        this.zah.zaa(r3);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    @WorkerThread
    public final void onConnectionSuspended(int r3) {
        this.zah.zab(r3);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(com.google.android.gms.signin.internal.zak r3) {
        zack r4 = new zack(this, r3);
        this.zac.post(r4);
    }

    @WorkerThread
    public final void zac(zacl r9) {
        com.google.android.gms.signin.zae r3 = this.zag;
        if (r3 == null) goto L5;
        r3.disconnect();
    L5:
        ClientSettings r4 = this.zaf;
        r4.zae(Integer.valueOf(System.identityHashCode(this)));
        Api.AbstractClientBuilder r5 = this.zad;
        Context r6 = this.zab;
        Handler r7 = this.zac;
        this.zag = (com.google.android.gms.signin.zae) r5.buildClient(r6, r7.getLooper(), r4, r4.zac(), this, this);
        this.zah = r9;
        Set r10 = this.zae;
        if (r10 != null) goto L8;
    L12:
        r7.post(new zacj(this));
        return;
    L8:
        if (r10.isEmpty() == true) goto L12;
        this.zag.zad();
    }

    public final void zad() {
        com.google.android.gms.signin.zae r3 = this.zag;
        if (r3 == null) goto L6;
        r3.disconnect();
        return;
    }

    final /* synthetic */ void zae(com.google.android.gms.signin.internal.zak r5) {
        ConnectionResult r3 = r5.zaa();
        if (r3.isSuccess() == false) goto L9;
        com.google.android.gms.common.internal.zay r6 = (com.google.android.gms.common.internal.zay) Preconditions.checkNotNull(r5.zab());
        ConnectionResult r4 = r6.zab();
        if (r4.isSuccess() == true) goto L8;
        String r7 = String.valueOf(r4);
        Exception r8 = new Exception();
        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(r7), r8);
        this.zah.zaa(r4);
        this.zag.disconnect();
        return;
    L8:
        this.zah.zac(r6.zaa(), this.zae);
    L10:
        this.zag.disconnect();
        return;
    L9:
        this.zah.zaa(r3);
        goto L10
    }

    final /* synthetic */ zacl zaf() {
        return this.zah;
    }
}

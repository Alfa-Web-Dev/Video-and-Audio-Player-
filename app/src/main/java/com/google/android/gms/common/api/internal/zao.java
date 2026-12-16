package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zao implements Runnable {
    final /* synthetic */ zap zaa;
    private final zam zab;

    zao(zap r3, zam r4) {
        Objects.requireNonNull(r3);
        this.zaa = r3;
        this.zab = r4;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        zap r5 = this.zaa;
        if (r5.zaa == true) goto L5;
        return;
    L5:
        zam r3 = this.zab;
        ConnectionResult r4 = r3.zab();
        if (r4.hasResolution() == false) goto L9;
        r5.mLifecycleFragment.startActivityForResult(GoogleApiActivity.zaa(r5.getActivity(), (PendingIntent) Preconditions.checkNotNull(r4.getResolution()), r3.zaa(), false), 1);
        return;
    L9:
        Activity r6 = r5.getActivity();
        int r7 = r4.getErrorCode();
        GoogleApiAvailability r8 = r5.zac;
        if (r8.getErrorResolutionIntent(r6, r7, null) == null) goto L14;
        r8.zab(r5.getActivity(), r5.mLifecycleFragment, r4.getErrorCode(), 2, r5);
        return;
    L14:
        if (r4.getErrorCode() != 18) goto L17;
        Dialog r9 = r8.zaf(r5.getActivity(), r5);
        r8.zag(r5.getActivity().getApplicationContext(), new zan(this, r9));
        return;
    L17:
        r5.zah(r4, r3.zaa());
    }
}

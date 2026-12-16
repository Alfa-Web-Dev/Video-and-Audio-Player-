package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbz extends ContextWrapper {
    private Activity zza;

    public zzbz(Application r3) {
        super(r3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String r3) {
        Activity r4 = this.zza;
        if (r4 == null) goto L7;
        return r4.getSystemService(r3);
    L7:
        return super.getSystemService(r3);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent r3) {
        Activity r4 = this.zza;
        if (r4 == null) goto L6;
        r4.startActivity(r3);
        return;
    L6:
        r3.setFlags(268435456);
        super.startActivity(r3);
    }

    public final void zza(Activity r3) {
        this.zza = r3;
    }
}

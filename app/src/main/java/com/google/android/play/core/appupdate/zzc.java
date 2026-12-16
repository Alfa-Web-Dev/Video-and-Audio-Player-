package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.install.InstallState;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class zzc extends com.google.android.play.core.appupdate.internal.zzl {
    public zzc(Context r4) {
        super(new com.google.android.play.core.appupdate.internal.zzm("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), r4);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzl
    protected final void a(Context r4, Intent r5) {
        if (r4.getPackageName().equals(r5.getStringExtra("package.name")) == true) goto L6;
        this.f34209a.a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", new Object[]{r5.getStringExtra("package.name")});
        return;
    L6:
        this.f34209a.a("List of extras in received intent:", new Object[0]);
        Iterator<String> r6 = r5.getExtras().keySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        String r3 = r6.next();
        this.f34209a.a("Key: %s; value: %s", new Object[]{r3, r5.getExtras().get(r3)});
        goto L8
    L10:
        InstallState r7 = InstallState.g(r5, this.f34209a);
        this.f34209a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", new Object[]{r7});
        d(r7);
    }
}

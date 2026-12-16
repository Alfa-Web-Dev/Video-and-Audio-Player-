package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzx extends com.google.android.play.core.splitinstall.internal.zzs {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static zzx f34936j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f34937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final zzg f34938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f34939i;

    static {
    }

    public zzx(Context r4, zzg r5) {
        super(new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), r4);
        this.f34937g = new Handler(Looper.getMainLooper());
        this.f34939i = new LinkedHashSet();
        this.f34938h = r5;
    }

    static /* synthetic */ com.google.android.play.core.splitinstall.internal.zzu g(zzx r3) {
        return r3.f34747a;
    }

    public static synchronized zzx h(Context r3) {
        monitor-enter(zzx.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f34936j != null) goto L9;
        f34936j = new zzx(r3, zzo.f34918a);     // Catch: Throwable -> L7
    L9:
        zzx r4 = f34936j;     // Catch: Throwable -> L7
        monitor-exit(zzx.class);
        return r4;
    }

    static /* bridge */ /* synthetic */ void i(zzx r3, SplitInstallSessionState r4, int r5, int r6) {
        r3.f34937g.post(new zzw(r3, r4, r5, r6));
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzs
    protected final void a(Context r5, Intent r6) {
        Bundle r3 = r6.getBundleExtra("session_state");
        if (r3 != null) goto L5;
        return;
    L5:
        SplitInstallSessionState r4 = SplitInstallSessionState.n(r3);
        this.f34747a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", new Object[]{r4});
        zzh r7 = this.f34938h.zza();
        if (r4.i() != 3) goto L10;
        if (r7 == null) goto L10;
        r7.a(r4.m(), new zzv(this, r4, r6, r5));
        return;
    L10:
        j(r4);
    }

    public final synchronized void j(SplitInstallSessionState r3) {
        monitor-enter(this);
        Iterator r4 = new LinkedHashSet(this.f34939i).iterator();     // Catch: Throwable -> L7
    L5:
        if (r4.hasNext() == false) goto L9;
        ((SplitInstallStateUpdatedListener) r4.next()).a(r3);     // Catch: Throwable -> L7
        goto L5
    L9:
        super.e(r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}

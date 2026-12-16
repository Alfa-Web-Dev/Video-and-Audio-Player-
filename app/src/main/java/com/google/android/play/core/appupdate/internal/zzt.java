package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzt extends zzn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f34224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzw f34225c;

    zzt(zzw r3, IBinder r4) {
        this.f34225c = r3;
        this.f34224b = r4;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    public final void a() {
        zzx.m(this.f34225c.f34227a, zze.O(this.f34224b));
        zzx.q(this.f34225c.f34227a);
        zzx.l(this.f34225c.f34227a, false);
        Iterator r3 = zzx.h(this.f34225c.f34227a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Runnable) r3.next()).run();
        goto L4
    L6:
        zzx.h(this.f34225c.f34227a).clear();
    }
}

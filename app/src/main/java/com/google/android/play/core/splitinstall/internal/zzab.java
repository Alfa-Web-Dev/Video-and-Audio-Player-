package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzab extends zzv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f34687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzae f34688c;

    zzab(zzae r3, IBinder r4) {
        this.f34688c = r3;
        this.f34687b = r4;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void c() {
        zzaf.m(this.f34688c.f34690a, zzbn.O(this.f34687b));
        zzaf.q(this.f34688c.f34690a);
        zzaf.l(this.f34688c.f34690a, false);
        Iterator r3 = zzaf.h(this.f34688c.f34690a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Runnable) r3.next()).run();
        goto L4
    L6:
        zzaf.h(this.f34688c.f34690a).clear();
    }
}

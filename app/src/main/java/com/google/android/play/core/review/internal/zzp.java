package com.google.android.play.core.review.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class zzp extends zzj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f34606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzs f34607c;

    zzp(zzs r3, IBinder r4) {
        this.f34607c = r3;
        this.f34606b = r4;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        zzt.k(this.f34607c.f34609a, zze.O(this.f34606b));
        zzt.n(this.f34607c.f34609a);
        zzt.j(this.f34607c.f34609a, false);
        Iterator r3 = zzt.g(this.f34607c.f34609a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Runnable) r3.next()).run();
        goto L4
    L6:
        zzt.g(this.f34607c.f34609a).clear();
    }
}

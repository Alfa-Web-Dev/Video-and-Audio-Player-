package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzaj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f34706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.splitinstall.zzf f34707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzak f34708c;

    zzaj(zzak r3, List r4, com.google.android.play.core.splitinstall.zzf r5) {
        this.f34708c = r3;
        this.f34706a = r4;
        this.f34707b = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzak.b(this.f34708c).b(this.f34706a) == false) goto L6;
        zzak.d(this.f34708c, this.f34707b);
        return;
    L6:
        zzak.c(this.f34708c, this.f34706a, this.f34707b);
        return;
    L8:
        e = move-exception;
        Log.e("SplitCompat", "Error checking verified files.", e);
        this.f34707b.zzb(-11);
    }
}

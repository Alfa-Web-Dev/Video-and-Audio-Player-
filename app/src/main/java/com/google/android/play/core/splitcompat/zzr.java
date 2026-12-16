package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f34679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ SplitCompat f34680b;

    zzr(SplitCompat r3, Set r4) {
        this.f34680b = r3;
        this.f34679a = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplitCompat.d(this.f34680b, this.f34679a);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e);
    }
}

package com.google.android.play.core.splitcompat;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
final class zzq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitCompat f34678a;

    zzq(SplitCompat r3) {
        this.f34678a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SplitCompat.b(this.f34678a).k();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.e("SplitCompat", "Failed to cleanup splitcompat storage", e);
    }
}

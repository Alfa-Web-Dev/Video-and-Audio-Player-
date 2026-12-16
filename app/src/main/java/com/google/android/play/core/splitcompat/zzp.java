package com.google.android.play.core.splitcompat;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzp implements com.google.android.play.core.splitinstall.zzq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitCompat f34677a;

    zzp(SplitCompat r3) {
        this.f34677a = r3;
    }

    @Override // com.google.android.play.core.splitinstall.zzq
    public final Set zza() {
        return SplitCompat.c(this.f34677a);
    }
}

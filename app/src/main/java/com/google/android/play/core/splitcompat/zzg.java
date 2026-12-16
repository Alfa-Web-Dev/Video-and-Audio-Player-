package com.google.android.play.core.splitcompat;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class zzg implements zzl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzh f34661a;

    zzg(zzh r3) {
        this.f34661a = r3;
    }

    @Override // com.google.android.play.core.splitcompat.zzl
    public final void a(zzm r3, File r4, boolean r5) {
        this.f34661a.f34663b.add(r4);
        if (r5 == true) goto L6;
        this.f34661a.f34664c.set(false);
        return;
    }
}

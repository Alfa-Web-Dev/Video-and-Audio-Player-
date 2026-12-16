package com.google.android.play.core.splitcompat;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
final class zzh implements zzk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzt f34662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Set f34663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AtomicBoolean f34664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzn f34665d;

    zzh(zzn r3, zzt r4, Set r5, AtomicBoolean r6) {
        this.f34665d = r3;
        this.f34662a = r4;
        this.f34663b = r5;
        this.f34664c = r6;
    }

    @Override // com.google.android.play.core.splitcompat.zzk
    public final void a(ZipFile r3, Set r4) {
        zzn.d(this.f34665d, this.f34662a, r4, new zzg(this));
    }
}

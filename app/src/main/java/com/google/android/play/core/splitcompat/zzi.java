package com.google.android.play.core.splitcompat;

import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
final class zzi implements zzk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f34666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzt f34667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzn f34668c;

    zzi(zzn r3, Set r4, zzt r5) {
        this.f34668c = r3;
        this.f34666a = r4;
        this.f34667b = r5;
    }

    @Override // com.google.android.play.core.splitcompat.zzk
    public final void a(ZipFile r4, Set r5) {
        this.f34666a.addAll(zzn.a(this.f34668c, r5, this.f34667b, r4));
    }
}

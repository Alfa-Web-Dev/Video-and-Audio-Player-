package org.chromium.net.impl;

/* JADX INFO: loaded from: classes7.dex */
final class zzcd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzew f98089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f98090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f98091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f98092d;

    @Override // java.lang.Runnable
    public final void run() {
        this.f98089a.onThroughputObservation(this.f98090b, this.f98091c, this.f98092d);
    }
}

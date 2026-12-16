package org.chromium.net.impl;

import org.chromium.net.CronetException;

/* JADX INFO: loaded from: classes7.dex */
final class zzas implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CronetException f98020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ CronetBidirectionalStream f98021b;

    @Override // java.lang.Runnable
    public final void run() {
        CronetBidirectionalStream.u(this.f98021b, this.f98020a);
    }
}

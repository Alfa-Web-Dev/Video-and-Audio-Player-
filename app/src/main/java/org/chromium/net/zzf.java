package org.chromium.net;

import org.chromium.net.impl.CronetLogger;

/* JADX INFO: loaded from: classes7.dex */
final class zzf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CronetProvider f98658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f98659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CronetLogger.CronetSource f98660c;

    zzf() {
    }

    public final boolean equals(Object r3) {
        if ((r3 instanceof zzf) == true) goto L5;
        return false;
    L5:
        if (this.f98658a.equals(((zzf) r3).f98658a) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return this.f98658a.hashCode();
    }
}

package org.chromium.net.impl;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
final enum zzaw extends Enum {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zzaw f98028c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final zzaw f98029d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzaw f98030e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zzaw f98031f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ zzaw[] f98032g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f98033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f98034b;

    static {
        zzaw r3 = new zzaw("DISABLED", 0, 0, false);
        f98028c = r3;
        zzaw r4 = new zzaw("DISK", 1, 1, true);
        f98029d = r4;
        zzaw r5 = new zzaw("DISK_NO_HTTP", 2, 1, false);
        f98030e = r5;
        zzaw r6 = new zzaw("MEMORY", 3, 2, true);
        f98031f = r6;
        f98032g = new zzaw[]{r3, r4, r5, r6};
    }

    private zzaw(String r3, int r4, int r5, boolean r6) {
        super(r3, r4);
        this.f98034b = r6;
        this.f98033a = r5;
    }

    public static zzaw[] values() {
        return (zzaw[]) f98032g.clone();
    }

    final boolean d() {
        return this.f98034b;
    }

    final int zza() {
        return this.f98033a;
    }
}

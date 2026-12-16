package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes5.dex */
public class e implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f57025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57027d;

    public e() {
        this(2500, 1);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public long a() {
        return this.f57025b;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int b() {
        return this.f57024a;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int c() {
        return this.f57026c;
    }

    public e(int r3, int r4) {
        this(r3, 60000, r4);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public boolean a(b0 r3) {
        int r4 = this.f57026c + 1;
        this.f57026c = r4;
        if (r4 > this.f57027d) goto L5;
        return true;
    L5:
        return false;
    }

    public e(int r3, long r4, int r5) {
        this.f57025b = r4;
        this.f57024a = r3;
        this.f57027d = r5;
    }
}

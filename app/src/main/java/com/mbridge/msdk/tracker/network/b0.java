package com.mbridge.msdk.tracker.network;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b0 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f57018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f57019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f57021d;

    public b0() {
        this.f57020c = 0;
        this.f57021d = "";
        this.f57018a = null;
    }

    void a(long r3) {
        this.f57019b = r3;
    }

    public abstract int d();

    public int g() {
        return this.f57020c;
    }

    public void a(int r3) {
        this.f57020c = r3;
    }

    public b0(q r3) {
        this.f57020c = 0;
        this.f57021d = "";
        this.f57018a = r3;
    }

    public b0(String r3) {
        super(r3);
        this.f57020c = 0;
        this.f57021d = "";
        this.f57018a = null;
    }

    public b0(Throwable r3) {
        super(r3);
        this.f57020c = 0;
        this.f57021d = "";
        this.f57018a = null;
    }
}

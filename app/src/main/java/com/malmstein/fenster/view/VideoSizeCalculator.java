package com.malmstein.fenster.view;

/* JADX INFO: loaded from: classes5.dex */
public class VideoSizeCalculator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dimens f51304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f51305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51306c;

    static class Dimens {
        Dimens() {
        }
    }

    public VideoSizeCalculator() {
        this.f51304a = new Dimens();
    }

    public boolean a(int r3, int r4) {
        if (this.f51305b == r3) goto L5;
        return false;
    L5:
        if (this.f51306c != r4) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean b() {
        if (this.f51305b > 0) goto L5;
        return false;
    L5:
        if (this.f51306c <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public void c(int r3, int r4) {
        this.f51305b = r3;
        this.f51306c = r4;
    }
}

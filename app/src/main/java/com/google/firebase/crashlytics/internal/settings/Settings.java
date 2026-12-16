package com.google.firebase.crashlytics.internal.settings;

/* JADX INFO: loaded from: classes4.dex */
public class Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SessionData f42756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FeatureFlagData f42757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f42758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f42761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f42762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f42763h;

    public static class FeatureFlagData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f42764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f42765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f42766c;

        public FeatureFlagData(boolean r3, boolean r4, boolean r5) {
            this.f42764a = r3;
            this.f42765b = r4;
            this.f42766c = r5;
        }
    }

    public static class SessionData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f42767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42768b;

        public SessionData(int r3, int r4) {
            this.f42767a = r3;
            this.f42768b = r4;
        }
    }

    public Settings(long r3, SessionData r4, FeatureFlagData r5, int r6, int r7, double r8, double r9, int r11) {
        this.f42758c = r3;
        this.f42756a = r4;
        this.f42757b = r5;
        this.f42759d = r6;
        this.f42760e = r7;
        this.f42761f = r8;
        this.f42762g = r9;
        this.f42763h = r11;
    }

    public boolean a(long r3) {
        if (this.f42758c >= r3) goto L6;
        return true;
    L6:
        return false;
    }
}

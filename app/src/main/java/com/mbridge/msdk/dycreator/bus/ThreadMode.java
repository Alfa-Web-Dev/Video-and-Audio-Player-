package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes5.dex */
public final enum ThreadMode extends Enum<ThreadMode> {
    public static final ThreadMode Async = null;
    public static final ThreadMode BackgroundThread = null;
    public static final ThreadMode MainThread = null;
    public static final ThreadMode PostThread = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ ThreadMode[] f53244a = null;

    static {
        PostThread = new ThreadMode("PostThread", 0);
        MainThread = new ThreadMode("MainThread", 1);
        BackgroundThread = new ThreadMode("BackgroundThread", 2);
        Async = new ThreadMode("Async", 3);
        f53244a = d();
    }

    private ThreadMode(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ThreadMode[] d() {
        return new ThreadMode[]{PostThread, MainThread, BackgroundThread, Async};
    }

    public static ThreadMode valueOf(String r3) {
        return (ThreadMode) Enum.valueOf(ThreadMode.class, r3);
    }

    public static ThreadMode[] values() {
        return (ThreadMode[]) f53244a.clone();
    }
}

package com.google.firebase.messaging.threads;

/* JADX INFO: loaded from: classes4.dex */
public final enum ThreadPriority extends Enum<ThreadPriority> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPriority f44426a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPriority f44427b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ThreadPriority[] f44428c = null;

    static {
        f44426a = new ThreadPriority("LOW_POWER", 0);
        f44427b = new ThreadPriority("HIGH_SPEED", 1);
        f44428c = d();
    }

    private ThreadPriority(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ThreadPriority[] d() {
        return new ThreadPriority[]{f44426a, f44427b};
    }

    public static ThreadPriority valueOf(String r3) {
        return (ThreadPriority) Enum.valueOf(ThreadPriority.class, r3);
    }

    public static ThreadPriority[] values() {
        return (ThreadPriority[]) f44428c.clone();
    }
}

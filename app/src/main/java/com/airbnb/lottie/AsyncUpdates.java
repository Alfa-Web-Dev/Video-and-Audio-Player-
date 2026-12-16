package com.airbnb.lottie;

/* JADX INFO: loaded from: classes2.dex */
public final enum AsyncUpdates extends Enum<AsyncUpdates> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AsyncUpdates f22366a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AsyncUpdates f22367b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AsyncUpdates f22368c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AsyncUpdates[] f22369d = null;

    static {
        f22366a = new AsyncUpdates("AUTOMATIC", 0);
        f22367b = new AsyncUpdates("ENABLED", 1);
        f22368c = new AsyncUpdates("DISABLED", 2);
        f22369d = d();
    }

    private AsyncUpdates(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ AsyncUpdates[] d() {
        return new AsyncUpdates[]{f22366a, f22367b, f22368c};
    }

    public static AsyncUpdates valueOf(String r3) {
        return (AsyncUpdates) Enum.valueOf(AsyncUpdates.class, r3);
    }

    public static AsyncUpdates[] values() {
        return (AsyncUpdates[]) f22369d.clone();
    }
}

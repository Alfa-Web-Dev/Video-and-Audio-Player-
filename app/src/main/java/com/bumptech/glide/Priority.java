package com.bumptech.glide;

/* JADX INFO: loaded from: classes2.dex */
public final enum Priority extends Enum<Priority> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Priority f24405a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Priority f24406b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Priority f24407c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Priority f24408d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ Priority[] f24409e = null;

    static {
        f24405a = new Priority("IMMEDIATE", 0);
        f24406b = new Priority("HIGH", 1);
        f24407c = new Priority("NORMAL", 2);
        f24408d = new Priority("LOW", 3);
        f24409e = d();
    }

    private Priority(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ Priority[] d() {
        return new Priority[]{f24405a, f24406b, f24407c, f24408d};
    }

    public static Priority valueOf(String r3) {
        return (Priority) Enum.valueOf(Priority.class, r3);
    }

    public static Priority[] values() {
        return (Priority[]) f24409e.clone();
    }
}

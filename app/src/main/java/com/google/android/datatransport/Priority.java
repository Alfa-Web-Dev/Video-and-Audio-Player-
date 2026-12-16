package com.google.android.datatransport;

/* JADX INFO: loaded from: classes3.dex */
public final enum Priority extends Enum<Priority> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Priority f32813a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Priority f32814b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Priority f32815c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ Priority[] f32816d = null;

    static {
        Priority r3 = new Priority("DEFAULT", 0);
        f32813a = r3;
        Priority r4 = new Priority("VERY_LOW", 1);
        f32814b = r4;
        Priority r5 = new Priority("HIGHEST", 2);
        f32815c = r5;
        f32816d = new Priority[]{r3, r4, r5};
    }

    private Priority(String r3, int r4) {
        super(r3, r4);
    }

    public static Priority valueOf(String r3) {
        return (Priority) Enum.valueOf(Priority.class, r3);
    }

    public static Priority[] values() {
        return (Priority[]) f32816d.clone();
    }
}

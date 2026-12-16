package com.rocks.music.videoplayer;

/* JADX INFO: loaded from: classes6.dex */
public final enum RecentVideoDataHolder extends Enum<RecentVideoDataHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RecentVideoDataHolder f69438a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ RecentVideoDataHolder[] f69439b = null;

    static {
        f69438a = new RecentVideoDataHolder("INSTANCE", 0);
        f69439b = d();
    }

    private RecentVideoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ RecentVideoDataHolder[] d() {
        return new RecentVideoDataHolder[]{f69438a};
    }

    public static RecentVideoDataHolder valueOf(String r3) {
        return (RecentVideoDataHolder) Enum.valueOf(RecentVideoDataHolder.class, r3);
    }

    public static RecentVideoDataHolder[] values() {
        return (RecentVideoDataHolder[]) f69439b.clone();
    }
}

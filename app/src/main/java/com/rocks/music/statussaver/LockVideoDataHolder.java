package com.rocks.music.statussaver;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final enum LockVideoDataHolder extends Enum<LockVideoDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LockVideoDataHolder f68093b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ LockVideoDataHolder[] f68094c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f68095a;

    static {
        f68093b = new LockVideoDataHolder("INSTANCE", 0);
        f68094c = d();
    }

    private LockVideoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ LockVideoDataHolder[] d() {
        return new LockVideoDataHolder[]{f68093b};
    }

    public static List h() {
        return f68093b.f68095a;
    }

    public static void i(List r3) {
        f68093b.f68095a = r3;
    }

    public static LockVideoDataHolder valueOf(String r3) {
        return (LockVideoDataHolder) Enum.valueOf(LockVideoDataHolder.class, r3);
    }

    public static LockVideoDataHolder[] values() {
        return (LockVideoDataHolder[]) f68094c.clone();
    }
}

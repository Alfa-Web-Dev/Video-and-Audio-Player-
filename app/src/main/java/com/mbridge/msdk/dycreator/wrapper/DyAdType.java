package com.mbridge.msdk.dycreator.wrapper;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum DyAdType extends Enum<DyAdType> {
    public static final DyAdType BANNER = null;
    public static final DyAdType INTERSTITIAL = null;
    public static final DyAdType NATIVE = null;
    public static final DyAdType REWARD = null;
    public static final DyAdType SPLASH = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ DyAdType[] f53348a = null;

    static {
        SPLASH = new DyAdType("SPLASH", 0);
        BANNER = new DyAdType("BANNER", 1);
        INTERSTITIAL = new DyAdType("INTERSTITIAL", 2);
        REWARD = new DyAdType("REWARD", 3);
        NATIVE = new DyAdType(SmartPlaylistEntity.ORIGIN_NATIVE, 4);
        f53348a = d();
    }

    private DyAdType(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ DyAdType[] d() {
        return new DyAdType[]{SPLASH, BANNER, INTERSTITIAL, REWARD, NATIVE};
    }

    public static DyAdType valueOf(String r3) {
        return (DyAdType) Enum.valueOf(DyAdType.class, r3);
    }

    public static DyAdType[] values() {
        return (DyAdType[]) f53348a.clone();
    }
}

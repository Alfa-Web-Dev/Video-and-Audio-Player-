package com.bumptech.glide.load;

import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes2.dex */
public final enum EncodeStrategy extends Enum<EncodeStrategy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EncodeStrategy f24545a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EncodeStrategy f24546b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EncodeStrategy f24547c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EncodeStrategy[] f24548d = null;

    static {
        f24545a = new EncodeStrategy("SOURCE", 0);
        f24546b = new EncodeStrategy("TRANSFORMED", 1);
        f24547c = new EncodeStrategy(ListAdTypeShortCode.NONE, 2);
        f24548d = d();
    }

    private EncodeStrategy(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ EncodeStrategy[] d() {
        return new EncodeStrategy[]{f24545a, f24546b, f24547c};
    }

    public static EncodeStrategy valueOf(String r3) {
        return (EncodeStrategy) Enum.valueOf(EncodeStrategy.class, r3);
    }

    public static EncodeStrategy[] values() {
        return (EncodeStrategy[]) f24548d.clone();
    }
}

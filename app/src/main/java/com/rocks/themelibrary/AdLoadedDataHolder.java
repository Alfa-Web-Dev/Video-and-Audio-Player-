package com.rocks.themelibrary;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final enum AdLoadedDataHolder extends Enum<AdLoadedDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AdLoadedDataHolder f74137b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AdLoadedDataHolder[] f74138c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f74139a;

    static {
        f74137b = new AdLoadedDataHolder("INSTANCE", 0);
        f74138c = d();
    }

    private AdLoadedDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ AdLoadedDataHolder[] d() {
        return new AdLoadedDataHolder[]{f74137b};
    }

    public static ArrayList h() {
        return f74137b.f74139a;
    }

    public static void i(ArrayList r3) {
        f74137b.f74139a = r3;
    }

    public static AdLoadedDataHolder valueOf(String r3) {
        return (AdLoadedDataHolder) Enum.valueOf(AdLoadedDataHolder.class, r3);
    }

    public static AdLoadedDataHolder[] values() {
        return (AdLoadedDataHolder[]) f74138c.clone();
    }
}

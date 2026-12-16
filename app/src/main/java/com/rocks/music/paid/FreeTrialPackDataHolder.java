package com.rocks.music.paid;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final enum FreeTrialPackDataHolder extends Enum<FreeTrialPackDataHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FreeTrialPackDataHolder f67216c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ FreeTrialPackDataHolder[] f67217d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f67218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f67219b;

    static {
        f67216c = new FreeTrialPackDataHolder("INSTANCE", 0);
        f67217d = d();
    }

    private FreeTrialPackDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ FreeTrialPackDataHolder[] d() {
        return new FreeTrialPackDataHolder[]{f67216c};
    }

    public static ArrayList h() {
        return f67216c.f67219b;
    }

    public static ArrayList i() {
        return f67216c.f67218a;
    }

    public static void k(ArrayList r3) {
        f67216c.f67219b = r3;
    }

    public static void o(ArrayList r3) {
        f67216c.f67218a = r3;
    }

    public static FreeTrialPackDataHolder valueOf(String r3) {
        return (FreeTrialPackDataHolder) Enum.valueOf(FreeTrialPackDataHolder.class, r3);
    }

    public static FreeTrialPackDataHolder[] values() {
        return (FreeTrialPackDataHolder[]) f67217d.clone();
    }
}

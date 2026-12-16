package com.rocks.music.paid;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final enum PackDataHolder extends Enum<PackDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PackDataHolder f67220b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ PackDataHolder[] f67221c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f67222a;

    static {
        f67220b = new PackDataHolder("INSTANCE", 0);
        f67221c = d();
    }

    private PackDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ PackDataHolder[] d() {
        return new PackDataHolder[]{f67220b};
    }

    public static ArrayList h() {
        return f67220b.f67222a;
    }

    public static void i(ArrayList r3) {
        f67220b.f67222a = r3;
    }

    public static PackDataHolder valueOf(String r3) {
        return (PackDataHolder) Enum.valueOf(PackDataHolder.class, r3);
    }

    public static PackDataHolder[] values() {
        return (PackDataHolder[]) f67221c.clone();
    }
}

package com.rocks.music.paid;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final enum SubPackDataHolder extends Enum<SubPackDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SubPackDataHolder f67247b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ SubPackDataHolder[] f67248c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f67249a;

    static {
        f67247b = new SubPackDataHolder("INSTANCE", 0);
        f67248c = d();
    }

    private SubPackDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ SubPackDataHolder[] d() {
        return new SubPackDataHolder[]{f67247b};
    }

    public static ArrayList h() {
        return f67247b.f67249a;
    }

    public static void i(ArrayList r3) {
        f67247b.f67249a = r3;
    }

    public static SubPackDataHolder valueOf(String r3) {
        return (SubPackDataHolder) Enum.valueOf(SubPackDataHolder.class, r3);
    }

    public static SubPackDataHolder[] values() {
        return (SubPackDataHolder[]) f67248c.clone();
    }
}

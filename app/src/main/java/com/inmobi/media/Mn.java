package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Mn extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Mn f47090a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Mn f47091b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Mn[] f47092c = null;

    static {
        Mn r3 = new Mn("HIDDEN", 0);
        f47090a = r3;
        Mn r4 = new Mn("VISIBLE", 1);
        f47091b = r4;
        Mn[] r5 = {r3, r4};
        f47092c = r5;
        EnumEntriesKt.a(r5);
    }

    public Mn(String r3, int r4) {
        super(r3, r4);
    }

    public static Mn valueOf(String r3) {
        return (Mn) Enum.valueOf(Mn.class, r3);
    }

    public static Mn[] values() {
        return (Mn[]) f47092c.clone();
    }
}

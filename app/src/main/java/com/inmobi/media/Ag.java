package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Ag extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ag f46275a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ag f46276b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Ag[] f46277c = null;

    static {
        Ag r3 = new Ag("HIGHEST", 0);
        f46275a = r3;
        Ag r4 = new Ag("REGULAR", 1);
        f46276b = r4;
        Ag[] r5 = {r3, r4};
        f46277c = r5;
        EnumEntriesKt.a(r5);
    }

    public Ag(String r3, int r4) {
        super(r3, r4);
    }

    public static Ag valueOf(String r3) {
        return (Ag) Enum.valueOf(Ag.class, r3);
    }

    public static Ag[] values() {
        return (Ag[]) f46277c.clone();
    }
}

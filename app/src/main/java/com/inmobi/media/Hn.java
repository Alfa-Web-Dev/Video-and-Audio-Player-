package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Hn extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hn f46737a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Hn f46738b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Hn f46739c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ Hn[] f46740d = null;

    static {
        Hn r3 = new Hn("UNKNOWN", 0);
        f46737a = r3;
        Hn r4 = new Hn("HIDDEN", 1);
        f46738b = r4;
        Hn r5 = new Hn("VISIBLE", 2);
        f46739c = r5;
        Hn[] r6 = {r3, r4, r5};
        f46740d = r6;
        EnumEntriesKt.a(r6);
    }

    public Hn(String r3, int r4) {
        super(r3, r4);
    }

    public static Hn valueOf(String r3) {
        return (Hn) Enum.valueOf(Hn.class, r3);
    }

    public static Hn[] values() {
        return (Hn[]) f46740d.clone();
    }
}

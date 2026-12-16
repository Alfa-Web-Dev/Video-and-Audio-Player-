package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Df extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Df f46437a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Df f46438b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Df f46439c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Df f46440d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ Df[] f46441e = null;

    static {
        Df r3 = new Df("PORTRAIT", 0);
        f46437a = r3;
        Df r4 = new Df("LANDSCAPE", 1);
        f46438b = r4;
        Df r5 = new Df("REVERSE_PORTRAIT", 2);
        f46439c = r5;
        Df r6 = new Df("REVERSE_LANDSCAPE", 3);
        f46440d = r6;
        Df[] r7 = {r3, r4, r5, r6};
        f46441e = r7;
        EnumEntriesKt.a(r7);
    }

    public Df(String r3, int r4) {
        super(r3, r4);
    }

    public static Df valueOf(String r3) {
        return (Df) Enum.valueOf(Df.class, r3);
    }

    public static Df[] values() {
        return (Df[]) f46441e.clone();
    }
}

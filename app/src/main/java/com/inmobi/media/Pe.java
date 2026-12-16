package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Pe extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pe f47243a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pe f47244b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pe f47245c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pe f47246d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ Pe[] f47247e = null;

    static {
        Pe r3 = new Pe("UNAVAILABLE", 0);
        f47243a = r3;
        Pe r4 = new Pe("SLOW", 1);
        f47244b = r4;
        Pe r5 = new Pe("MEDIUM", 2);
        f47245c = r5;
        Pe r6 = new Pe("FAST", 3);
        f47246d = r6;
        Pe[] r7 = {r3, r4, r5, r6};
        f47247e = r7;
        EnumEntriesKt.a(r7);
    }

    public Pe(String r3, int r4) {
        super(r3, r4);
    }

    public static Pe valueOf(String r3) {
        return (Pe) Enum.valueOf(Pe.class, r3);
    }

    public static Pe[] values() {
        return (Pe[]) f47247e.clone();
    }
}

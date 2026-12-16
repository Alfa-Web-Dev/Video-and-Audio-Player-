package com.vungle.ads.internal.model;

import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
public final enum s2 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f80892b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ s2[] f80893c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80894a;

    static {
        int r3 = 0;
        f80893c = new s2[]{new s2("ALLOW_ID", 0, 0), new s2("DISABLE_ID", 1, 1), new s2("LEGACY", 2, 2)};
        s2[] r4 = values();
        LinkedHashMap r5 = new LinkedHashMap(RangesKt.e(MapsKt.e(r4.length), 16));
        int r6 = r4.length;
    L3:
        if (r3 >= r6) goto L5;
        s2 r7 = r4[r3];
        r5.put(Integer.valueOf(r7.f80894a), r7);
        r3 = r3 + 1;
        goto L3
    L5:
        f80892b = r5;
    }

    public s2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f80894a = r5;
    }

    public static s2 valueOf(String r3) {
        return (s2) Enum.valueOf(s2.class, r3);
    }

    public static s2[] values() {
        return (s2[]) f80893c.clone();
    }
}

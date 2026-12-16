package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
public final enum Z7 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Z7[] f47804a = null;

    static {
        Z7[] r3 = {new Z7("START", 0, "q0"), new Z7("FIRST_QUARTILE", 1, "q1"), new Z7("MIDPOINT", 2, "q2"), new Z7("THIRD_QUARTILE", 3, "q3"), new Z7("FOURTH_QUARTILE", 4, "q4")};
        f47804a = r3;
        EnumEntriesKt.a(r3);
    }

    public Z7(String r3, int r4, String r5) {
        super(r3, r4);
    }

    public static Z7 valueOf(String r3) {
        return (Z7) Enum.valueOf(Z7.class, r3);
    }

    public static Z7[] values() {
        return (Z7[]) f47804a.clone();
    }
}

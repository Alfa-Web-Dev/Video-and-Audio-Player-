package com.vungle.ads.fpd;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/vungle/ads/fpd/LiftoffGender;", "", "", "a", "I", "getValue", "()I", "value", "FEMALE", "MALE", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final enum LiftoffGender extends Enum<LiftoffGender> {
    public static final LiftoffGender FEMALE = null;
    public static final LiftoffGender MALE = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ LiftoffGender[] f80361b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80362a;

    static {
        LiftoffGender r3 = new LiftoffGender("FEMALE", 0, 0);
        FEMALE = r3;
        LiftoffGender r4 = new LiftoffGender("MALE", 1, 1);
        MALE = r4;
        f80361b = new LiftoffGender[]{r3, r4};
    }

    public LiftoffGender(String r3, int r4, int r5) {
        super(r3, r4);
        this.f80362a = r5;
    }

    public static LiftoffGender valueOf(String r3) {
        return (LiftoffGender) Enum.valueOf(LiftoffGender.class, r3);
    }

    public static LiftoffGender[] values() {
        return (LiftoffGender[]) f80361b.clone();
    }

    public final int getValue() {
        return this.f80362a;
    }
}

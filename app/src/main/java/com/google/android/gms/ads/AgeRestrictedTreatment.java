package com.google.android.gms.ads;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/gms/ads/AgeRestrictedTreatment;", "", "", "a", "I", "getValue", "()I", "value", "UNSPECIFIED", "CHILD", "TEEN", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum AgeRestrictedTreatment extends Enum<AgeRestrictedTreatment> {
    public static final AgeRestrictedTreatment CHILD = null;
    public static final AgeRestrictedTreatment TEEN = null;
    public static final AgeRestrictedTreatment UNSPECIFIED = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AgeRestrictedTreatment[] f33392b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33393a;

    static {
        AgeRestrictedTreatment r3 = new AgeRestrictedTreatment("UNSPECIFIED", 0, 0);
        UNSPECIFIED = r3;
        AgeRestrictedTreatment r4 = new AgeRestrictedTreatment("CHILD", 1, 1);
        CHILD = r4;
        AgeRestrictedTreatment r5 = new AgeRestrictedTreatment("TEEN", 2, 2);
        TEEN = r5;
        AgeRestrictedTreatment[] r6 = {r3, r4, r5};
        f33392b = r6;
        EnumEntriesKt.a(r6);
    }

    private AgeRestrictedTreatment(String r3, int r4, int r5) {
        super(r3, r4);
        this.f33393a = r5;
    }

    public static AgeRestrictedTreatment[] values() {
        return (AgeRestrictedTreatment[]) f33392b.clone();
    }

    public final int getValue() {
        return this.f33393a;
    }
}

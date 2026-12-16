package com.google.android.libraries.ads.mobile.sdk.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AgeRestrictedTreatment;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum AgeRestrictedTreatment extends Enum<AgeRestrictedTreatment> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AgeRestrictedTreatment f33664b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AgeRestrictedTreatment f33665c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AgeRestrictedTreatment f33666d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AgeRestrictedTreatment[] f33667e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33668a;

    static {
        AgeRestrictedTreatment r3 = new AgeRestrictedTreatment("UNSPECIFIED", 0, 0);
        f33664b = r3;
        AgeRestrictedTreatment r4 = new AgeRestrictedTreatment("CHILD", 1, 1);
        f33665c = r4;
        AgeRestrictedTreatment r5 = new AgeRestrictedTreatment("TEEN", 2, 2);
        f33666d = r5;
        AgeRestrictedTreatment[] r6 = {r3, r4, r5};
        f33667e = r6;
        EnumEntriesKt.a(r6);
    }

    private AgeRestrictedTreatment(String r3, int r4, int r5) {
        super(r3, r4);
        this.f33668a = r5;
    }

    public static AgeRestrictedTreatment[] values() {
        return (AgeRestrictedTreatment[]) f33667e.clone();
    }

    public final int d() {
        return this.f33668a;
    }
}

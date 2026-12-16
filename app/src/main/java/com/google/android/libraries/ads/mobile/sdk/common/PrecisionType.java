package com.google.android.libraries.ads.mobile.sdk.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/PrecisionType;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum PrecisionType extends Enum<PrecisionType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PrecisionType f33730a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PrecisionType f33731b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PrecisionType f33732c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PrecisionType f33733d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ PrecisionType[] f33734e = null;

    static {
        PrecisionType r3 = new PrecisionType("UNKNOWN", 0);
        f33730a = r3;
        PrecisionType r4 = new PrecisionType("ESTIMATED", 1);
        f33731b = r4;
        PrecisionType r5 = new PrecisionType("PUBLISHER_PROVIDED", 2);
        f33732c = r5;
        PrecisionType r6 = new PrecisionType("PRECISE", 3);
        f33733d = r6;
        PrecisionType[] r7 = {r3, r4, r5, r6};
        f33734e = r7;
        EnumEntriesKt.a(r7);
    }

    private PrecisionType(String r3, int r4) {
        super(r3, r4);
    }

    public static PrecisionType[] values() {
        return (PrecisionType[]) f33734e.clone();
    }
}

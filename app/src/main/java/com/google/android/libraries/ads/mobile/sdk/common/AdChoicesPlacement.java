package com.google.android.libraries.ads.mobile.sdk.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005j\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesPlacement;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum AdChoicesPlacement extends Enum<AdChoicesPlacement> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AdChoicesPlacement f33624b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AdChoicesPlacement f33625c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AdChoicesPlacement f33626d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AdChoicesPlacement f33627e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AdChoicesPlacement[] f33628f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33629a;

    static {
        AdChoicesPlacement r3 = new AdChoicesPlacement("TOP_LEFT", 0, 0);
        f33624b = r3;
        AdChoicesPlacement r4 = new AdChoicesPlacement("TOP_RIGHT", 1, 1);
        f33625c = r4;
        AdChoicesPlacement r5 = new AdChoicesPlacement("BOTTOM_RIGHT", 2, 2);
        f33626d = r5;
        AdChoicesPlacement r6 = new AdChoicesPlacement("BOTTOM_LEFT", 3, 3);
        f33627e = r6;
        AdChoicesPlacement[] r7 = {r3, r4, r5, r6};
        f33628f = r7;
        EnumEntriesKt.a(r7);
    }

    private AdChoicesPlacement(String r3, int r4, int r5) {
        super(r3, r4);
        this.f33629a = r5;
    }

    public static AdChoicesPlacement[] values() {
        return (AdChoicesPlacement[]) f33628f.clone();
    }

    public final int d() {
        return this.f33629a;
    }
}

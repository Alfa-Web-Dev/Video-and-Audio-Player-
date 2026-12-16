package com.google.android.libraries.ads.mobile.sdk.pip;

import com.google.android.libraries.ads.mobile.sdk.common.ExperimentalApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@ExperimentalApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPresentationScope;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum PictureInPictureAdPresentationScope extends Enum<PictureInPictureAdPresentationScope> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PictureInPictureAdPresentationScope f33980a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PictureInPictureAdPresentationScope f33981b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ PictureInPictureAdPresentationScope[] f33982c = null;

    static {
        PictureInPictureAdPresentationScope r3 = new PictureInPictureAdPresentationScope("SCREEN", 0);
        f33980a = r3;
        PictureInPictureAdPresentationScope r4 = new PictureInPictureAdPresentationScope("APPLICATION", 1);
        f33981b = r4;
        PictureInPictureAdPresentationScope[] r5 = {r3, r4};
        f33982c = r5;
        EnumEntriesKt.a(r5);
    }

    private PictureInPictureAdPresentationScope(String r3, int r4) {
        super(r3, r4);
    }

    public static PictureInPictureAdPresentationScope[] values() {
        return (PictureInPictureAdPresentationScope[]) f33982c.clone();
    }
}

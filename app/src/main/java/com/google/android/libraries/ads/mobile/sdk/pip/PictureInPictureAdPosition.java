package com.google.android.libraries.ads.mobile.sdk.pip;

import com.google.android.libraries.ads.mobile.sdk.common.ExperimentalApi;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@ExperimentalApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/pip/PictureInPictureAdPosition;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum PictureInPictureAdPosition extends Enum<PictureInPictureAdPosition> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PictureInPictureAdPosition f33974a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PictureInPictureAdPosition f33975b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PictureInPictureAdPosition f33976c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PictureInPictureAdPosition f33977d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PictureInPictureAdPosition f33978e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ PictureInPictureAdPosition[] f33979f = null;

    static {
        PictureInPictureAdPosition r3 = new PictureInPictureAdPosition("DEFAULT", 0);
        f33974a = r3;
        PictureInPictureAdPosition r4 = new PictureInPictureAdPosition("BOTTOM_RIGHT", 1);
        f33975b = r4;
        PictureInPictureAdPosition r5 = new PictureInPictureAdPosition("BOTTOM_LEFT", 2);
        f33976c = r5;
        PictureInPictureAdPosition r6 = new PictureInPictureAdPosition("TOP_LEFT", 3);
        f33977d = r6;
        PictureInPictureAdPosition r7 = new PictureInPictureAdPosition("TOP_RIGHT", 4);
        f33978e = r7;
        PictureInPictureAdPosition[] r8 = {r3, r4, r5, r6, r7};
        f33979f = r8;
        EnumEntriesKt.a(r8);
    }

    private PictureInPictureAdPosition(String r3, int r4) {
        super(r3, r4);
    }

    public static PictureInPictureAdPosition[] values() {
        return (PictureInPictureAdPosition[]) f33979f.clone();
    }
}

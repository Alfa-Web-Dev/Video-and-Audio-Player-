package com.google.android.libraries.ads.mobile.sdk.common;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdFormat;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum AdFormat extends Enum<AdFormat> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AdFormat f33630a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AdFormat f33631b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AdFormat f33632c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AdFormat f33633d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AdFormat f33634e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AdFormat f33635f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AdFormat f33636g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AdFormat f33637h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AdFormat[] f33638i = null;

    static {
        AdFormat r3 = new AdFormat("BANNER", 0);
        f33630a = r3;
        AdFormat r4 = new AdFormat("INTERSTITIAL", 1);
        f33631b = r4;
        AdFormat r5 = new AdFormat("REWARDED", 2);
        f33632c = r5;
        AdFormat r6 = new AdFormat("REWARDED_INTERSTITIAL", 3);
        f33633d = r6;
        AdFormat r7 = new AdFormat(SmartPlaylistEntity.ORIGIN_NATIVE, 4);
        f33634e = r7;
        AdFormat r8 = new AdFormat("APP_OPEN_AD", 5);
        f33635f = r8;
        AdFormat r9 = new AdFormat("ICON", 6);
        f33636g = r9;
        AdFormat r10 = new AdFormat("SWIPEABLE_INTERSTITIAL", 7);
        f33637h = r10;
        AdFormat[] r11 = {r3, r4, r5, r6, r7, r8, r9, r10};
        f33638i = r11;
        EnumEntriesKt.a(r11);
    }

    private AdFormat(String r3, int r4) {
        super(r3, r4);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) f33638i.clone();
    }
}

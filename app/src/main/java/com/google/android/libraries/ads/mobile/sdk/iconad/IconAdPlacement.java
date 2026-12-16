package com.google.android.libraries.ads.mobile.sdk.iconad;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/iconad/IconAdPlacement;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum IconAdPlacement extends Enum<IconAdPlacement> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final IconAdPlacement f33804b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final IconAdPlacement f33805c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final IconAdPlacement f33806d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final IconAdPlacement f33807e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final IconAdPlacement f33808f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final IconAdPlacement f33809g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final IconAdPlacement f33810h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final IconAdPlacement f33811i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final IconAdPlacement f33812j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final IconAdPlacement f33813k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ IconAdPlacement[] f33814l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33815a;

    static {
        IconAdPlacement r3 = new IconAdPlacement("UNSPECIFIED", 0, 1);
        f33804b = r3;
        IconAdPlacement r4 = new IconAdPlacement("BROWSER", 1, 2);
        f33805c = r4;
        IconAdPlacement r5 = new IconAdPlacement("FOLDER", 2, 3);
        f33806d = r5;
        IconAdPlacement r6 = new IconAdPlacement("HOME", 3, 4);
        f33807e = r6;
        IconAdPlacement r7 = new IconAdPlacement("LOCKSCREEN", 4, 5);
        f33808f = r7;
        IconAdPlacement r8 = new IconAdPlacement("MINUS_ONE_SCREEN", 5, 6);
        f33809g = r8;
        IconAdPlacement r9 = new IconAdPlacement("NOTIFICATION", 6, 7);
        f33810h = r9;
        IconAdPlacement r10 = new IconAdPlacement(ViewHierarchyConstants.SEARCH, 7, 8);
        f33811i = r10;
        IconAdPlacement r11 = new IconAdPlacement("SHARE", 8, 9);
        f33812j = r11;
        IconAdPlacement r12 = new IconAdPlacement("STORE", 9, 10);
        f33813k = r12;
        IconAdPlacement[] r13 = {r3, r4, r5, r6, r7, r8, r9, r10, r11, r12};
        f33814l = r13;
        EnumEntriesKt.a(r13);
    }

    private IconAdPlacement(String r3, int r4, int r5) {
        super(r3, r4);
        this.f33815a = r5;
    }

    public static IconAdPlacement[] values() {
        return (IconAdPlacement[]) f33814l.clone();
    }

    public final int d() {
        return this.f33815a;
    }
}

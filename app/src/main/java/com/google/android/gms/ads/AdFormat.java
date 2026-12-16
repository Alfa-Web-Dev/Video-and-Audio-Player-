package com.google.android.gms.ads;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/gms/ads/AdFormat;", "", "BANNER", "INTERSTITIAL", "REWARDED", "REWARDED_INTERSTITIAL", SmartPlaylistEntity.ORIGIN_NATIVE, "UNKNOWN", "APP_OPEN_AD", "SWIPEABLE_INTERSTITIAL", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final enum AdFormat extends Enum<AdFormat> {
    public static final AdFormat APP_OPEN_AD = null;
    public static final AdFormat BANNER = null;
    public static final AdFormat INTERSTITIAL = null;
    public static final AdFormat NATIVE = null;
    public static final AdFormat REWARDED = null;
    public static final AdFormat REWARDED_INTERSTITIAL = null;
    public static final AdFormat SWIPEABLE_INTERSTITIAL = null;
    public static final AdFormat UNKNOWN = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AdFormat[] f33385a = null;

    static {
        AdFormat r3 = new AdFormat("BANNER", 0);
        BANNER = r3;
        AdFormat r4 = new AdFormat("INTERSTITIAL", 1);
        INTERSTITIAL = r4;
        AdFormat r5 = new AdFormat("REWARDED", 2);
        REWARDED = r5;
        AdFormat r6 = new AdFormat("REWARDED_INTERSTITIAL", 3);
        REWARDED_INTERSTITIAL = r6;
        AdFormat r7 = new AdFormat(SmartPlaylistEntity.ORIGIN_NATIVE, 4);
        NATIVE = r7;
        AdFormat r8 = new AdFormat("UNKNOWN", 5);
        UNKNOWN = r8;
        AdFormat r9 = new AdFormat("APP_OPEN_AD", 6);
        APP_OPEN_AD = r9;
        AdFormat r10 = new AdFormat("SWIPEABLE_INTERSTITIAL", 7);
        SWIPEABLE_INTERSTITIAL = r10;
        AdFormat[] r11 = {r3, r4, r5, r6, r7, r8, r9, r10};
        f33385a = r11;
        EnumEntriesKt.a(r11);
    }

    private AdFormat(String r3, int r4) {
        super(r3, r4);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) f33385a.clone();
    }
}

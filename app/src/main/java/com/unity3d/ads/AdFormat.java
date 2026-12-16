package com.unity3d.ads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/AdFormat;", "", "<init>", "(Ljava/lang/String;I)V", "UNSPECIFIED", "INTERSTITIAL", "REWARDED", "BANNER", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AdFormat extends Enum<AdFormat> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AdFormat[] $VALUES = null;
    public static final AdFormat BANNER = null;
    public static final AdFormat INTERSTITIAL = null;
    public static final AdFormat REWARDED = null;
    public static final AdFormat UNSPECIFIED = null;

    private static final /* synthetic */ AdFormat[] $values() {
        return new AdFormat[]{UNSPECIFIED, INTERSTITIAL, REWARDED, BANNER};
    }

    static {
        UNSPECIFIED = new AdFormat("UNSPECIFIED", 0);
        INTERSTITIAL = new AdFormat("INTERSTITIAL", 1);
        REWARDED = new AdFormat("REWARDED", 2);
        BANNER = new AdFormat("BANNER", 3);
        AdFormat[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private AdFormat(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<AdFormat> getEntries() {
        return $ENTRIES;
    }

    public static AdFormat valueOf(String r3) {
        return (AdFormat) Enum.valueOf(AdFormat.class, r3);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) $VALUES.clone();
    }
}

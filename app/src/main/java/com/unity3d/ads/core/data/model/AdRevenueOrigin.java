package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdRevenueOrigin;", "", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC_COLLECTION", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AdRevenueOrigin extends Enum<AdRevenueOrigin> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AdRevenueOrigin[] $VALUES = null;
    public static final AdRevenueOrigin AUTOMATIC_COLLECTION = null;

    private static final /* synthetic */ AdRevenueOrigin[] $values() {
        return new AdRevenueOrigin[]{AUTOMATIC_COLLECTION};
    }

    static {
        AUTOMATIC_COLLECTION = new AdRevenueOrigin("AUTOMATIC_COLLECTION", 0);
        AdRevenueOrigin[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private AdRevenueOrigin(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<AdRevenueOrigin> getEntries() {
        return $ENTRIES;
    }

    public static AdRevenueOrigin valueOf(String r3) {
        return (AdRevenueOrigin) Enum.valueOf(AdRevenueOrigin.class, r3);
    }

    public static AdRevenueOrigin[] values() {
        return (AdRevenueOrigin[]) $VALUES.clone();
    }
}

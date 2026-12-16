package com.iab.omid.library.inmobi.adsession;

import com.facebook.internal.AnalyticsEvents;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum AdSessionContextType extends Enum<AdSessionContextType> {
    private static final /* synthetic */ AdSessionContextType[] $VALUES = null;
    public static final AdSessionContextType HTML = null;
    public static final AdSessionContextType JAVASCRIPT = null;
    public static final AdSessionContextType NATIVE = null;
    private final String typeString;

    private static /* synthetic */ AdSessionContextType[] $values() {
        return new AdSessionContextType[]{HTML, NATIVE, JAVASCRIPT};
    }

    static {
        HTML = new AdSessionContextType("HTML", 0, "html");
        NATIVE = new AdSessionContextType(SmartPlaylistEntity.ORIGIN_NATIVE, 1, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        JAVASCRIPT = new AdSessionContextType("JAVASCRIPT", 2, "javascript");
        $VALUES = $values();
    }

    private AdSessionContextType(String r3, int r4, String r5) {
        super(r3, r4);
        this.typeString = r5;
    }

    public static AdSessionContextType valueOf(String r3) {
        return (AdSessionContextType) Enum.valueOf(AdSessionContextType.class, r3);
    }

    public static AdSessionContextType[] values() {
        return (AdSessionContextType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.typeString;
    }
}

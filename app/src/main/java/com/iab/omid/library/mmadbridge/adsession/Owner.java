package com.iab.omid.library.mmadbridge.adsession;

import com.facebook.internal.AnalyticsEvents;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum Owner extends Enum<Owner> {
    private static final /* synthetic */ Owner[] $VALUES = null;
    public static final Owner JAVASCRIPT = null;
    public static final Owner NATIVE = null;
    public static final Owner NONE = null;
    private final String owner;

    static {
        Owner r3 = new Owner(SmartPlaylistEntity.ORIGIN_NATIVE, 0, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        NATIVE = r3;
        Owner r4 = new Owner("JAVASCRIPT", 1, "javascript");
        JAVASCRIPT = r4;
        Owner r5 = new Owner(ListAdTypeShortCode.NONE, 2, "none");
        NONE = r5;
        $VALUES = new Owner[]{r3, r4, r5};
    }

    private Owner(String r3, int r4, String r5) {
        super(r3, r4);
        this.owner = r5;
    }

    public static Owner valueOf(String r3) {
        return (Owner) Enum.valueOf(Owner.class, r3);
    }

    public static Owner[] values() {
        return (Owner[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.owner;
    }
}

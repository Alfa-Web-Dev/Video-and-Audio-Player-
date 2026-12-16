package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdObjectState;", "", "<init>", "(Ljava/lang/String;I)V", "INIT", "LOADED", "SHOWING", "EXPIRED", "COMPLETED", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AdObjectState extends Enum<AdObjectState> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AdObjectState[] $VALUES = null;
    public static final AdObjectState COMPLETED = null;
    public static final AdObjectState EXPIRED = null;
    public static final AdObjectState INIT = null;
    public static final AdObjectState LOADED = null;
    public static final AdObjectState SHOWING = null;

    private static final /* synthetic */ AdObjectState[] $values() {
        return new AdObjectState[]{INIT, LOADED, SHOWING, EXPIRED, COMPLETED};
    }

    static {
        INIT = new AdObjectState("INIT", 0);
        LOADED = new AdObjectState("LOADED", 1);
        SHOWING = new AdObjectState("SHOWING", 2);
        EXPIRED = new AdObjectState("EXPIRED", 3);
        COMPLETED = new AdObjectState("COMPLETED", 4);
        AdObjectState[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private AdObjectState(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<AdObjectState> getEntries() {
        return $ENTRIES;
    }

    public static AdObjectState valueOf(String r3) {
        return (AdObjectState) Enum.valueOf(AdObjectState.class, r3);
    }

    public static AdObjectState[] values() {
        return (AdObjectState[]) $VALUES.clone();
    }
}

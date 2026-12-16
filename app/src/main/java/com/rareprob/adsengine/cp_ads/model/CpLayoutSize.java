package com.rareprob.adsengine.cp_ads.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/rareprob/adsengine/cp_ads/model/CpLayoutSize;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "COMPACT", "MEDIUM", "LARGE", "ads-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CpLayoutSize extends Enum<CpLayoutSize> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ CpLayoutSize[] $VALUES = null;
    public static final CpLayoutSize AUTO = null;
    public static final CpLayoutSize COMPACT = null;
    public static final CpLayoutSize LARGE = null;
    public static final CpLayoutSize MEDIUM = null;

    private static final /* synthetic */ CpLayoutSize[] $values() {
        return new CpLayoutSize[]{AUTO, COMPACT, MEDIUM, LARGE};
    }

    static {
        AUTO = new CpLayoutSize("AUTO", 0);
        COMPACT = new CpLayoutSize("COMPACT", 1);
        MEDIUM = new CpLayoutSize("MEDIUM", 2);
        LARGE = new CpLayoutSize("LARGE", 3);
        CpLayoutSize[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private CpLayoutSize(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<CpLayoutSize> getEntries() {
        return $ENTRIES;
    }

    public static CpLayoutSize valueOf(String r3) {
        return (CpLayoutSize) Enum.valueOf(CpLayoutSize.class, r3);
    }

    public static CpLayoutSize[] values() {
        return (CpLayoutSize[]) $VALUES.clone();
    }
}

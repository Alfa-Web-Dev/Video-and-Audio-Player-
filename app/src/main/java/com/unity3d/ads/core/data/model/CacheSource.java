package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/core/data/model/CacheSource;", "", "<init>", "(Ljava/lang/String;I)V", "LOCAL", "REMOTE", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CacheSource extends Enum<CacheSource> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ CacheSource[] $VALUES = null;
    public static final CacheSource LOCAL = null;
    public static final CacheSource REMOTE = null;

    private static final /* synthetic */ CacheSource[] $values() {
        return new CacheSource[]{LOCAL, REMOTE};
    }

    static {
        LOCAL = new CacheSource("LOCAL", 0);
        REMOTE = new CacheSource("REMOTE", 1);
        CacheSource[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private CacheSource(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<CacheSource> getEntries() {
        return $ENTRIES;
    }

    public static CacheSource valueOf(String r3) {
        return (CacheSource) Enum.valueOf(CacheSource.class, r3);
    }

    public static CacheSource[] values() {
        return (CacheSource[]) $VALUES.clone();
    }
}

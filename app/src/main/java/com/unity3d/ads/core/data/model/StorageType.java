package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/core/data/model/StorageType;", "", "<init>", "(Ljava/lang/String;I)V", "EXTERNAL", "INTERNAL", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum StorageType extends Enum<StorageType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ StorageType[] $VALUES = null;
    public static final StorageType EXTERNAL = null;
    public static final StorageType INTERNAL = null;

    private static final /* synthetic */ StorageType[] $values() {
        return new StorageType[]{EXTERNAL, INTERNAL};
    }

    static {
        EXTERNAL = new StorageType("EXTERNAL", 0);
        INTERNAL = new StorageType("INTERNAL", 1);
        StorageType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private StorageType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<StorageType> getEntries() {
        return $ENTRIES;
    }

    public static StorageType valueOf(String r3) {
        return (StorageType) Enum.valueOf(StorageType.class, r3);
    }

    public static StorageType[] values() {
        return (StorageType[]) $VALUES.clone();
    }
}

package com.unity3d.services.core.network.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/unity3d/services/core/network/model/BodyType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "STRING", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum BodyType extends Enum<BodyType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ BodyType[] $VALUES = null;
    public static final BodyType STRING = null;
    public static final BodyType UNKNOWN = null;

    private static final /* synthetic */ BodyType[] $values() {
        return new BodyType[]{UNKNOWN, STRING};
    }

    static {
        UNKNOWN = new BodyType("UNKNOWN", 0);
        STRING = new BodyType("STRING", 1);
        BodyType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private BodyType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<BodyType> getEntries() {
        return $ENTRIES;
    }

    public static BodyType valueOf(String r3) {
        return (BodyType) Enum.valueOf(BodyType.class, r3);
    }

    public static BodyType[] values() {
        return (BodyType[]) $VALUES.clone();
    }
}

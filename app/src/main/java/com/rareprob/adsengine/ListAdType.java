package com.rareprob.adsengine;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/rareprob/adsengine/ListAdType;", "", "<init>", "(Ljava/lang/String;I)V", SmartPlaylistEntity.ORIGIN_NATIVE, "BANNER", ListAdTypeShortCode.NONE, "ads-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ListAdType extends Enum<ListAdType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ ListAdType[] $VALUES = null;
    public static final ListAdType BANNER = null;
    public static final ListAdType NATIVE = null;
    public static final ListAdType NONE = null;

    private static final /* synthetic */ ListAdType[] $values() {
        return new ListAdType[]{NATIVE, BANNER, NONE};
    }

    static {
        NATIVE = new ListAdType(SmartPlaylistEntity.ORIGIN_NATIVE, 0);
        BANNER = new ListAdType("BANNER", 1);
        NONE = new ListAdType(ListAdTypeShortCode.NONE, 2);
        ListAdType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private ListAdType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<ListAdType> getEntries() {
        return $ENTRIES;
    }

    public static ListAdType valueOf(String r3) {
        return (ListAdType) Enum.valueOf(ListAdType.class, r3);
    }

    public static ListAdType[] values() {
        return (ListAdType[]) $VALUES.clone();
    }
}

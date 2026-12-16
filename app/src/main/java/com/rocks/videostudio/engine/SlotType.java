package com.rocks.videostudio.engine;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/videostudio/engine/SlotType;", "", "<init>", "(Ljava/lang/String;I)V", SmartPlaylistEntity.FIXED_TYPE_VIDEO, "PHOTO", SmartPlaylistEntity.FIXED_TYPE_MIXED, "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SlotType extends Enum<SlotType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ SlotType[] $VALUES = null;
    public static final SlotType MIXED = null;
    public static final SlotType PHOTO = null;
    public static final SlotType VIDEO = null;

    private static final /* synthetic */ SlotType[] $values() {
        return new SlotType[]{VIDEO, PHOTO, MIXED};
    }

    static {
        VIDEO = new SlotType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 0);
        PHOTO = new SlotType("PHOTO", 1);
        MIXED = new SlotType(SmartPlaylistEntity.FIXED_TYPE_MIXED, 2);
        SlotType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private SlotType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<SlotType> getEntries() {
        return $ENTRIES;
    }

    public static SlotType valueOf(String r3) {
        return (SlotType) Enum.valueOf(SlotType.class, r3);
    }

    public static SlotType[] values() {
        return (SlotType[]) $VALUES.clone();
    }
}

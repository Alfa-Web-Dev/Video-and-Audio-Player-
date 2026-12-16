package com.rocks.smartplaylist.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/rocks/smartplaylist/data/SmartPlaylistType;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY", SmartPlaylistEntity.FIXED_TYPE_VIDEO, SmartPlaylistEntity.FIXED_TYPE_MUSIC, SmartPlaylistEntity.FIXED_TYPE_MIXED, "Companion", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SmartPlaylistType extends Enum<SmartPlaylistType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ SmartPlaylistType[] $VALUES = null;

    @NotNull
    public static final Companion Companion = null;
    public static final SmartPlaylistType EMPTY = null;
    public static final SmartPlaylistType MIXED = null;
    public static final SmartPlaylistType MUSIC = null;
    public static final SmartPlaylistType VIDEO = null;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/rocks/smartplaylist/data/SmartPlaylistType$Companion;", "", "<init>", "()V", "of", "Lcom/rocks/smartplaylist/data/SmartPlaylistType;", "videoCount", "", "audioCount", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SmartPlaylistType of(int r3, int r4) {
            if (r3 <= 0) goto L6;
            if (r4 <= 0) goto L6;
            return SmartPlaylistType.MIXED;
        L6:
            if (r3 > 0) goto L8;
            if (r4 <= 0) goto L13;
            return SmartPlaylistType.MUSIC;
        L13:
            return SmartPlaylistType.EMPTY;
        L8:
            return SmartPlaylistType.VIDEO;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ SmartPlaylistType[] $values() {
        return new SmartPlaylistType[]{EMPTY, VIDEO, MUSIC, MIXED};
    }

    static {
        EMPTY = new SmartPlaylistType("EMPTY", 0);
        VIDEO = new SmartPlaylistType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 1);
        MUSIC = new SmartPlaylistType(SmartPlaylistEntity.FIXED_TYPE_MUSIC, 2);
        MIXED = new SmartPlaylistType(SmartPlaylistEntity.FIXED_TYPE_MIXED, 3);
        SmartPlaylistType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
        Companion = new Companion(null);
    }

    private SmartPlaylistType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<SmartPlaylistType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    @NotNull
    public static final SmartPlaylistType of(int r3, int r4) {
        return Companion.of(r3, r4);
    }

    public static SmartPlaylistType valueOf(String r3) {
        return (SmartPlaylistType) Enum.valueOf(SmartPlaylistType.class, r3);
    }

    public static SmartPlaylistType[] values() {
        return (SmartPlaylistType[]) $VALUES.clone();
    }
}

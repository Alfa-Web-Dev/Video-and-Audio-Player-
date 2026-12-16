package com.rocks.smartplaylist.data;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/rocks/smartplaylist/data/MediaType;", "", "<init>", "(Ljava/lang/String;I)V", SmartPlaylistEntity.FIXED_TYPE_VIDEO, "AUDIO", "Companion", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MediaType extends Enum<MediaType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ MediaType[] $VALUES = null;
    public static final MediaType AUDIO = null;

    @NotNull
    public static final Companion Companion = null;
    public static final MediaType VIDEO = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/smartplaylist/data/MediaType$Companion;", "", "<init>", "()V", TypedValues.TransitionType.S_FROM, "Lcom/rocks/smartplaylist/data/MediaType;", "raw", "", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MediaType from(@Nullable String r3) {
            if (Intrinsics.c("AUDIO", r3) == false) goto L7;
            return MediaType.AUDIO;
        L7:
            return MediaType.VIDEO;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ MediaType[] $values() {
        return new MediaType[]{VIDEO, AUDIO};
    }

    static {
        VIDEO = new MediaType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 0);
        AUDIO = new MediaType("AUDIO", 1);
        MediaType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
        Companion = new Companion(null);
    }

    private MediaType(String r3, int r4) {
        super(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final MediaType from(@Nullable String r3) {
        return Companion.from(r3);
    }

    @NotNull
    public static EnumEntries<MediaType> getEntries() {
        return $ENTRIES;
    }

    public static MediaType valueOf(String r3) {
        return (MediaType) Enum.valueOf(MediaType.class, r3);
    }

    public static MediaType[] values() {
        return (MediaType[]) $VALUES.clone();
    }
}

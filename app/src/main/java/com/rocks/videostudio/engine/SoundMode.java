package com.rocks.videostudio.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/rocks/videostudio/engine/SoundMode;", "", "<init>", "(Ljava/lang/String;I)V", "TEMPLATE_MUSIC", "LIBRARY_MUSIC", "DEVICE_MUSIC", "ORIGINAL", "MUTE", "video_studio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SoundMode extends Enum<SoundMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ SoundMode[] $VALUES = null;
    public static final SoundMode DEVICE_MUSIC = null;
    public static final SoundMode LIBRARY_MUSIC = null;
    public static final SoundMode MUTE = null;
    public static final SoundMode ORIGINAL = null;
    public static final SoundMode TEMPLATE_MUSIC = null;

    private static final /* synthetic */ SoundMode[] $values() {
        return new SoundMode[]{TEMPLATE_MUSIC, LIBRARY_MUSIC, DEVICE_MUSIC, ORIGINAL, MUTE};
    }

    static {
        TEMPLATE_MUSIC = new SoundMode("TEMPLATE_MUSIC", 0);
        LIBRARY_MUSIC = new SoundMode("LIBRARY_MUSIC", 1);
        DEVICE_MUSIC = new SoundMode("DEVICE_MUSIC", 2);
        ORIGINAL = new SoundMode("ORIGINAL", 3);
        MUTE = new SoundMode("MUTE", 4);
        SoundMode[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private SoundMode(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<SoundMode> getEntries() {
        return $ENTRIES;
    }

    public static SoundMode valueOf(String r3) {
        return (SoundMode) Enum.valueOf(SoundMode.class, r3);
    }

    public static SoundMode[] values() {
        return (SoundMode[]) $VALUES.clone();
    }
}

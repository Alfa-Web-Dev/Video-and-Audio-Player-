package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/themelibrary/customization/QuickAccessShortcut;", "", "<init>", "(Ljava/lang/String;I)V", "GAME", "DOWNLOADS", "CLEANER", "DUPLICATES", "PRIVATE_VIDEOS", "THEMES", "TRASH", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum QuickAccessShortcut extends Enum<QuickAccessShortcut> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ QuickAccessShortcut[] $VALUES = null;
    public static final QuickAccessShortcut CLEANER = null;
    public static final QuickAccessShortcut DOWNLOADS = null;
    public static final QuickAccessShortcut DUPLICATES = null;
    public static final QuickAccessShortcut GAME = null;
    public static final QuickAccessShortcut PRIVATE_VIDEOS = null;
    public static final QuickAccessShortcut THEMES = null;
    public static final QuickAccessShortcut TRASH = null;

    private static final /* synthetic */ QuickAccessShortcut[] $values() {
        return new QuickAccessShortcut[]{GAME, DOWNLOADS, CLEANER, DUPLICATES, PRIVATE_VIDEOS, THEMES, TRASH};
    }

    static {
        GAME = new QuickAccessShortcut("GAME", 0);
        DOWNLOADS = new QuickAccessShortcut("DOWNLOADS", 1);
        CLEANER = new QuickAccessShortcut("CLEANER", 2);
        DUPLICATES = new QuickAccessShortcut("DUPLICATES", 3);
        PRIVATE_VIDEOS = new QuickAccessShortcut("PRIVATE_VIDEOS", 4);
        THEMES = new QuickAccessShortcut("THEMES", 5);
        TRASH = new QuickAccessShortcut("TRASH", 6);
        QuickAccessShortcut[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private QuickAccessShortcut(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<QuickAccessShortcut> getEntries() {
        return $ENTRIES;
    }

    public static QuickAccessShortcut valueOf(String r3) {
        return (QuickAccessShortcut) Enum.valueOf(QuickAccessShortcut.class, r3);
    }

    public static QuickAccessShortcut[] values() {
        return (QuickAccessShortcut[]) $VALUES.clone();
    }
}

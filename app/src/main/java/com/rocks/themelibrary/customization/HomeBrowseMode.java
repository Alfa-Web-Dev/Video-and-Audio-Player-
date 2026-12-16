package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/themelibrary/customization/HomeBrowseMode;", "", "<init>", "(Ljava/lang/String;I)V", "FOLDERS", "ALL_VIDEOS", "EXPANDED", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum HomeBrowseMode extends Enum<HomeBrowseMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ HomeBrowseMode[] $VALUES = null;
    public static final HomeBrowseMode ALL_VIDEOS = null;
    public static final HomeBrowseMode EXPANDED = null;
    public static final HomeBrowseMode FOLDERS = null;

    private static final /* synthetic */ HomeBrowseMode[] $values() {
        return new HomeBrowseMode[]{FOLDERS, ALL_VIDEOS, EXPANDED};
    }

    static {
        FOLDERS = new HomeBrowseMode("FOLDERS", 0);
        ALL_VIDEOS = new HomeBrowseMode("ALL_VIDEOS", 1);
        EXPANDED = new HomeBrowseMode("EXPANDED", 2);
        HomeBrowseMode[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private HomeBrowseMode(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<HomeBrowseMode> getEntries() {
        return $ENTRIES;
    }

    public static HomeBrowseMode valueOf(String r3) {
        return (HomeBrowseMode) Enum.valueOf(HomeBrowseMode.class, r3);
    }

    public static HomeBrowseMode[] values() {
        return (HomeBrowseMode[]) $VALUES.clone();
    }
}

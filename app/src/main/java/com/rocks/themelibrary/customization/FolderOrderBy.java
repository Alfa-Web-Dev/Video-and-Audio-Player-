package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/themelibrary/customization/FolderOrderBy;", "", "<init>", "(Ljava/lang/String;I)V", "NAME", "RECENT", "VIDEO_COUNT", "SIZE", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum FolderOrderBy extends Enum<FolderOrderBy> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ FolderOrderBy[] $VALUES = null;
    public static final FolderOrderBy NAME = null;
    public static final FolderOrderBy RECENT = null;
    public static final FolderOrderBy SIZE = null;
    public static final FolderOrderBy VIDEO_COUNT = null;

    private static final /* synthetic */ FolderOrderBy[] $values() {
        return new FolderOrderBy[]{NAME, RECENT, VIDEO_COUNT, SIZE};
    }

    static {
        NAME = new FolderOrderBy("NAME", 0);
        RECENT = new FolderOrderBy("RECENT", 1);
        VIDEO_COUNT = new FolderOrderBy("VIDEO_COUNT", 2);
        SIZE = new FolderOrderBy("SIZE", 3);
        FolderOrderBy[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private FolderOrderBy(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<FolderOrderBy> getEntries() {
        return $ENTRIES;
    }

    public static FolderOrderBy valueOf(String r3) {
        return (FolderOrderBy) Enum.valueOf(FolderOrderBy.class, r3);
    }

    public static FolderOrderBy[] values() {
        return (FolderOrderBy[]) $VALUES.clone();
    }
}

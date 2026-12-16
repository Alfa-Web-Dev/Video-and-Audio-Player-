package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/themelibrary/customization/HomeSectionId;", "", "<init>", "(Ljava/lang/String;I)V", "GAME", "CONTINUE_WATCHING", "QUICK_ACCESS", "LIBRARY", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum HomeSectionId extends Enum<HomeSectionId> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ HomeSectionId[] $VALUES = null;
    public static final HomeSectionId CONTINUE_WATCHING = null;
    public static final HomeSectionId GAME = null;
    public static final HomeSectionId LIBRARY = null;
    public static final HomeSectionId QUICK_ACCESS = null;

    private static final /* synthetic */ HomeSectionId[] $values() {
        return new HomeSectionId[]{GAME, CONTINUE_WATCHING, QUICK_ACCESS, LIBRARY};
    }

    static {
        GAME = new HomeSectionId("GAME", 0);
        CONTINUE_WATCHING = new HomeSectionId("CONTINUE_WATCHING", 1);
        QUICK_ACCESS = new HomeSectionId("QUICK_ACCESS", 2);
        LIBRARY = new HomeSectionId("LIBRARY", 3);
        HomeSectionId[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private HomeSectionId(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<HomeSectionId> getEntries() {
        return $ENTRIES;
    }

    public static HomeSectionId valueOf(String r3) {
        return (HomeSectionId) Enum.valueOf(HomeSectionId.class, r3);
    }

    public static HomeSectionId[] values() {
        return (HomeSectionId[]) $VALUES.clone();
    }
}

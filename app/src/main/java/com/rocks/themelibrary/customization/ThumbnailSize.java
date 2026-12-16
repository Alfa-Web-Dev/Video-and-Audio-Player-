package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/rocks/themelibrary/customization/ThumbnailSize;", "", "<init>", "(Ljava/lang/String;I)V", "SMALL", "MEDIUM", "LARGE", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ThumbnailSize extends Enum<ThumbnailSize> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ ThumbnailSize[] $VALUES = null;
    public static final ThumbnailSize LARGE = null;
    public static final ThumbnailSize MEDIUM = null;
    public static final ThumbnailSize SMALL = null;

    private static final /* synthetic */ ThumbnailSize[] $values() {
        return new ThumbnailSize[]{SMALL, MEDIUM, LARGE};
    }

    static {
        SMALL = new ThumbnailSize("SMALL", 0);
        MEDIUM = new ThumbnailSize("MEDIUM", 1);
        LARGE = new ThumbnailSize("LARGE", 2);
        ThumbnailSize[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private ThumbnailSize(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<ThumbnailSize> getEntries() {
        return $ENTRIES;
    }

    public static ThumbnailSize valueOf(String r3) {
        return (ThumbnailSize) Enum.valueOf(ThumbnailSize.class, r3);
    }

    public static ThumbnailSize[] values() {
        return (ThumbnailSize[]) $VALUES.clone();
    }
}

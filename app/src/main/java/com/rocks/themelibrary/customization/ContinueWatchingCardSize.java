package com.rocks.themelibrary.customization;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/rocks/themelibrary/customization/ContinueWatchingCardSize;", "", "<init>", "(Ljava/lang/String;I)V", "COMPACT", "COMFORTABLE", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ContinueWatchingCardSize extends Enum<ContinueWatchingCardSize> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ ContinueWatchingCardSize[] $VALUES = null;
    public static final ContinueWatchingCardSize COMFORTABLE = null;
    public static final ContinueWatchingCardSize COMPACT = null;

    private static final /* synthetic */ ContinueWatchingCardSize[] $values() {
        return new ContinueWatchingCardSize[]{COMPACT, COMFORTABLE};
    }

    static {
        COMPACT = new ContinueWatchingCardSize("COMPACT", 0);
        COMFORTABLE = new ContinueWatchingCardSize("COMFORTABLE", 1);
        ContinueWatchingCardSize[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private ContinueWatchingCardSize(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<ContinueWatchingCardSize> getEntries() {
        return $ENTRIES;
    }

    public static ContinueWatchingCardSize valueOf(String r3) {
        return (ContinueWatchingCardSize) Enum.valueOf(ContinueWatchingCardSize.class, r3);
    }

    public static ContinueWatchingCardSize[] values() {
        return (ContinueWatchingCardSize[]) $VALUES.clone();
    }
}

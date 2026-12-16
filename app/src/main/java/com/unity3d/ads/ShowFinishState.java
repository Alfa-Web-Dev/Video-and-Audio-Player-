package com.unity3d.ads;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/ShowFinishState;", "", "<init>", "(Ljava/lang/String;I)V", "SKIPPED", "COMPLETED", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ShowFinishState extends Enum<ShowFinishState> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ ShowFinishState[] $VALUES = null;
    public static final ShowFinishState COMPLETED = null;
    public static final ShowFinishState SKIPPED = null;

    private static final /* synthetic */ ShowFinishState[] $values() {
        return new ShowFinishState[]{SKIPPED, COMPLETED};
    }

    static {
        SKIPPED = new ShowFinishState("SKIPPED", 0);
        COMPLETED = new ShowFinishState("COMPLETED", 1);
        ShowFinishState[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private ShowFinishState(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<ShowFinishState> getEntries() {
        return $ENTRIES;
    }

    public static ShowFinishState valueOf(String r3) {
        return (ShowFinishState) Enum.valueOf(ShowFinishState.class, r3);
    }

    public static ShowFinishState[] values() {
        return (ShowFinishState[]) $VALUES.clone();
    }
}

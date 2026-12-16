package com.rareprob.adsengine;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000b"}, d2 = {"Lcom/rareprob/adsengine/AdTargetPosition;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER", "FIRST_VISIBLE", "LAST_VISIBLE", "calculateTargetPosition", "", "firstVisiblePos", "lastVisiblePos", "ads-engine_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AdTargetPosition extends Enum<AdTargetPosition> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ AdTargetPosition[] $VALUES = null;
    public static final AdTargetPosition CENTER = null;
    public static final AdTargetPosition FIRST_VISIBLE = null;
    public static final AdTargetPosition LAST_VISIBLE = null;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[AdTargetPosition.values().length];
            r3[AdTargetPosition.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[AdTargetPosition.FIRST_VISIBLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[AdTargetPosition.LAST_VISIBLE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r3;
        }
    }

    private static final /* synthetic */ AdTargetPosition[] $values() {
        return new AdTargetPosition[]{CENTER, FIRST_VISIBLE, LAST_VISIBLE};
    }

    static {
        CENTER = new AdTargetPosition("CENTER", 0);
        FIRST_VISIBLE = new AdTargetPosition("FIRST_VISIBLE", 1);
        LAST_VISIBLE = new AdTargetPosition("LAST_VISIBLE", 2);
        AdTargetPosition[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private AdTargetPosition(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<AdTargetPosition> getEntries() {
        return $ENTRIES;
    }

    public static AdTargetPosition valueOf(String r3) {
        return (AdTargetPosition) Enum.valueOf(AdTargetPosition.class, r3);
    }

    public static AdTargetPosition[] values() {
        return (AdTargetPosition[]) $VALUES.clone();
    }

    public final int calculateTargetPosition(int r4, int r5) {
        if (r4 < 0) goto L17;
        if (r5 < 0) goto L19;
        int r3 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (r3 == 1) goto L16;
        if (r3 != 2) goto L9;
        return r4;
    L9:
        if (r3 != 3) goto L13;
        return r5 - 1;
    L13:
        throw new NoWhenBranchMatchedException();
    L16:
        return (r4 + r5) / 2;
    L19:
        return 0;
    L17:
        return 0;
    }
}

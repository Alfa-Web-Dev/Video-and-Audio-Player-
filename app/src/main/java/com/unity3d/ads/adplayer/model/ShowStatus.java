package com.unity3d.ads.adplayer.model;

import com.google.android.gms.cast.MediaError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/unity3d/ads/adplayer/model/ShowStatus;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "SKIPPED", MediaError.ERROR_TYPE_ERROR, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ShowStatus extends Enum<ShowStatus> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ ShowStatus[] $VALUES = null;
    public static final ShowStatus COMPLETED = null;
    public static final ShowStatus ERROR = null;
    public static final ShowStatus SKIPPED = null;

    private static final /* synthetic */ ShowStatus[] $values() {
        return new ShowStatus[]{COMPLETED, SKIPPED, ERROR};
    }

    static {
        COMPLETED = new ShowStatus("COMPLETED", 0);
        SKIPPED = new ShowStatus("SKIPPED", 1);
        ERROR = new ShowStatus(MediaError.ERROR_TYPE_ERROR, 2);
        ShowStatus[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private ShowStatus(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<ShowStatus> getEntries() {
        return $ENTRIES;
    }

    public static ShowStatus valueOf(String r3) {
        return (ShowStatus) Enum.valueOf(ShowStatus.class, r3);
    }

    public static ShowStatus[] values() {
        return (ShowStatus[]) $VALUES.clone();
    }
}

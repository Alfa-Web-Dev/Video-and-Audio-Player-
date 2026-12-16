package com.unity3d.services.ads.offerwall;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/unity3d/services/ads/offerwall/OfferwallEvent;", "", "<init>", "(Ljava/lang/String;I)V", "REQUEST_SUCCESS", "REQUEST_FAILED", "ON_CONTENT_READY", "ON_CONTENT_SHOW", "ON_CONTENT_DISMISS", "SHOW_FAILED", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum OfferwallEvent extends Enum<OfferwallEvent> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ OfferwallEvent[] $VALUES = null;
    public static final OfferwallEvent ON_CONTENT_DISMISS = null;
    public static final OfferwallEvent ON_CONTENT_READY = null;
    public static final OfferwallEvent ON_CONTENT_SHOW = null;
    public static final OfferwallEvent REQUEST_FAILED = null;
    public static final OfferwallEvent REQUEST_SUCCESS = null;
    public static final OfferwallEvent SHOW_FAILED = null;

    private static final /* synthetic */ OfferwallEvent[] $values() {
        return new OfferwallEvent[]{REQUEST_SUCCESS, REQUEST_FAILED, ON_CONTENT_READY, ON_CONTENT_SHOW, ON_CONTENT_DISMISS, SHOW_FAILED};
    }

    static {
        REQUEST_SUCCESS = new OfferwallEvent("REQUEST_SUCCESS", 0);
        REQUEST_FAILED = new OfferwallEvent("REQUEST_FAILED", 1);
        ON_CONTENT_READY = new OfferwallEvent("ON_CONTENT_READY", 2);
        ON_CONTENT_SHOW = new OfferwallEvent("ON_CONTENT_SHOW", 3);
        ON_CONTENT_DISMISS = new OfferwallEvent("ON_CONTENT_DISMISS", 4);
        SHOW_FAILED = new OfferwallEvent("SHOW_FAILED", 5);
        OfferwallEvent[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private OfferwallEvent(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<OfferwallEvent> getEntries() {
        return $ENTRIES;
    }

    public static OfferwallEvent valueOf(String r3) {
        return (OfferwallEvent) Enum.valueOf(OfferwallEvent.class, r3);
    }

    public static OfferwallEvent[] values() {
        return (OfferwallEvent[]) $VALUES.clone();
    }
}

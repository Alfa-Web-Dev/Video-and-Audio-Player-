package com.unity3d.services.store;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/unity3d/services/store/StoreEvent;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZATION_REQUEST_RESULT", "INITIALIZATION_REQUEST_FAILED", "DISCONNECTED_RESULT", "PURCHASES_ON_RESUME_RESULT", "PURCHASES_ON_RESUME_ERROR", "PURCHASES_UPDATED_RESULT", "PURCHASES_UPDATED_ERROR", "PURCHASES_REQUEST_RESULT", "PURCHASES_REQUEST_ERROR", "PURCHASE_HISTORY_LIST_REQUEST_RESULT", "PURCHASE_HISTORY_LIST_REQUEST_ERROR", "SKU_DETAILS_LIST_REQUEST_RESULT", "SKU_DETAILS_LIST_REQUEST_ERROR", "IS_FEATURE_SUPPORTED_REQUEST_RESULT", "IS_FEATURE_SUPPORTED_REQUEST_ERROR", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum StoreEvent extends Enum<StoreEvent> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ StoreEvent[] $VALUES = null;
    public static final StoreEvent DISCONNECTED_RESULT = null;
    public static final StoreEvent INITIALIZATION_REQUEST_FAILED = null;
    public static final StoreEvent INITIALIZATION_REQUEST_RESULT = null;
    public static final StoreEvent IS_FEATURE_SUPPORTED_REQUEST_ERROR = null;
    public static final StoreEvent IS_FEATURE_SUPPORTED_REQUEST_RESULT = null;
    public static final StoreEvent PURCHASES_ON_RESUME_ERROR = null;
    public static final StoreEvent PURCHASES_ON_RESUME_RESULT = null;
    public static final StoreEvent PURCHASES_REQUEST_ERROR = null;
    public static final StoreEvent PURCHASES_REQUEST_RESULT = null;
    public static final StoreEvent PURCHASES_UPDATED_ERROR = null;
    public static final StoreEvent PURCHASES_UPDATED_RESULT = null;
    public static final StoreEvent PURCHASE_HISTORY_LIST_REQUEST_ERROR = null;
    public static final StoreEvent PURCHASE_HISTORY_LIST_REQUEST_RESULT = null;
    public static final StoreEvent SKU_DETAILS_LIST_REQUEST_ERROR = null;
    public static final StoreEvent SKU_DETAILS_LIST_REQUEST_RESULT = null;

    private static final /* synthetic */ StoreEvent[] $values() {
        return new StoreEvent[]{INITIALIZATION_REQUEST_RESULT, INITIALIZATION_REQUEST_FAILED, DISCONNECTED_RESULT, PURCHASES_ON_RESUME_RESULT, PURCHASES_ON_RESUME_ERROR, PURCHASES_UPDATED_RESULT, PURCHASES_UPDATED_ERROR, PURCHASES_REQUEST_RESULT, PURCHASES_REQUEST_ERROR, PURCHASE_HISTORY_LIST_REQUEST_RESULT, PURCHASE_HISTORY_LIST_REQUEST_ERROR, SKU_DETAILS_LIST_REQUEST_RESULT, SKU_DETAILS_LIST_REQUEST_ERROR, IS_FEATURE_SUPPORTED_REQUEST_RESULT, IS_FEATURE_SUPPORTED_REQUEST_ERROR};
    }

    static {
        INITIALIZATION_REQUEST_RESULT = new StoreEvent("INITIALIZATION_REQUEST_RESULT", 0);
        INITIALIZATION_REQUEST_FAILED = new StoreEvent("INITIALIZATION_REQUEST_FAILED", 1);
        DISCONNECTED_RESULT = new StoreEvent("DISCONNECTED_RESULT", 2);
        PURCHASES_ON_RESUME_RESULT = new StoreEvent("PURCHASES_ON_RESUME_RESULT", 3);
        PURCHASES_ON_RESUME_ERROR = new StoreEvent("PURCHASES_ON_RESUME_ERROR", 4);
        PURCHASES_UPDATED_RESULT = new StoreEvent("PURCHASES_UPDATED_RESULT", 5);
        PURCHASES_UPDATED_ERROR = new StoreEvent("PURCHASES_UPDATED_ERROR", 6);
        PURCHASES_REQUEST_RESULT = new StoreEvent("PURCHASES_REQUEST_RESULT", 7);
        PURCHASES_REQUEST_ERROR = new StoreEvent("PURCHASES_REQUEST_ERROR", 8);
        PURCHASE_HISTORY_LIST_REQUEST_RESULT = new StoreEvent("PURCHASE_HISTORY_LIST_REQUEST_RESULT", 9);
        PURCHASE_HISTORY_LIST_REQUEST_ERROR = new StoreEvent("PURCHASE_HISTORY_LIST_REQUEST_ERROR", 10);
        SKU_DETAILS_LIST_REQUEST_RESULT = new StoreEvent("SKU_DETAILS_LIST_REQUEST_RESULT", 11);
        SKU_DETAILS_LIST_REQUEST_ERROR = new StoreEvent("SKU_DETAILS_LIST_REQUEST_ERROR", 12);
        IS_FEATURE_SUPPORTED_REQUEST_RESULT = new StoreEvent("IS_FEATURE_SUPPORTED_REQUEST_RESULT", 13);
        IS_FEATURE_SUPPORTED_REQUEST_ERROR = new StoreEvent("IS_FEATURE_SUPPORTED_REQUEST_ERROR", 14);
        StoreEvent[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private StoreEvent(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<StoreEvent> getEntries() {
        return $ENTRIES;
    }

    public static StoreEvent valueOf(String r3) {
        return (StoreEvent) Enum.valueOf(StoreEvent.class, r3);
    }

    public static StoreEvent[] values() {
        return (StoreEvent[]) $VALUES.clone();
    }
}

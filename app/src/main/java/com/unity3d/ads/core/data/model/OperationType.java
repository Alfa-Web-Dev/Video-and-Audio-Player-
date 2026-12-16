package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/core/data/model/OperationType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "INITIALIZATION", "LOAD", "LOAD_HEADER_BIDDING", "SHOW", "REFRESH", "AD_VIEWER_REQUEST", "PRIVACY_UPDATE", "INITIALIZATION_COMPLETED", "TRANSACTION_EVENT", "AD_REVENUE_EVENT", "LIFECYCLE_EVENT", "GET_TOKEN", "DIAGNOSTIC_EVENT", "OPERATIVE_EVENT", "UNIVERSAL_EVENT", InAppPurchaseConstants.METHOD_TO_STRING, "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum OperationType extends Enum<OperationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ OperationType[] $VALUES = null;
    public static final OperationType AD_REVENUE_EVENT = null;
    public static final OperationType AD_VIEWER_REQUEST = null;
    public static final OperationType DIAGNOSTIC_EVENT = null;
    public static final OperationType GET_TOKEN = null;
    public static final OperationType INITIALIZATION = null;
    public static final OperationType INITIALIZATION_COMPLETED = null;
    public static final OperationType LIFECYCLE_EVENT = null;
    public static final OperationType LOAD = null;
    public static final OperationType LOAD_HEADER_BIDDING = null;
    public static final OperationType OPERATIVE_EVENT = null;
    public static final OperationType PRIVACY_UPDATE = null;
    public static final OperationType REFRESH = null;
    public static final OperationType SHOW = null;
    public static final OperationType TRANSACTION_EVENT = null;
    public static final OperationType UNIVERSAL_EVENT = null;
    public static final OperationType UNKNOWN = null;

    private static final /* synthetic */ OperationType[] $values() {
        return new OperationType[]{UNKNOWN, INITIALIZATION, LOAD, LOAD_HEADER_BIDDING, SHOW, REFRESH, AD_VIEWER_REQUEST, PRIVACY_UPDATE, INITIALIZATION_COMPLETED, TRANSACTION_EVENT, AD_REVENUE_EVENT, LIFECYCLE_EVENT, GET_TOKEN, DIAGNOSTIC_EVENT, OPERATIVE_EVENT, UNIVERSAL_EVENT};
    }

    static {
        UNKNOWN = new OperationType("UNKNOWN", 0);
        INITIALIZATION = new OperationType("INITIALIZATION", 1);
        LOAD = new OperationType("LOAD", 2);
        LOAD_HEADER_BIDDING = new OperationType("LOAD_HEADER_BIDDING", 3);
        SHOW = new OperationType("SHOW", 4);
        REFRESH = new OperationType("REFRESH", 5);
        AD_VIEWER_REQUEST = new OperationType("AD_VIEWER_REQUEST", 6);
        PRIVACY_UPDATE = new OperationType("PRIVACY_UPDATE", 7);
        INITIALIZATION_COMPLETED = new OperationType("INITIALIZATION_COMPLETED", 8);
        TRANSACTION_EVENT = new OperationType("TRANSACTION_EVENT", 9);
        AD_REVENUE_EVENT = new OperationType("AD_REVENUE_EVENT", 10);
        LIFECYCLE_EVENT = new OperationType("LIFECYCLE_EVENT", 11);
        GET_TOKEN = new OperationType("GET_TOKEN", 12);
        DIAGNOSTIC_EVENT = new OperationType("DIAGNOSTIC_EVENT", 13);
        OPERATIVE_EVENT = new OperationType("OPERATIVE_EVENT", 14);
        UNIVERSAL_EVENT = new OperationType("UNIVERSAL_EVENT", 15);
        OperationType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private OperationType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    public static OperationType valueOf(String r3) {
        return (OperationType) Enum.valueOf(OperationType.class, r3);
    }

    public static OperationType[] values() {
        return (OperationType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        String r3 = super.toString();
        Locale r4 = Locale.ROOT;
        Intrinsics.g(r4, "ROOT");
        String r5 = r3.toLowerCase(r4);
        Intrinsics.g(r5, "toLowerCase(...)");
        return r5;
    }
}

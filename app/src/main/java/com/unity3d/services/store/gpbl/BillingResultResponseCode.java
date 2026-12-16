package com.unity3d.services.store.gpbl;

import androidx.annotation.NonNull;
import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes6.dex */
public final enum BillingResultResponseCode extends Enum<BillingResultResponseCode> {
    private static final /* synthetic */ BillingResultResponseCode[] $VALUES = null;
    public static final BillingResultResponseCode BILLING_UNAVAILABLE = null;
    public static final BillingResultResponseCode DEVELOPER_ERROR = null;
    public static final BillingResultResponseCode ERROR = null;
    public static final BillingResultResponseCode FEATURE_NOT_SUPPORTED = null;
    public static final BillingResultResponseCode ITEM_ALREADY_OWNED = null;
    public static final BillingResultResponseCode ITEM_NOT_OWNED = null;
    public static final BillingResultResponseCode ITEM_UNAVAILABLE = null;
    public static final BillingResultResponseCode NETWORK_ERROR = null;
    public static final BillingResultResponseCode OK = null;
    public static final BillingResultResponseCode SERVICE_DISCONNECTED = null;
    public static final BillingResultResponseCode SERVICE_TIMEOUT = null;
    public static final BillingResultResponseCode SERVICE_UNAVAILABLE = null;
    public static final BillingResultResponseCode UNKNOWN = null;
    public static final BillingResultResponseCode USER_CANCELED = null;
    private final int _responseCode;

    private static /* synthetic */ BillingResultResponseCode[] $values() {
        return new BillingResultResponseCode[]{UNKNOWN, SERVICE_TIMEOUT, FEATURE_NOT_SUPPORTED, SERVICE_DISCONNECTED, OK, USER_CANCELED, SERVICE_UNAVAILABLE, BILLING_UNAVAILABLE, ITEM_UNAVAILABLE, DEVELOPER_ERROR, ERROR, ITEM_ALREADY_OWNED, ITEM_NOT_OWNED, NETWORK_ERROR};
    }

    static {
        UNKNOWN = new BillingResultResponseCode("UNKNOWN", 0, -100);
        SERVICE_TIMEOUT = new BillingResultResponseCode("SERVICE_TIMEOUT", 1, -3);
        FEATURE_NOT_SUPPORTED = new BillingResultResponseCode("FEATURE_NOT_SUPPORTED", 2, -2);
        SERVICE_DISCONNECTED = new BillingResultResponseCode("SERVICE_DISCONNECTED", 3, -1);
        OK = new BillingResultResponseCode("OK", 4, 0);
        USER_CANCELED = new BillingResultResponseCode("USER_CANCELED", 5, 1);
        SERVICE_UNAVAILABLE = new BillingResultResponseCode("SERVICE_UNAVAILABLE", 6, 2);
        BILLING_UNAVAILABLE = new BillingResultResponseCode("BILLING_UNAVAILABLE", 7, 3);
        ITEM_UNAVAILABLE = new BillingResultResponseCode("ITEM_UNAVAILABLE", 8, 4);
        DEVELOPER_ERROR = new BillingResultResponseCode("DEVELOPER_ERROR", 9, 5);
        ERROR = new BillingResultResponseCode(MediaError.ERROR_TYPE_ERROR, 10, 6);
        ITEM_ALREADY_OWNED = new BillingResultResponseCode("ITEM_ALREADY_OWNED", 11, 7);
        ITEM_NOT_OWNED = new BillingResultResponseCode("ITEM_NOT_OWNED", 12, 8);
        NETWORK_ERROR = new BillingResultResponseCode("NETWORK_ERROR", 13, 12);
        $VALUES = $values();
    }

    private BillingResultResponseCode(String r3, int r4, int r5) {
        super(r3, r4);
        this._responseCode = r5;
    }

    @NonNull
    public static BillingResultResponseCode fromResponseCode(int r5) {
        BillingResultResponseCode[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        BillingResultResponseCode r7 = r3[r6];
        if (r7.getResponseCode() == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return UNKNOWN;
    }

    public static BillingResultResponseCode valueOf(String r3) {
        return (BillingResultResponseCode) Enum.valueOf(BillingResultResponseCode.class, r3);
    }

    public static BillingResultResponseCode[] values() {
        return (BillingResultResponseCode[]) $VALUES.clone();
    }

    public int getResponseCode() {
        return this._responseCode;
    }
}

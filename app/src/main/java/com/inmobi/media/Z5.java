package com.inmobi.media;

import kotlin.enums.EnumEntriesKt;
import org.chromium.net.NetError;

/* JADX INFO: loaded from: classes5.dex */
public final enum Z5 extends Enum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Z5[] f47799a = null;

    static {
        Z5[] r3 = {new Z5(0, -100, "PING_V2_DISABLED", "Ping V2 is disabled from SDK config"), new Z5(1, NetError.ERR_CONNECTION_RESET, "PING_ID_MISSING", "Ping ID is missing"), new Z5(2, -102, "PING_URL_INVALID", "Ping url is invalid"), new Z5(3, -103, "PING_URL_MISSING", "Ping URL is missing"), new Z5(4, -104, "PING_JSON_INVALID", "Ping JSON is invalid"), new Z5(5, -105, "PING_ARRAY_EMPTY", "Ping array is empty"), new Z5(6, -106, "PING_UNKNOWN_RESPONSE", "Ping response is unknown"), new Z5(7, -107, "PING_EXCEPTION", "Ping exception occurred")};
        f47799a = r3;
        EnumEntriesKt.a(r3);
    }

    public Z5(int r3, int r4, String r5, String r6) {
        super(r5, r3);
    }

    public static Z5 valueOf(String r3) {
        return (Z5) Enum.valueOf(Z5.class, r3);
    }

    public static Z5[] values() {
        return (Z5[]) f47799a.clone();
    }
}

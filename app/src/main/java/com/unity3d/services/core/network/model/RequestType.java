package com.unity3d.services.core.network.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/unity3d/services/core/network/model/RequestType;", "", "<init>", "(Ljava/lang/String;I)V", "POST", "GET", "HEAD", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum RequestType extends Enum<RequestType> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ RequestType[] $VALUES = null;
    public static final RequestType GET = null;
    public static final RequestType HEAD = null;
    public static final RequestType POST = null;

    private static final /* synthetic */ RequestType[] $values() {
        return new RequestType[]{POST, GET, HEAD};
    }

    static {
        POST = new RequestType("POST", 0);
        GET = new RequestType("GET", 1);
        HEAD = new RequestType("HEAD", 2);
        RequestType[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private RequestType(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType valueOf(String r3) {
        return (RequestType) Enum.valueOf(RequestType.class, r3);
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }
}

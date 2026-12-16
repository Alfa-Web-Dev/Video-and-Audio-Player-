package com.facebook.appevents;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/appevents/FlushResult;", "", "(Ljava/lang/String;I)V", "SUCCESS", "SERVER_ERROR", "NO_CONNECTIVITY", "UNKNOWN_ERROR", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum FlushResult extends Enum<FlushResult> {
    private static final /* synthetic */ FlushResult[] $VALUES = null;
    public static final FlushResult NO_CONNECTIVITY = null;
    public static final FlushResult SERVER_ERROR = null;
    public static final FlushResult SUCCESS = null;
    public static final FlushResult UNKNOWN_ERROR = null;

    private static final /* synthetic */ FlushResult[] $values() {
        return new FlushResult[]{SUCCESS, SERVER_ERROR, NO_CONNECTIVITY, UNKNOWN_ERROR};
    }

    static {
        SUCCESS = new FlushResult("SUCCESS", 0);
        SERVER_ERROR = new FlushResult("SERVER_ERROR", 1);
        NO_CONNECTIVITY = new FlushResult("NO_CONNECTIVITY", 2);
        UNKNOWN_ERROR = new FlushResult("UNKNOWN_ERROR", 3);
        $VALUES = $values();
    }

    private FlushResult(String r3, int r4) {
        super(r3, r4);
    }

    public static FlushResult valueOf(String r3) {
        return (FlushResult) Enum.valueOf(FlushResult.class, r3);
    }

    public static FlushResult[] values() {
        return (FlushResult[]) $VALUES.clone();
    }
}

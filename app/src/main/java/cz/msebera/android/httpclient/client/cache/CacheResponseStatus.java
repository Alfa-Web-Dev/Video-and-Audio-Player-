package cz.msebera.android.httpclient.client.cache;

/* JADX INFO: loaded from: classes6.dex */
public final enum CacheResponseStatus extends Enum<CacheResponseStatus> {
    private static final /* synthetic */ CacheResponseStatus[] $VALUES = null;
    public static final CacheResponseStatus CACHE_HIT = null;
    public static final CacheResponseStatus CACHE_MISS = null;
    public static final CacheResponseStatus CACHE_MODULE_RESPONSE = null;
    public static final CacheResponseStatus VALIDATED = null;

    static {
        CacheResponseStatus r3 = new CacheResponseStatus("CACHE_MODULE_RESPONSE", 0);
        CACHE_MODULE_RESPONSE = r3;
        CacheResponseStatus r4 = new CacheResponseStatus("CACHE_HIT", 1);
        CACHE_HIT = r4;
        CacheResponseStatus r5 = new CacheResponseStatus("CACHE_MISS", 2);
        CACHE_MISS = r5;
        CacheResponseStatus r6 = new CacheResponseStatus("VALIDATED", 3);
        VALIDATED = r6;
        $VALUES = new CacheResponseStatus[]{r3, r4, r5, r6};
    }

    private CacheResponseStatus(String r3, int r4) {
        super(r3, r4);
    }

    public static CacheResponseStatus valueOf(String r3) {
        return (CacheResponseStatus) Enum.valueOf(CacheResponseStatus.class, r3);
    }

    public static CacheResponseStatus[] values() {
        return (CacheResponseStatus[]) $VALUES.clone();
    }
}

package cz.msebera.android.httpclient.impl.client.cache;

/* JADX INFO: loaded from: classes6.dex */
final enum RequestProtocolError extends Enum<RequestProtocolError> {
    private static final /* synthetic */ RequestProtocolError[] $VALUES = null;
    public static final RequestProtocolError BODY_BUT_NO_LENGTH_ERROR = null;
    public static final RequestProtocolError NO_CACHE_DIRECTIVE_WITH_FIELD_NAME = null;
    public static final RequestProtocolError UNKNOWN = null;
    public static final RequestProtocolError WEAK_ETAG_AND_RANGE_ERROR = null;
    public static final RequestProtocolError WEAK_ETAG_ON_PUTDELETE_METHOD_ERROR = null;

    static {
        RequestProtocolError r3 = new RequestProtocolError("UNKNOWN", 0);
        UNKNOWN = r3;
        RequestProtocolError r4 = new RequestProtocolError("BODY_BUT_NO_LENGTH_ERROR", 1);
        BODY_BUT_NO_LENGTH_ERROR = r4;
        RequestProtocolError r5 = new RequestProtocolError("WEAK_ETAG_ON_PUTDELETE_METHOD_ERROR", 2);
        WEAK_ETAG_ON_PUTDELETE_METHOD_ERROR = r5;
        RequestProtocolError r6 = new RequestProtocolError("WEAK_ETAG_AND_RANGE_ERROR", 3);
        WEAK_ETAG_AND_RANGE_ERROR = r6;
        RequestProtocolError r7 = new RequestProtocolError("NO_CACHE_DIRECTIVE_WITH_FIELD_NAME", 4);
        NO_CACHE_DIRECTIVE_WITH_FIELD_NAME = r7;
        $VALUES = new RequestProtocolError[]{r3, r4, r5, r6, r7};
    }

    private RequestProtocolError(String r3, int r4) {
        super(r3, r4);
    }

    public static RequestProtocolError valueOf(String r3) {
        return (RequestProtocolError) Enum.valueOf(RequestProtocolError.class, r3);
    }

    public static RequestProtocolError[] values() {
        return (RequestProtocolError[]) $VALUES.clone();
    }
}

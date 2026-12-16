package com.malmstein.fenster.nanohttpd.core.protocols.http.response;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;

/* JADX INFO: loaded from: classes5.dex */
public final enum Status extends Enum<Status> implements IStatus {
    public static final Status A = null;
    public static final Status B = null;
    public static final Status C = null;
    public static final Status D = null;
    public static final Status E = null;
    public static final Status F = null;
    public static final Status G = null;
    public static final Status H = null;
    private static final /* synthetic */ Status[] I = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Status f50706c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Status f50707d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f50708e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f50709f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f50710g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f50711h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Status f50712i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Status f50713j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Status f50714k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Status f50715l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Status f50716m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Status f50717n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Status f50718o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f50719p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Status f50720q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Status f50721r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Status f50722s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Status f50723t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Status f50724u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Status f50725v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Status f50726w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Status f50727x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Status f50728y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Status f50729z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f50730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50731b;

    static {
        f50706c = new Status("SWITCH_PROTOCOL", 0, 101, "Switching Protocols");
        f50707d = new Status("OK", 1, 200, "OK");
        f50708e = new Status("CREATED", 2, 201, "Created");
        f50709f = new Status("ACCEPTED", 3, 202, "Accepted");
        f50710g = new Status("NO_CONTENT", 4, 204, "No Content");
        f50711h = new Status("PARTIAL_CONTENT", 5, 206, "Partial Content");
        f50712i = new Status("MULTI_STATUS", 6, 207, "Multi-Status");
        f50713j = new Status("REDIRECT", 7, 301, "Moved Permanently");
        f50714k = new Status("FOUND", 8, 302, "Found");
        f50715l = new Status("REDIRECT_SEE_OTHER", 9, 303, "See Other");
        f50716m = new Status("NOT_MODIFIED", 10, 304, "Not Modified");
        f50717n = new Status("TEMPORARY_REDIRECT", 11, 307, "Temporary Redirect");
        f50718o = new Status("BAD_REQUEST", 12, 400, "Bad Request");
        f50719p = new Status("UNAUTHORIZED", 13, 401, "Unauthorized");
        f50720q = new Status("FORBIDDEN", 14, 403, "Forbidden");
        f50721r = new Status("NOT_FOUND", 15, 404, "Not Found");
        f50722s = new Status("METHOD_NOT_ALLOWED", 16, 405, "Method Not Allowed");
        f50723t = new Status("NOT_ACCEPTABLE", 17, 406, "Not Acceptable");
        f50724u = new Status("REQUEST_TIMEOUT", 18, 408, "Request Timeout");
        f50725v = new Status("CONFLICT", 19, 409, "Conflict");
        f50726w = new Status("GONE", 20, 410, "Gone");
        f50727x = new Status("LENGTH_REQUIRED", 21, 411, "Length Required");
        f50728y = new Status("PRECONDITION_FAILED", 22, 412, "Precondition Failed");
        f50729z = new Status("PAYLOAD_TOO_LARGE", 23, 413, "Payload Too Large");
        A = new Status("UNSUPPORTED_MEDIA_TYPE", 24, 415, "Unsupported Media Type");
        B = new Status("RANGE_NOT_SATISFIABLE", 25, 416, "Requested Range Not Satisfiable");
        C = new Status("EXPECTATION_FAILED", 26, 417, "Expectation Failed");
        D = new Status("TOO_MANY_REQUESTS", 27, CommonGatewayClient.CODE_TOO_MANY_REQUESTS, "Too Many Requests");
        E = new Status("INTERNAL_ERROR", 28, 500, "Internal Server Error");
        F = new Status("NOT_IMPLEMENTED", 29, 501, "Not Implemented");
        G = new Status("SERVICE_UNAVAILABLE", 30, 503, "Service Unavailable");
        H = new Status("UNSUPPORTED_HTTP_VERSION", 31, 505, "HTTP Version Not Supported");
        I = d();
    }

    private Status(String r3, int r4, int r5, String r6) {
        super(r3, r4);
        this.f50730a = r5;
        this.f50731b = r6;
    }

    private static /* synthetic */ Status[] d() {
        return new Status[]{f50706c, f50707d, f50708e, f50709f, f50710g, f50711h, f50712i, f50713j, f50714k, f50715l, f50716m, f50717n, f50718o, f50719p, f50720q, f50721r, f50722s, f50723t, f50724u, f50725v, f50726w, f50727x, f50728y, f50729z, A, B, C, D, E, F, G, H};
    }

    public static Status valueOf(String r3) {
        return (Status) Enum.valueOf(Status.class, r3);
    }

    public static Status[] values() {
        return (Status[]) I.clone();
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.response.IStatus
    public String getDescription() {
        return "" + this.f50730a + " " + this.f50731b;
    }
}

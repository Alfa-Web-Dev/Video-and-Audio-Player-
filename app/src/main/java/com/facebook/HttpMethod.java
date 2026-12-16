package com.facebook;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/HttpMethod;", "", "(Ljava/lang/String;I)V", "GET", "POST", "DELETE", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum HttpMethod extends Enum<HttpMethod> {
    private static final /* synthetic */ HttpMethod[] $VALUES = null;
    public static final HttpMethod DELETE = null;
    public static final HttpMethod GET = null;
    public static final HttpMethod POST = null;

    private static final /* synthetic */ HttpMethod[] $values() {
        return new HttpMethod[]{GET, POST, DELETE};
    }

    static {
        GET = new HttpMethod("GET", 0);
        POST = new HttpMethod("POST", 1);
        DELETE = new HttpMethod("DELETE", 2);
        $VALUES = $values();
    }

    private HttpMethod(String r3, int r4) {
        super(r3, r4);
    }

    public static HttpMethod valueOf(String r3) {
        return (HttpMethod) Enum.valueOf(HttpMethod.class, r3);
    }

    public static HttpMethod[] values() {
        return (HttpMethod[]) $VALUES.clone();
    }
}

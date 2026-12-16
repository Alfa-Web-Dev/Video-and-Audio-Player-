package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpResponse;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class TunnelRefusedException extends HttpException {
    private static final long serialVersionUID = -8646722842745617323L;
    private final HttpResponse response;

    public TunnelRefusedException(String r3, HttpResponse r4) {
        super(r3);
        this.response = r4;
    }

    public HttpResponse getResponse() {
        return this.response;
    }
}

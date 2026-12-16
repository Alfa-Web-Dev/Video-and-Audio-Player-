package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpEntityEnclosingRequest;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.RequestLine;

/* JADX INFO: loaded from: classes6.dex */
public class BasicHttpEntityEnclosingRequest extends BasicHttpRequest implements HttpEntityEnclosingRequest {
    private HttpEntity entity;

    public BasicHttpEntityEnclosingRequest(String r3, String r4) {
        super(r3, r4);
    }

    @Override // cz.msebera.android.httpclient.HttpEntityEnclosingRequest
    public boolean expectContinue() {
        Header r3 = getFirstHeader("Expect");
        if (r3 != null) goto L5;
        return false;
    L5:
        if ("100-continue".equalsIgnoreCase(r3.getValue()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.HttpEntityEnclosingRequest
    public HttpEntity getEntity() {
        return this.entity;
    }

    @Override // cz.msebera.android.httpclient.HttpEntityEnclosingRequest
    public void setEntity(HttpEntity r3) {
        this.entity = r3;
    }

    public BasicHttpEntityEnclosingRequest(String r3, String r4, ProtocolVersion r5) {
        super(r3, r4, r5);
    }

    public BasicHttpEntityEnclosingRequest(RequestLine r3) {
        super(r3);
    }
}

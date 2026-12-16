package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHttpEntityEnclosingRequest extends BasicHttpRequest implements HttpEntityEnclosingRequest {
    private HttpEntity entity;

    public BasicHttpEntityEnclosingRequest(String r3, String r4) {
        super(r3, r4);
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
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

    @Override // org.apache.http.HttpEntityEnclosingRequest
    public HttpEntity getEntity() {
        return this.entity;
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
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

package org.apache.http.client.methods;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.utils.CloneUtils;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public abstract class HttpEntityEnclosingRequestBase extends HttpRequestBase implements HttpEntityEnclosingRequest {
    private HttpEntity entity;

    public HttpEntityEnclosingRequestBase() {
    }

    @Override // org.apache.http.client.methods.HttpRequestBase
    public Object clone() throws CloneNotSupportedException {
        HttpEntityEnclosingRequestBase r3 = (HttpEntityEnclosingRequestBase) super.clone();
        HttpEntity r4 = this.entity;
        if (r4 == null) goto L5;
        r3.entity = (HttpEntity) CloneUtils.clone(r4);
    L5:
        return r3;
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
}

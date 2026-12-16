package cz.msebera.android.httpclient.client.methods;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpEntityEnclosingRequest;
import cz.msebera.android.httpclient.client.utils.CloneUtils;

/* JADX INFO: loaded from: classes6.dex */
public abstract class HttpEntityEnclosingRequestBase extends HttpRequestBase implements HttpEntityEnclosingRequest {
    private HttpEntity entity;

    public HttpEntityEnclosingRequestBase() {
    }

    @Override // cz.msebera.android.httpclient.client.methods.AbstractExecutionAwareRequest
    public Object clone() throws CloneNotSupportedException {
        HttpEntityEnclosingRequestBase r3 = (HttpEntityEnclosingRequestBase) super.clone();
        HttpEntity r4 = this.entity;
        if (r4 == null) goto L5;
        r3.entity = (HttpEntity) CloneUtils.cloneObject(r4);
    L5:
        return r3;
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
}

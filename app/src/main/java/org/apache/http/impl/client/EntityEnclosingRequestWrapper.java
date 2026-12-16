package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.ProtocolException;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.entity.HttpEntityWrapper;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class EntityEnclosingRequestWrapper extends RequestWrapper implements HttpEntityEnclosingRequest {
    private boolean consumed;
    private HttpEntity entity;

    class EntityWrapper extends HttpEntityWrapper {
        final /* synthetic */ EntityEnclosingRequestWrapper this$0;

        EntityWrapper(EntityEnclosingRequestWrapper r3, HttpEntity r4) {
            this.this$0 = r3;
            super(r4);
        }

        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        @Deprecated
        public void consumeContent() throws IOException {
            EntityEnclosingRequestWrapper.access$002(this.this$0, true);
            super.consumeContent();
        }

        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        public InputStream getContent() throws IOException {
            EntityEnclosingRequestWrapper.access$002(this.this$0, true);
            return super.getContent();
        }

        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        public void writeTo(OutputStream r3) throws IOException {
            EntityEnclosingRequestWrapper.access$002(this.this$0, true);
            super.writeTo(r3);
        }
    }

    public EntityEnclosingRequestWrapper(HttpEntityEnclosingRequest r3) throws ProtocolException {
        super(r3);
        setEntity(r3.getEntity());
    }

    static /* synthetic */ boolean access$002(EntityEnclosingRequestWrapper r3, boolean r4) {
        r3.consumed = r4;
        return r4;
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

    @Override // org.apache.http.impl.client.RequestWrapper
    public boolean isRepeatable() {
        HttpEntity r3 = this.entity;
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.isRepeatable() == false) goto L7;
        return true;
    L7:
        if (this.consumed == false) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // org.apache.http.HttpEntityEnclosingRequest
    public void setEntity(HttpEntity r3) {
        if (r3 == null) goto L4;
        EntityWrapper r4 = new EntityWrapper(this, r3);
    L5:
        this.entity = r4;
        this.consumed = false;
        return;
    L4:
        r4 = null;
        goto L5
    }
}

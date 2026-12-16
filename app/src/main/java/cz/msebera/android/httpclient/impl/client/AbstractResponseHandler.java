package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.StatusLine;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.HttpResponseException;
import cz.msebera.android.httpclient.client.ResponseHandler;
import cz.msebera.android.httpclient.util.EntityUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public abstract class AbstractResponseHandler<T> implements ResponseHandler<T> {
    public AbstractResponseHandler() {
    }

    public abstract T handleEntity(HttpEntity r3) throws IOException;

    @Override // cz.msebera.android.httpclient.client.ResponseHandler
    public T handleResponse(HttpResponse r4) throws HttpResponseException, IOException {
        StatusLine r3 = r4.getStatusLine();
        HttpEntity r5 = r4.getEntity();
        if (r3.getStatusCode() >= 300) goto L9;
        if (r5 != null) goto L8;
        return null;
    L8:
        return handleEntity(r5);
    L9:
        EntityUtils.consume(r5);
        throw new HttpResponseException(r3.getStatusCode(), r3.getReasonPhrase());
    }
}

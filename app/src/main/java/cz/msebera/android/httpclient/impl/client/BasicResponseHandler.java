package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.HttpResponseException;
import cz.msebera.android.httpclient.util.EntityUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicResponseHandler extends AbstractResponseHandler<String> {
    public BasicResponseHandler() {
    }

    @Override // cz.msebera.android.httpclient.impl.client.AbstractResponseHandler
    public /* bridge */ /* synthetic */ String handleEntity(HttpEntity r3) throws IOException {
        return handleEntity2(r3);
    }

    @Override // cz.msebera.android.httpclient.impl.client.AbstractResponseHandler, cz.msebera.android.httpclient.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse r3) throws HttpResponseException, IOException {
        return handleResponse(r3);
    }

    @Override // cz.msebera.android.httpclient.impl.client.AbstractResponseHandler
    /* JADX INFO: renamed from: handleEntity, reason: avoid collision after fix types in other method */
    public String handleEntity2(HttpEntity r3) throws IOException {
        return EntityUtils.toString(r3);
    }

    @Override // cz.msebera.android.httpclient.impl.client.AbstractResponseHandler, cz.msebera.android.httpclient.client.ResponseHandler
    public String handleResponse(HttpResponse r3) throws HttpResponseException, IOException {
        return (String) super.handleResponse(r3);
    }
}

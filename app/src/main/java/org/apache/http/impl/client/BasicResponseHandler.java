package org.apache.http.impl.client;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.annotation.Immutable;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicResponseHandler implements ResponseHandler<String> {
    public BasicResponseHandler() {
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ String handleResponse(HttpResponse r3) throws ClientProtocolException, IOException {
        return handleResponse2(r3);
    }

    @Override // org.apache.http.client.ResponseHandler
    /* JADX INFO: renamed from: handleResponse, reason: avoid collision after fix types in other method */
    public String handleResponse2(HttpResponse r4) throws HttpResponseException, IOException {
        StatusLine r3 = r4.getStatusLine();
        if (r3.getStatusCode() >= 300) goto L11;
        HttpEntity r5 = r4.getEntity();
        if (r5 != null) goto L9;
        return null;
    L9:
        return EntityUtils.toString(r5);
    L11:
        throw new HttpResponseException(r3.getStatusCode(), r3.getReasonPhrase());
    }
}

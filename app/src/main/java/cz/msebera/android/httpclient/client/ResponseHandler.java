package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpResponse;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface ResponseHandler<T> {
    T handleResponse(HttpResponse r3) throws ClientProtocolException, IOException;
}

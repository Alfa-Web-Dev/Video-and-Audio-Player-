package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpRequestRetryHandler {
    boolean retryRequest(IOException r3, int r4, HttpContext r5);
}

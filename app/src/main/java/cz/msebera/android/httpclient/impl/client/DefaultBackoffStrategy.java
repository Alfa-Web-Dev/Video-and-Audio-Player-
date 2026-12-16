package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.ConnectionBackoffStrategy;
import java.net.ConnectException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultBackoffStrategy implements ConnectionBackoffStrategy {
    public DefaultBackoffStrategy() {
    }

    @Override // cz.msebera.android.httpclient.client.ConnectionBackoffStrategy
    public boolean shouldBackoff(Throwable r3) {
        if ((r3 instanceof SocketTimeoutException) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof ConnectException) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // cz.msebera.android.httpclient.client.ConnectionBackoffStrategy
    public boolean shouldBackoff(HttpResponse r3) {
        if (r3.getStatusLine().getStatusCode() != 503) goto L6;
        return true;
    L6:
        return false;
    }
}

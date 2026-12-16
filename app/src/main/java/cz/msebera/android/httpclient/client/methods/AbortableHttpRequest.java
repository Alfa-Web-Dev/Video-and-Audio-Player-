package cz.msebera.android.httpclient.client.methods;

import cz.msebera.android.httpclient.conn.ClientConnectionRequest;
import cz.msebera.android.httpclient.conn.ConnectionReleaseTrigger;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface AbortableHttpRequest {
    void abort();

    void setConnectionRequest(ClientConnectionRequest r3) throws IOException;

    void setReleaseTrigger(ConnectionReleaseTrigger r3) throws IOException;
}

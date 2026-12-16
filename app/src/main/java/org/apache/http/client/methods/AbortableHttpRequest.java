package org.apache.http.client.methods;

import java.io.IOException;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionReleaseTrigger;

/* JADX INFO: loaded from: classes7.dex */
public interface AbortableHttpRequest {
    void abort();

    void setConnectionRequest(ClientConnectionRequest r3) throws IOException;

    void setReleaseTrigger(ConnectionReleaseTrigger r3) throws IOException;
}

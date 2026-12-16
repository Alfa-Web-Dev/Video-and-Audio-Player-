package cz.msebera.android.httpclient.conn.ssl;

import java.net.Socket;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface PrivateKeyStrategy {
    String chooseAlias(Map<String, PrivateKeyDetails> r3, Socket r4);
}

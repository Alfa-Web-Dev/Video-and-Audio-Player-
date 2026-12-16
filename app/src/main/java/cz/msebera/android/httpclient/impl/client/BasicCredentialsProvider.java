package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.auth.AuthScope;
import cz.msebera.android.httpclient.auth.Credentials;
import cz.msebera.android.httpclient.client.CredentialsProvider;
import cz.msebera.android.httpclient.util.Args;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class BasicCredentialsProvider implements CredentialsProvider {
    private final ConcurrentHashMap<AuthScope, Credentials> credMap;

    public BasicCredentialsProvider() {
        this.credMap = new ConcurrentHashMap();
    }

    private static Credentials matchCredentials(Map<AuthScope, Credentials> r6, AuthScope r7) {
        Credentials r3 = r6.get(r7);
        if (r3 != null) goto L13;
        Iterator<AuthScope> r4 = r6.keySet().iterator();
        int r5 = -1;
        AuthScope r8 = null;
    L6:
        if (r4.hasNext() == false) goto L10;
        AuthScope r9 = r4.next();
        int r10 = r7.match(r9);
        if (r10 <= r5) goto L6;
        r8 = r9;
        r5 = r10;
        goto L6
    L10:
        if (r8 == null) goto L13;
        return r6.get(r8);
    L13:
        return r3;
    }

    @Override // cz.msebera.android.httpclient.client.CredentialsProvider
    public void clear() {
        this.credMap.clear();
    }

    @Override // cz.msebera.android.httpclient.client.CredentialsProvider
    public Credentials getCredentials(AuthScope r3) {
        Args.notNull(r3, "Authentication scope");
        return matchCredentials(this.credMap, r3);
    }

    @Override // cz.msebera.android.httpclient.client.CredentialsProvider
    public void setCredentials(AuthScope r3, Credentials r4) {
        Args.notNull(r3, "Authentication scope");
        this.credMap.put(r3, r4);
    }

    public String toString() {
        return this.credMap.toString();
    }
}

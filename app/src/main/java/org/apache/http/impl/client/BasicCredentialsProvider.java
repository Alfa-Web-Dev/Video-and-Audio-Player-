package org.apache.http.impl.client;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.Credentials;
import org.apache.http.client.CredentialsProvider;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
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

    @Override // org.apache.http.client.CredentialsProvider
    public void clear() {
        this.credMap.clear();
    }

    @Override // org.apache.http.client.CredentialsProvider
    public Credentials getCredentials(AuthScope r3) {
        if (r3 == null) goto L6;
        return matchCredentials(this.credMap, r3);
    L6:
        throw new IllegalArgumentException("Authentication scope may not be null");
    }

    @Override // org.apache.http.client.CredentialsProvider
    public void setCredentials(AuthScope r3, Credentials r4) {
        if (r3 == null) goto L6;
        this.credMap.put(r3, r4);
        return;
    L6:
        throw new IllegalArgumentException("Authentication scope may not be null");
    }

    public String toString() {
        return this.credMap.toString();
    }
}

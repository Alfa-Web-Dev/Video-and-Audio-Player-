package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.auth.AuthScope;
import cz.msebera.android.httpclient.auth.Credentials;

/* JADX INFO: loaded from: classes6.dex */
public interface CredentialsProvider {
    void clear();

    Credentials getCredentials(AuthScope r3);

    void setCredentials(AuthScope r3, Credentials r4);
}

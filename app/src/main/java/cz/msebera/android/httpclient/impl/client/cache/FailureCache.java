package cz.msebera.android.httpclient.impl.client.cache;

/* JADX INFO: loaded from: classes6.dex */
public interface FailureCache {
    int getErrorCount(String r3);

    void increaseErrorCount(String r3);

    void resetErrorCount(String r3);
}

package cz.msebera.android.httpclient;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpConnectionMetrics {
    Object getMetric(String r3);

    long getReceivedBytesCount();

    long getRequestCount();

    long getResponseCount();

    long getSentBytesCount();

    void reset();
}

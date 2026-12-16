package org.apache.http;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpConnectionMetrics {
    Object getMetric(String r3);

    long getReceivedBytesCount();

    long getRequestCount();

    long getResponseCount();

    long getSentBytesCount();

    void reset();
}

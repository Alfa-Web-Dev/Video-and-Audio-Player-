package cz.msebera.android.httpclient.impl;

import cz.msebera.android.httpclient.HttpConnectionMetrics;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class HttpConnectionMetricsImpl implements HttpConnectionMetrics {
    public static final String RECEIVED_BYTES_COUNT = "http.received-bytes-count";
    public static final String REQUEST_COUNT = "http.request-count";
    public static final String RESPONSE_COUNT = "http.response-count";
    public static final String SENT_BYTES_COUNT = "http.sent-bytes-count";
    private final HttpTransportMetrics inTransportMetric;
    private Map<String, Object> metricsCache;
    private final HttpTransportMetrics outTransportMetric;
    private long requestCount;
    private long responseCount;

    public HttpConnectionMetricsImpl(HttpTransportMetrics r3, HttpTransportMetrics r4) {
        this.requestCount = 0;
        this.responseCount = 0;
        this.inTransportMetric = r3;
        this.outTransportMetric = r4;
    }

    @Override // cz.msebera.android.httpclient.HttpConnectionMetrics
    public Object getMetric(String r4) {
        Map<String, Object> r3 = this.metricsCache;
        if (r3 == null) goto L5;
        Object r5 = r3.get(r4);
    L6:
        if (r5 == null) goto L8;
    L29:
        return r5;
    L8:
        if ("http.request-count".equals(r4) == false) goto L12;
        return Long.valueOf(this.requestCount);
    L12:
        if ("http.response-count".equals(r4) == false) goto L16;
        return Long.valueOf(this.responseCount);
    L16:
        if ("http.received-bytes-count".equals(r4) == false) goto L23;
        HttpTransportMetrics r6 = this.inTransportMetric;
        if (r6 != null) goto L20;
        return null;
    L20:
        return Long.valueOf(r6.getBytesTransferred());
    L23:
        if ("http.sent-bytes-count".equals(r4) == false) goto L29;
        HttpTransportMetrics r7 = this.outTransportMetric;
        if (r7 != null) goto L27;
        return null;
    L27:
        return Long.valueOf(r7.getBytesTransferred());
    L5:
        r5 = null;
        goto L6
    }

    @Override // cz.msebera.android.httpclient.HttpConnectionMetrics
    public long getReceivedBytesCount() {
        HttpTransportMetrics r3 = this.inTransportMetric;
        if (r3 != null) goto L5;
        return -1;
    L5:
        return r3.getBytesTransferred();
    }

    @Override // cz.msebera.android.httpclient.HttpConnectionMetrics
    public long getRequestCount() {
        return this.requestCount;
    }

    @Override // cz.msebera.android.httpclient.HttpConnectionMetrics
    public long getResponseCount() {
        return this.responseCount;
    }

    @Override // cz.msebera.android.httpclient.HttpConnectionMetrics
    public long getSentBytesCount() {
        HttpTransportMetrics r3 = this.outTransportMetric;
        if (r3 != null) goto L5;
        return -1;
    L5:
        return r3.getBytesTransferred();
    }

    public void incrementRequestCount() {
        this.requestCount++;
    }

    public void incrementResponseCount() {
        this.responseCount++;
    }

    @Override // cz.msebera.android.httpclient.HttpConnectionMetrics
    public void reset() {
        HttpTransportMetrics r3 = this.outTransportMetric;
        if (r3 == null) goto L5;
        r3.reset();
    L5:
        HttpTransportMetrics r4 = this.inTransportMetric;
        if (r4 == null) goto L8;
        r4.reset();
    L8:
        this.requestCount = 0;
        this.responseCount = 0;
        this.metricsCache = null;
    }

    public void setMetric(String r3, Object r4) {
        if (this.metricsCache != null) goto L5;
        this.metricsCache = new HashMap();
    L5:
        this.metricsCache.put(r3, r4);
    }
}

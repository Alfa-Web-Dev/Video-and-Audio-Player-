package cz.msebera.android.httpclient.pool;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnPoolControl<T> {
    int getDefaultMaxPerRoute();

    int getMaxPerRoute(T r3);

    int getMaxTotal();

    PoolStats getStats(T r3);

    PoolStats getTotalStats();

    void setDefaultMaxPerRoute(int r3);

    void setMaxPerRoute(T r3, int r4);

    void setMaxTotal(int r3);
}

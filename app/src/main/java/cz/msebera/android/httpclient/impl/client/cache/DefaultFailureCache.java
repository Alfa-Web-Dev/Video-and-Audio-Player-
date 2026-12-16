package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class DefaultFailureCache implements FailureCache {
    static final int DEFAULT_MAX_SIZE = 1000;
    static final int MAX_UPDATE_TRIES = 10;
    private final int maxSize;
    private final ConcurrentMap<String, FailureCacheValue> storage;

    public DefaultFailureCache() {
        this(1000);
    }

    private FailureCacheValue findValueWithOldestTimestamp() {
        Iterator<Map.Entry<String, FailureCacheValue>> r3 = this.storage.entrySet().iterator();
        long r4 = Long.MAX_VALUE;
        FailureCacheValue r5 = null;
    L4:
        if (r3.hasNext() == false) goto L8;
        Map.Entry<String, FailureCacheValue> r6 = r3.next();
        long r7 = r6.getValue().getCreationTimeInNanos();
        if (r7 >= r4) goto L4;
        r5 = r6.getValue();
        r4 = r7;
        goto L4
    L8:
        return r5;
    }

    private void removeOldestEntryIfMapSizeExceeded() {
        if (this.storage.size() <= this.maxSize) goto L8;
        FailureCacheValue r3 = findValueWithOldestTimestamp();
        if (r3 == null) goto L9;
        this.storage.remove(r3.getKey(), r3);
        return;
    L9:
        return;
    }

    private void updateValue(String r5) {
        int r3 = 0;
    L4:
        if (r3 >= 10) goto L17;
        FailureCacheValue r4 = this.storage.get(r5);
        if (r4 != null) goto L10;
        FailureCacheValue r6 = new FailureCacheValue(r5, 1);
        if (this.storage.putIfAbsent(r5, r6) != null) goto L16;
        return;
    L16:
        r3 = r3 + 1;
        goto L4
    L10:
        int r7 = r4.getErrorCount();
        if (r7 == Integer.MAX_VALUE) goto L25;
        FailureCacheValue r8 = new FailureCacheValue(r5, r7 + 1);
        if (this.storage.replace(r5, r4, r8) == false) goto L16;
        return;
    L25:
        return;
    }

    @Override // cz.msebera.android.httpclient.impl.client.cache.FailureCache
    public int getErrorCount(String r3) {
        if (r3 == null) goto L10;
        FailureCacheValue r4 = this.storage.get(r3);
        if (r4 != null) goto L6;
        return 0;
    L6:
        return r4.getErrorCount();
    L10:
        throw new IllegalArgumentException("identifier may not be null");
    }

    @Override // cz.msebera.android.httpclient.impl.client.cache.FailureCache
    public void increaseErrorCount(String r3) {
        if (r3 == null) goto L6;
        updateValue(r3);
        removeOldestEntryIfMapSizeExceeded();
        return;
    L6:
        throw new IllegalArgumentException("identifier may not be null");
    }

    @Override // cz.msebera.android.httpclient.impl.client.cache.FailureCache
    public void resetErrorCount(String r3) {
        if (r3 == null) goto L6;
        this.storage.remove(r3);
        return;
    L6:
        throw new IllegalArgumentException("identifier may not be null");
    }

    public DefaultFailureCache(int r3) {
        this.maxSize = r3;
        this.storage = new ConcurrentHashMap();
    }
}

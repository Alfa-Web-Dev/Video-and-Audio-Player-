package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
public class CacheConfig implements Cloneable {
    public static final CacheConfig DEFAULT = null;
    public static final boolean DEFAULT_303_CACHING_ENABLED = false;
    public static final int DEFAULT_ASYNCHRONOUS_WORKERS_CORE = 1;
    public static final int DEFAULT_ASYNCHRONOUS_WORKERS_MAX = 1;
    public static final int DEFAULT_ASYNCHRONOUS_WORKER_IDLE_LIFETIME_SECS = 60;
    public static final boolean DEFAULT_HEURISTIC_CACHING_ENABLED = false;
    public static final float DEFAULT_HEURISTIC_COEFFICIENT = 0.1f;
    public static final long DEFAULT_HEURISTIC_LIFETIME = 0;
    public static final int DEFAULT_MAX_CACHE_ENTRIES = 1000;
    public static final int DEFAULT_MAX_OBJECT_SIZE_BYTES = 8192;
    public static final int DEFAULT_MAX_UPDATE_RETRIES = 1;
    public static final int DEFAULT_REVALIDATION_QUEUE_SIZE = 100;
    public static final boolean DEFAULT_WEAK_ETAG_ON_PUTDELETE_ALLOWED = false;
    private final boolean allow303Caching;
    private int asynchronousWorkerIdleLifetimeSecs;
    private int asynchronousWorkersCore;
    private int asynchronousWorkersMax;
    private boolean heuristicCachingEnabled;
    private float heuristicCoefficient;
    private long heuristicDefaultLifetime;
    private boolean isSharedCache;
    private int maxCacheEntries;
    private long maxObjectSize;
    private int maxUpdateRetries;
    private boolean neverCacheHTTP10ResponsesWithQuery;
    private int revalidationQueueSize;
    private final boolean weakETagOnPutDeleteAllowed;

    public static class Builder {
        private boolean allow303Caching;
        private int asynchronousWorkerIdleLifetimeSecs;
        private int asynchronousWorkersCore;
        private int asynchronousWorkersMax;
        private boolean heuristicCachingEnabled;
        private float heuristicCoefficient;
        private long heuristicDefaultLifetime;
        private boolean isSharedCache;
        private int maxCacheEntries;
        private long maxObjectSize;
        private int maxUpdateRetries;
        private boolean neverCacheHTTP10ResponsesWithQuery;
        private int revalidationQueueSize;
        private boolean weakETagOnPutDeleteAllowed;

        Builder() {
            this.maxObjectSize = 8192;
            this.maxCacheEntries = 1000;
            this.maxUpdateRetries = 1;
            this.allow303Caching = false;
            this.weakETagOnPutDeleteAllowed = false;
            this.heuristicCachingEnabled = false;
            this.heuristicCoefficient = 0.1f;
            this.heuristicDefaultLifetime = 0;
            this.isSharedCache = true;
            this.asynchronousWorkersMax = 1;
            this.asynchronousWorkersCore = 1;
            this.asynchronousWorkerIdleLifetimeSecs = 60;
            this.revalidationQueueSize = 100;
        }

        public CacheConfig build() {
            return new CacheConfig(this.maxObjectSize, this.maxCacheEntries, this.maxUpdateRetries, this.allow303Caching, this.weakETagOnPutDeleteAllowed, this.heuristicCachingEnabled, this.heuristicCoefficient, this.heuristicDefaultLifetime, this.isSharedCache, this.asynchronousWorkersMax, this.asynchronousWorkersCore, this.asynchronousWorkerIdleLifetimeSecs, this.revalidationQueueSize, this.neverCacheHTTP10ResponsesWithQuery);
        }

        public Builder setAllow303Caching(boolean r3) {
            this.allow303Caching = r3;
            return this;
        }

        public Builder setAsynchronousWorkerIdleLifetimeSecs(int r3) {
            this.asynchronousWorkerIdleLifetimeSecs = r3;
            return this;
        }

        public Builder setAsynchronousWorkersCore(int r3) {
            this.asynchronousWorkersCore = r3;
            return this;
        }

        public Builder setAsynchronousWorkersMax(int r3) {
            this.asynchronousWorkersMax = r3;
            return this;
        }

        public Builder setHeuristicCachingEnabled(boolean r3) {
            this.heuristicCachingEnabled = r3;
            return this;
        }

        public Builder setHeuristicCoefficient(float r3) {
            this.heuristicCoefficient = r3;
            return this;
        }

        public Builder setHeuristicDefaultLifetime(long r3) {
            this.heuristicDefaultLifetime = r3;
            return this;
        }

        public Builder setMaxCacheEntries(int r3) {
            this.maxCacheEntries = r3;
            return this;
        }

        public Builder setMaxObjectSize(long r3) {
            this.maxObjectSize = r3;
            return this;
        }

        public Builder setMaxUpdateRetries(int r3) {
            this.maxUpdateRetries = r3;
            return this;
        }

        public Builder setNeverCacheHTTP10ResponsesWithQueryString(boolean r3) {
            this.neverCacheHTTP10ResponsesWithQuery = r3;
            return this;
        }

        public Builder setRevalidationQueueSize(int r3) {
            this.revalidationQueueSize = r3;
            return this;
        }

        public Builder setSharedCache(boolean r3) {
            this.isSharedCache = r3;
            return this;
        }

        public Builder setWeakETagOnPutDeleteAllowed(boolean r3) {
            this.weakETagOnPutDeleteAllowed = r3;
            return this;
        }
    }

    static {
        DEFAULT = new Builder().build();
    }

    @Deprecated
    public CacheConfig() {
        this.maxObjectSize = 8192;
        this.maxCacheEntries = 1000;
        this.maxUpdateRetries = 1;
        this.allow303Caching = false;
        this.weakETagOnPutDeleteAllowed = false;
        this.heuristicCachingEnabled = false;
        this.heuristicCoefficient = 0.1f;
        this.heuristicDefaultLifetime = 0;
        this.isSharedCache = true;
        this.asynchronousWorkersMax = 1;
        this.asynchronousWorkersCore = 1;
        this.asynchronousWorkerIdleLifetimeSecs = 60;
        this.revalidationQueueSize = 100;
    }

    public static Builder copy(CacheConfig r3) {
        Args.notNull(r3, "Cache config");
        return new Builder().setMaxObjectSize(r3.getMaxObjectSize()).setMaxCacheEntries(r3.getMaxCacheEntries()).setMaxUpdateRetries(r3.getMaxUpdateRetries()).setHeuristicCachingEnabled(r3.isHeuristicCachingEnabled()).setHeuristicCoefficient(r3.getHeuristicCoefficient()).setHeuristicDefaultLifetime(r3.getHeuristicDefaultLifetime()).setSharedCache(r3.isSharedCache()).setAsynchronousWorkersMax(r3.getAsynchronousWorkersMax()).setAsynchronousWorkersCore(r3.getAsynchronousWorkersCore()).setAsynchronousWorkerIdleLifetimeSecs(r3.getAsynchronousWorkerIdleLifetimeSecs()).setRevalidationQueueSize(r3.getRevalidationQueueSize()).setNeverCacheHTTP10ResponsesWithQueryString(r3.isNeverCacheHTTP10ResponsesWithQuery());
    }

    public static Builder custom() {
        return new Builder();
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    protected /* bridge */ /* synthetic */ Object m335clone() throws CloneNotSupportedException {
        return clone();
    }

    public int getAsynchronousWorkerIdleLifetimeSecs() {
        return this.asynchronousWorkerIdleLifetimeSecs;
    }

    public int getAsynchronousWorkersCore() {
        return this.asynchronousWorkersCore;
    }

    public int getAsynchronousWorkersMax() {
        return this.asynchronousWorkersMax;
    }

    public float getHeuristicCoefficient() {
        return this.heuristicCoefficient;
    }

    public long getHeuristicDefaultLifetime() {
        return this.heuristicDefaultLifetime;
    }

    public int getMaxCacheEntries() {
        return this.maxCacheEntries;
    }

    public long getMaxObjectSize() {
        return this.maxObjectSize;
    }

    @Deprecated
    public int getMaxObjectSizeBytes() {
        long r3 = this.maxObjectSize;
        if (r3 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return (int) r3;
    }

    public int getMaxUpdateRetries() {
        return this.maxUpdateRetries;
    }

    public int getRevalidationQueueSize() {
        return this.revalidationQueueSize;
    }

    public boolean is303CachingEnabled() {
        return this.allow303Caching;
    }

    public boolean isHeuristicCachingEnabled() {
        return this.heuristicCachingEnabled;
    }

    public boolean isNeverCacheHTTP10ResponsesWithQuery() {
        return this.neverCacheHTTP10ResponsesWithQuery;
    }

    public boolean isSharedCache() {
        return this.isSharedCache;
    }

    public boolean isWeakETagOnPutDeleteAllowed() {
        return this.weakETagOnPutDeleteAllowed;
    }

    @Deprecated
    public void setAsynchronousWorkerIdleLifetimeSecs(int r3) {
        this.asynchronousWorkerIdleLifetimeSecs = r3;
    }

    @Deprecated
    public void setAsynchronousWorkersCore(int r3) {
        this.asynchronousWorkersCore = r3;
    }

    @Deprecated
    public void setAsynchronousWorkersMax(int r3) {
        this.asynchronousWorkersMax = r3;
    }

    @Deprecated
    public void setHeuristicCachingEnabled(boolean r3) {
        this.heuristicCachingEnabled = r3;
    }

    @Deprecated
    public void setHeuristicCoefficient(float r3) {
        this.heuristicCoefficient = r3;
    }

    @Deprecated
    public void setHeuristicDefaultLifetime(long r3) {
        this.heuristicDefaultLifetime = r3;
    }

    @Deprecated
    public void setMaxCacheEntries(int r3) {
        this.maxCacheEntries = r3;
    }

    @Deprecated
    public void setMaxObjectSize(long r3) {
        this.maxObjectSize = r3;
    }

    @Deprecated
    public void setMaxObjectSizeBytes(int r3) {
        if (r3 <= Integer.MAX_VALUE) goto L6;
        this.maxObjectSize = 2147483647L;
        return;
    L6:
        this.maxObjectSize = r3;
    }

    @Deprecated
    public void setMaxUpdateRetries(int r3) {
        this.maxUpdateRetries = r3;
    }

    @Deprecated
    public void setRevalidationQueueSize(int r3) {
        this.revalidationQueueSize = r3;
    }

    @Deprecated
    public void setSharedCache(boolean r3) {
        this.isSharedCache = r3;
    }

    public String toString() {
        return "[maxObjectSize=" + this.maxObjectSize + ", maxCacheEntries=" + this.maxCacheEntries + ", maxUpdateRetries=" + this.maxUpdateRetries + ", 303CachingEnabled=" + this.allow303Caching + ", weakETagOnPutDeleteAllowed=" + this.weakETagOnPutDeleteAllowed + ", heuristicCachingEnabled=" + this.heuristicCachingEnabled + ", heuristicCoefficient=" + this.heuristicCoefficient + ", heuristicDefaultLifetime=" + this.heuristicDefaultLifetime + ", isSharedCache=" + this.isSharedCache + ", asynchronousWorkersMax=" + this.asynchronousWorkersMax + ", asynchronousWorkersCore=" + this.asynchronousWorkersCore + ", asynchronousWorkerIdleLifetimeSecs=" + this.asynchronousWorkerIdleLifetimeSecs + ", revalidationQueueSize=" + this.revalidationQueueSize + ", neverCacheHTTP10ResponsesWithQuery=" + this.neverCacheHTTP10ResponsesWithQuery + "]";
    }

    protected CacheConfig clone() throws CloneNotSupportedException {
        return (CacheConfig) super.clone();
    }

    CacheConfig(long r3, int r4, int r5, boolean r6, boolean r7, boolean r8, float r9, long r10, boolean r11, int r12, int r13, int r14, int r15, boolean r16) {
        this.maxObjectSize = r3;
        this.maxCacheEntries = r4;
        this.maxUpdateRetries = r5;
        this.allow303Caching = r6;
        this.weakETagOnPutDeleteAllowed = r7;
        this.heuristicCachingEnabled = r8;
        this.heuristicCoefficient = r9;
        this.heuristicDefaultLifetime = r10;
        this.isSharedCache = r11;
        this.asynchronousWorkersMax = r12;
        this.asynchronousWorkersCore = r13;
        this.asynchronousWorkerIdleLifetimeSecs = r14;
        this.revalidationQueueSize = r15;
    }
}

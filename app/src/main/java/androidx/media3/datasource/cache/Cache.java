package androidx.media3.datasource.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.media3.common.util.UnstableApi;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface Cache {
    public static final long UID_UNSET = -1;

    public static class CacheException extends IOException {
        public CacheException(String r3) {
            super(r3);
        }

        public CacheException(Throwable r3) {
            super(r3);
        }

        public CacheException(String r3, Throwable r4) {
            super(r3, r4);
        }
    }

    public interface Listener {
        void onSpanAdded(Cache r3, CacheSpan r4);

        void onSpanRemoved(Cache r3, CacheSpan r4);

        void onSpanTouched(Cache r3, CacheSpan r4, CacheSpan r5);
    }

    NavigableSet<CacheSpan> addListener(String r3, Listener r4);

    @WorkerThread
    void applyContentMetadataMutations(String r3, ContentMetadataMutations r4) throws CacheException;

    @WorkerThread
    void commitFile(File r3, long r4) throws CacheException;

    long getCacheSpace();

    long getCachedBytes(String r3, long r4, long r5);

    long getCachedLength(String r3, long r4, long r5);

    NavigableSet<CacheSpan> getCachedSpans(String r3);

    ContentMetadata getContentMetadata(String r3);

    Set<String> getKeys();

    long getUid();

    boolean isCached(String r3, long r4, long r5);

    @WorkerThread
    void release();

    void releaseHoleSpan(CacheSpan r3);

    void removeListener(String r3, Listener r4);

    @WorkerThread
    void removeResource(String r3);

    @WorkerThread
    void removeSpan(CacheSpan r3);

    @WorkerThread
    File startFile(String r3, long r4, long r5) throws CacheException;

    @WorkerThread
    CacheSpan startReadWrite(String r3, long r4, long r5) throws InterruptedException, CacheException;

    @Nullable
    @WorkerThread
    CacheSpan startReadWriteNonBlocking(String r3, long r4, long r5) throws CacheException;
}

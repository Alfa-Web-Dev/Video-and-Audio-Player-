package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String r3) {
            super(r3);
        }

        public CacheException(Throwable r3) {
            super(r3);
        }
    }

    public interface Listener {
        void onSpanAdded(Cache r3, CacheSpan r4);

        void onSpanRemoved(Cache r3, CacheSpan r4);

        void onSpanTouched(Cache r3, CacheSpan r4, CacheSpan r5);
    }

    @NonNull
    NavigableSet<CacheSpan> addListener(String r3, Listener r4);

    void applyContentMetadataMutations(String r3, ContentMetadataMutations r4) throws CacheException;

    void commitFile(File r3) throws CacheException;

    long getCacheSpace();

    long getCachedLength(String r3, long r4, long r5);

    @NonNull
    NavigableSet<CacheSpan> getCachedSpans(String r3);

    long getContentLength(String r3);

    ContentMetadata getContentMetadata(String r3);

    Set<String> getKeys();

    boolean isCached(String r3, long r4, long r5);

    void release() throws CacheException;

    void releaseHoleSpan(CacheSpan r3);

    void removeListener(String r3, Listener r4);

    void removeSpan(CacheSpan r3) throws CacheException;

    void setContentLength(String r3, long r4) throws CacheException;

    File startFile(String r3, long r4, long r5) throws CacheException;

    CacheSpan startReadWrite(String r3, long r4) throws InterruptedException, CacheException;

    @Nullable
    CacheSpan startReadWriteNonBlocking(String r3, long r4) throws CacheException;
}

package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSourceException;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.FileDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.TeeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public final class CacheDataSource implements DataSource {
    public static final int CACHE_IGNORED_REASON_ERROR = 0;
    public static final int CACHE_IGNORED_REASON_UNSET_LENGTH = 1;
    private static final int CACHE_NOT_IGNORED = -1;
    public static final long DEFAULT_MAX_CACHE_FILE_SIZE = 2097152;
    public static final int FLAG_BLOCK_ON_CACHE = 1;
    public static final int FLAG_IGNORE_CACHE_FOR_UNSET_LENGTH_REQUESTS = 4;
    public static final int FLAG_IGNORE_CACHE_ON_ERROR = 2;
    private static final long MIN_READ_BEFORE_CHECKING_CACHE = 102400;
    private Uri actualUri;
    private final boolean blockOnCache;
    private long bytesRemaining;
    private final Cache cache;
    private final DataSource cacheReadDataSource;
    private final DataSource cacheWriteDataSource;
    private long checkCachePosition;
    private DataSource currentDataSource;
    private boolean currentDataSpecLengthUnset;
    private CacheSpan currentHoleSpan;
    private boolean currentRequestIgnoresCache;

    @Nullable
    private final EventListener eventListener;
    private int flags;
    private final boolean ignoreCacheForUnsetLengthRequests;
    private final boolean ignoreCacheOnError;
    private String key;
    private long readPosition;
    private boolean seenCacheError;
    private long totalCachedBytesRead;
    private final DataSource upstreamDataSource;
    private Uri uri;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CacheIgnoredReason {
    }

    public interface EventListener {
        void onCacheIgnored(int r3);

        void onCachedBytesRead(long r3, long r4);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public CacheDataSource(Cache r7, DataSource r8) {
        this(r7, r8, 0, 2097152);
    }

    private void closeCurrentSource() throws IOException {
        DataSource r3 = this.currentDataSource;
        if (r3 != null) goto L16;
        return;
    L16:
        r3.close();     // Catch: Throwable -> L11
        this.currentDataSource = null;
        this.currentDataSpecLengthUnset = false;
        CacheSpan r4 = this.currentHoleSpan;
        if (r4 == null) goto L18;
        this.cache.releaseHoleSpan(r4);
        this.currentHoleSpan = null;
        return;
    L18:
        return;
    L11:
        th = move-exception;
        this.currentDataSource = null;
        this.currentDataSpecLengthUnset = false;
        CacheSpan r5 = this.currentHoleSpan;
        if (r5 == null) goto L15;
        this.cache.releaseHoleSpan(r5);
        this.currentHoleSpan = null;
    L15:
        throw th;
    }

    private static Uri getRedirectedUriOrDefault(Cache r3, String r4, Uri r5) {
        Uri r6 = ContentMetadataInternal.getRedirectedUri(r3.getContentMetadata(r4));
        if (r6 != null) goto L5;
        return r5;
    L5:
        return r6;
    }

    private void handleBeforeThrow(IOException r3) {
        if (isReadingFromCache() == false) goto L5;
    L8:
        this.seenCacheError = true;
        return;
    L5:
        if ((r3 instanceof Cache.CacheException) == true) goto L8;
    }

    private boolean isBypassingCache() {
        if (this.currentDataSource != this.upstreamDataSource) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean isCausedByPositionOutOfRange(IOException r3) {
    L2:
        if (r1 == null) goto L10;
        if ((r1 instanceof DataSourceException) == false) goto L9;
        if (((DataSourceException) r1).reason != 0) goto L9;
        return true;
    L9:
        Throwable r4 = r4.getCause();
        goto L2
    L10:
        return false;
    }

    private boolean isReadingFromCache() {
        if (this.currentDataSource != this.cacheReadDataSource) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean isReadingFromUpstream() {
        return !isReadingFromCache();
    }

    private boolean isWritingToCache() {
        if (this.currentDataSource != this.cacheWriteDataSource) goto L6;
        return true;
    L6:
        return false;
    }

    private void notifyBytesRead() {
        EventListener r3 = this.eventListener;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.totalCachedBytesRead <= 0) goto L9;
        r3.onCachedBytesRead(this.cache.getCacheSpace(), this.totalCachedBytesRead);
        this.totalCachedBytesRead = 0;
        return;
    }

    private void notifyCacheIgnored(int r3) {
        EventListener r4 = this.eventListener;
        if (r4 == null) goto L6;
        r4.onCacheIgnored(r3);
        return;
    }

    private void openNextSource(boolean r17) throws IOException {
        if (this.currentRequestIgnoresCache == false) goto L6;
        CacheSpan r3 = null;
    L13:
        if (r3 != null) goto L18;
        DataSource r4 = this.upstreamDataSource;
        DataSpec r5 = new DataSpec(this.uri, this.readPosition, this.bytesRemaining, this.key, this.flags);
    L15:
        DataSpec r7 = r5;
    L16:
        CacheSpan r6 = r3;
    L35:
        if (this.currentRequestIgnoresCache == false) goto L37;
    L39:
        long r8 = Long.MAX_VALUE;
    L40:
        this.checkCachePosition = r8;
        if (r17 == false) goto L52;
        Assertions.checkState(isBypassingCache());
        if (r4 == this.upstreamDataSource) goto L80;
        closeCurrentSource();     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        if (r6.isHoleSpan() == false) goto L51;
        this.cache.releaseHoleSpan(r6);
    L51:
        throw th;
    L80:
        return;
    L52:
        if (r6 != null) goto L54;
    L56:
        this.currentDataSource = r4;
        if (r7.length != (-1)) goto L59;
        boolean r9 = true;
    L60:
        this.currentDataSpecLengthUnset = r9;
        long r10 = r4.open(r7);
        ContentMetadataMutations r11 = new ContentMetadataMutations();
        if (this.currentDataSpecLengthUnset == false) goto L66;
        if (r10 == (-1)) goto L66;
        this.bytesRemaining = r10;
        ContentMetadataInternal.setContentLength(r11, this.readPosition + r10);
    L66:
        if (isReadingFromUpstream() == false) goto L72;
        Uri r12 = this.currentDataSource.getUri();
        this.actualUri = r12;
        if (this.uri.equals(r12) == true) goto L70;
        ContentMetadataInternal.setRedirectedUri(r11, this.actualUri);
        goto L72
    L70:
        ContentMetadataInternal.removeRedirectedUri(r11);
    L72:
        if (isWritingToCache() == false) goto L79;
        this.cache.applyContentMetadataMutations(this.key, r11);
        return;
    L79:
        return;
    L59:
        r9 = false;
        goto L60
    L54:
        if (r6.isHoleSpan() == false) goto L56;
        this.currentHoleSpan = r6;
        goto L56
    L37:
        if (r4 != this.upstreamDataSource) goto L39;
        r8 = this.readPosition + MIN_READ_BEFORE_CHECKING_CACHE;
        goto L40
    L18:
        if (r3.isCached == false) goto L24;
        Uri r13 = Uri.fromFile(r3.file);
        long r14 = this.readPosition - r3.position;
        long r15 = r3.length - r14;
        long r16 = this.bytesRemaining;
        if (r16 == (-1)) goto L22;
        r15 = Math.min(r15, r16);
    L22:
        r5 = new DataSpec(r13, this.readPosition, r14, r15, this.key, this.flags);
        r4 = this.cacheReadDataSource;
        goto L15
    L24:
        if (r3.isOpenEnded() == false) goto L27;
        long r18 = this.bytesRemaining;
    L30:
        r7 = new DataSpec(this.uri, this.readPosition, r18, this.key, this.flags);
        DataSource r19 = this.cacheWriteDataSource;
        if (r19 == null) goto L33;
        r4 = r19;
        goto L16
    L33:
        DataSource r20 = this.upstreamDataSource;
        this.cache.releaseHoleSpan(r3);
        r6 = null;
        r4 = r20;
        goto L35
    L27:
        r18 = r3.length;
        long r21 = this.bytesRemaining;
        if (r21 == (-1)) goto L30;
        r18 = Math.min(r18, r21);
        goto L30
    L6:
        if (this.blockOnCache == true) goto L75;
        r3 = this.cache.startReadWriteNonBlocking(this.key, this.readPosition);
        goto L13
    L75:
        r3 = this.cache.startReadWrite(this.key, this.readPosition);     // Catch: InterruptedException -> L9
    L9:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException();
    }

    private void setNoBytesRemainingAndMaybeStoreLength() throws IOException {
        this.bytesRemaining = 0;
        if (isWritingToCache() == false) goto L6;
        this.cache.setContentLength(this.key, this.readPosition);
        return;
    }

    private int shouldIgnoreCacheForRequest(DataSpec r5) {
        if (this.ignoreCacheOnError == false) goto L9;
        if (this.seenCacheError == false) goto L9;
        return 0;
    L9:
        if (this.ignoreCacheForUnsetLengthRequests == true) goto L11;
        return -1;
    L11:
        if (r5.length != (-1)) goto L16;
        return 1;
    L16:
        return -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.uri = null;
        this.actualUri = null;
        notifyBytesRead();
        closeCurrentSource();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        handleBeforeThrow(e);
        throw e;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.actualUri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r7) throws IOException {
        String r3 = CacheUtil.getKey(r7);     // Catch: IOException -> L9
        this.key = r3;     // Catch: IOException -> L9
        Uri r4 = r7.uri;     // Catch: IOException -> L9
        this.uri = r4;     // Catch: IOException -> L9
        this.actualUri = getRedirectedUriOrDefault(this.cache, r3, r4);     // Catch: IOException -> L9
        this.flags = r7.flags;     // Catch: IOException -> L9
        this.readPosition = r7.position;     // Catch: IOException -> L9
        int r5 = shouldIgnoreCacheForRequest(r7);     // Catch: IOException -> L9
        if (r5 == (-1)) goto L5;
        boolean r6 = true;
    L6:
        this.currentRequestIgnoresCache = r6;     // Catch: IOException -> L9
        if (r6 == false) goto L11;
        notifyCacheIgnored(r5);     // Catch: IOException -> L9
    L11:
        long r8 = r7.length;     // Catch: IOException -> L9
        if (r8 == (-1)) goto L14;
    L23:
        this.bytesRemaining = r8;     // Catch: IOException -> L9
    L24:
        openNextSource(false);     // Catch: IOException -> L9
        return this.bytesRemaining;
    L14:
        if (this.currentRequestIgnoresCache == true) goto L23;
        long r9 = this.cache.getContentLength(this.key);     // Catch: IOException -> L9
        this.bytesRemaining = r9;     // Catch: IOException -> L9
        if (r9 == (-1)) goto L24;
        long r10 = r9 - r7.position;     // Catch: IOException -> L9
        this.bytesRemaining = r10;     // Catch: IOException -> L9
        if (r10 > 0) goto L24;
        throw new DataSourceException(0);     // Catch: IOException -> L9
    L5:
        r6 = false;
    L9:
        e = move-exception;
        handleBeforeThrow(e);
        throw e;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r10, int r11, int r12) throws IOException {
        if (r12 != 0) goto L6;
        return 0;
    L6:
        if (this.bytesRemaining != 0) goto L42;
        return -1;
    L42:
    L11:
        e = move-exception;
        if (this.currentDataSpecLengthUnset == true) goto L37;
    L40:
        handleBeforeThrow(e);
        throw e;
    L37:
        if (isCausedByPositionOutOfRange(e) == false) goto L40;
        setNoBytesRemainingAndMaybeStoreLength();
        return -1;
    L9:
        if (this.readPosition < this.checkCachePosition) goto L13;
        openNextSource(true);     // Catch: IOException -> L11
    L13:
        int r3 = this.currentDataSource.read(r10, r11, r12);     // Catch: IOException -> L11
        if (r3 == (-1)) goto L23;
        if (isReadingFromCache() == false) goto L18;
        this.totalCachedBytesRead += (long) r3;     // Catch: IOException -> L11
    L18:
        long r4 = r3;
        this.readPosition += r4;     // Catch: IOException -> L11
        long r13 = this.bytesRemaining;     // Catch: IOException -> L11
        if (r13 == (-1)) goto L31;
        this.bytesRemaining = r13 - r4;     // Catch: IOException -> L11
        return r3;
    L31:
        return r3;
    L23:
        if (this.currentDataSpecLengthUnset == false) goto L26;
        setNoBytesRemainingAndMaybeStoreLength();     // Catch: IOException -> L11
        return r3;
    L26:
        long r7 = this.bytesRemaining;     // Catch: IOException -> L11
        if (r7 <= 0) goto L29;
    L32:
        closeCurrentSource();     // Catch: IOException -> L11
        openNextSource(false);     // Catch: IOException -> L11
        return read(r10, r11, r12);
    L29:
        if (r7 != (-1)) goto L31;
        goto L31
    }

    public CacheDataSource(Cache r7, DataSource r8, int r9) {
        this(r7, r8, r9, 2097152);
    }

    public CacheDataSource(Cache r8, DataSource r9, int r10, long r11) {
        this(r8, r9, new FileDataSource(), new CacheDataSink(r8, r11), r10, null);
    }

    public CacheDataSource(Cache r3, DataSource r4, DataSource r5, DataSink r6, int r7, @Nullable EventListener r8) {
        this.cache = r3;
        this.cacheReadDataSource = r5;
        boolean r9 = false;
        if ((r7 & 1) == 0) goto L5;
        boolean r10 = true;
    L6:
        this.blockOnCache = r10;
        if ((r7 & 2) == 0) goto L9;
        boolean r11 = true;
    L10:
        this.ignoreCacheOnError = r11;
        if ((r7 & 4) == 0) goto L13;
        r9 = true;
    L13:
        this.ignoreCacheForUnsetLengthRequests = r9;
        this.upstreamDataSource = r4;
        if (r6 == null) goto L16;
        this.cacheWriteDataSource = new TeeDataSource(r4, r6);
    L17:
        this.eventListener = r8;
        return;
    L16:
        this.cacheWriteDataSource = null;
        goto L17
    L9:
        r11 = false;
        goto L10
    L5:
        r10 = false;
        goto L6
    }
}

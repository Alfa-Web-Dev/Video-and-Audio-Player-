package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
final class CachedContent {
    private static final int VERSION_MAX = Integer.MAX_VALUE;
    private static final int VERSION_METADATA_INTRODUCED = 2;
    private final TreeSet<SimpleCacheSpan> cachedSpans;
    public final int id;
    public final String key;
    private boolean locked;
    private DefaultContentMetadata metadata;

    public CachedContent(int r3, String r4) {
        this.id = r3;
        this.key = r4;
        this.metadata = DefaultContentMetadata.EMPTY;
        this.cachedSpans = new TreeSet();
    }

    public static CachedContent readFromStream(int r3, DataInputStream r4) throws IOException {
        CachedContent r5 = new CachedContent(r4.readInt(), r4.readUTF());
        if (r3 >= 2) goto L6;
        long r6 = r4.readLong();
        ContentMetadataMutations r7 = new ContentMetadataMutations();
        ContentMetadataInternal.setContentLength(r7, r6);
        r5.applyMetadataMutations(r7);
        return r5;
    L6:
        r5.metadata = DefaultContentMetadata.readFromStream(r4);
        return r5;
    }

    public void addSpan(SimpleCacheSpan r3) {
        this.cachedSpans.add(r3);
    }

    public boolean applyMetadataMutations(ContentMetadataMutations r3) {
        DefaultContentMetadata r4 = this.metadata;
        DefaultContentMetadata r5 = r4.copyWithMutationsApplied(r3);
        this.metadata = r5;
        return !r5.equals(r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (CachedContent.class != r5.getClass()) goto L19;
        CachedContent r6 = (CachedContent) r5;
        if (this.id != r6.id) goto L19;
        if (this.key.equals(r6.key) == false) goto L19;
        if (this.cachedSpans.equals(r6.cachedSpans) == false) goto L19;
        if (this.metadata.equals(r6.metadata) == false) goto L19;
        return true;
    }

    public long getCachedBytesLength(long r11, long r13) {
        SimpleCacheSpan r3 = getSpan(r11);
        if (r3.isHoleSpan() == true) goto L5;
        long r4 = r11 + r13;
        long r5 = r3.position + r3.length;
        if (r5 >= r4) goto L21;
        Iterator<SimpleCacheSpan> r6 = this.cachedSpans.tailSet(r3, false).iterator();
    L14:
        if (r6.hasNext() == false) goto L21;
        SimpleCacheSpan r7 = r6.next();
        long r8 = r7.position;
        if (r8 > r5) goto L21;
        r5 = Math.max(r5, r8 + r7.length);
        if (r5 < r4) goto L14;
    L21:
        return Math.min(r5 - r11, r13);
    L5:
        if (r3.isOpenEnded() == false) goto L7;
        long r12 = Long.MAX_VALUE;
    L9:
        return -Math.min(r12, r13);
    L7:
        r12 = r3.length;
        goto L9
    }

    public ContentMetadata getMetadata() {
        return this.metadata;
    }

    public SimpleCacheSpan getSpan(long r7) {
        SimpleCacheSpan r3 = SimpleCacheSpan.createLookup(this.key, r7);
        SimpleCacheSpan r4 = this.cachedSpans.floor(r3);
        if (r4 != null) goto L5;
    L7:
        SimpleCacheSpan r5 = this.cachedSpans.ceiling(r3);
        if (r5 != null) goto L12;
        return SimpleCacheSpan.createOpenHole(this.key, r7);
    L12:
        return SimpleCacheSpan.createClosedHole(this.key, r7, r5.position - r7);
    L5:
        if ((r4.position + r4.length) <= r7) goto L7;
        return r4;
    }

    public TreeSet<SimpleCacheSpan> getSpans() {
        return this.cachedSpans;
    }

    public int hashCode() {
        return (headerHashCode(Integer.MAX_VALUE) * 31) + this.cachedSpans.hashCode();
    }

    public int headerHashCode(int r6) {
        int r3 = (this.id * 31) + this.key.hashCode();
        if (r6 >= 2) goto L7;
        long r4 = ContentMetadataInternal.getContentLength(this.metadata);
        int r5 = r3 * 31;
        int r7 = (int) (r4 ^ (r4 >>> 32));
    L6:
        return r5 + r7;
    L7:
        r5 = r3 * 31;
        r7 = this.metadata.hashCode();
        goto L6
    }

    public boolean isEmpty() {
        return this.cachedSpans.isEmpty();
    }

    public boolean isLocked() {
        return this.locked;
    }

    public boolean removeSpan(CacheSpan r3) {
        if (this.cachedSpans.remove(r3) == false) goto L6;
        r3.file.delete();
        return true;
    L6:
        return false;
    }

    public void setLocked(boolean r3) {
        this.locked = r3;
    }

    public SimpleCacheSpan touch(SimpleCacheSpan r5) throws Cache.CacheException {
        Assertions.checkState(this.cachedSpans.remove(r5));
        SimpleCacheSpan r3 = r5.copyWithUpdatedLastAccessTime(this.id);
        if (r5.file.renameTo(r3.file) == false) goto L7;
        this.cachedSpans.add(r3);
        return r3;
    L7:
        throw new Cache.CacheException("Renaming of " + r5.file + " to " + r3.file + " failed.");
    }

    public void writeToStream(DataOutputStream r3) throws IOException {
        r3.writeInt(this.id);
        r3.writeUTF(this.key);
        this.metadata.writeToStream(r3);
    }
}

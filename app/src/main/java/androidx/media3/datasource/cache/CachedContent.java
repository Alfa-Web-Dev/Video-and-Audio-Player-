package androidx.media3.datasource.cache;

import androidx.annotation.Nullable;
import androidx.media3.common.util.Log;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
final class CachedContent {
    private static final String TAG = "CachedContent";
    private final TreeSet<SimpleCacheSpan> cachedSpans;
    public final int id;
    public final String key;
    private final ArrayList<Range> lockedRanges;
    private DefaultContentMetadata metadata;

    private static final class Range {
        public final long length;
        public final long position;

        public Range(long r3, long r4) {
            this.position = r3;
            this.length = r4;
        }

        public boolean contains(long r8, long r10) {
            long r3 = this.length;
            if (r3 != (-1)) goto L9;
            if (r8 < this.position) goto L7;
            return true;
        L7:
            return false;
        L9:
            if (r10 != (-1)) goto L11;
            return false;
        L11:
            long r4 = this.position;
            if (r4 <= r8) goto L14;
        L16:
            return false;
        L14:
            if ((r8 + r10) > (r4 + r3)) goto L16;
            return true;
        }

        public boolean intersects(long r8, long r10) {
            long r3 = this.position;
            if (r3 > r8) goto L12;
            long r11 = this.length;
            if (r11 != (-1)) goto L7;
        L10:
            return true;
        L7:
            if ((r3 + r11) > r8) goto L10;
            return false;
        L12:
            if (r10 != (-1)) goto L14;
        L17:
            return true;
        L14:
            if ((r8 + r10) > r3) goto L17;
            return false;
        }
    }

    public CachedContent(int r3, String r4) {
        this(r3, r4, DefaultContentMetadata.EMPTY);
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

    public long getCachedBytesLength(long r10, long r12) {
        boolean r3 = true;
        if (r10 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r12 >= 0) goto L10;
        r3 = false;
    L10:
        Preconditions.d(r3);
        SimpleCacheSpan r5 = getSpan(r10, r12);
        long r6 = Long.MAX_VALUE;
        if (r5.isHoleSpan() == true) goto L13;
        long r7 = r10 + r12;
        if (r7 < 0) goto L22;
        r6 = r7;
    L22:
        long r8 = r5.position + r5.length;
        if (r8 >= r6) goto L33;
        Iterator<SimpleCacheSpan> r9 = this.cachedSpans.tailSet(r5, false).iterator();
    L26:
        if (r9.hasNext() == false) goto L33;
        SimpleCacheSpan r11 = r9.next();
        long r13 = r11.position;
        if (r13 > r8) goto L33;
        r8 = Math.max(r8, r13 + r11.length);
        if (r8 < r6) goto L26;
    L33:
        return Math.min(r8 - r10, r12);
    L13:
        if (r5.isOpenEnded() == true) goto L17;
        r6 = r5.length;
    L17:
        return -Math.min(r6, r12);
    L5:
        r4 = false;
        goto L6
    }

    public DefaultContentMetadata getMetadata() {
        return this.metadata;
    }

    public SimpleCacheSpan getSpan(long r7, long r9) {
        SimpleCacheSpan r3 = SimpleCacheSpan.createLookup(this.key, r7);
        SimpleCacheSpan r4 = this.cachedSpans.floor(r3);
        if (r4 != null) goto L5;
    L7:
        SimpleCacheSpan r5 = this.cachedSpans.ceiling(r3);
        if (r5 == null) goto L14;
        long r6 = r5.position - r7;
        if (r9 != (-1)) goto L12;
        r9 = r6;
        goto L14
    L12:
        r9 = Math.min(r6, r9);
    L14:
        return SimpleCacheSpan.createHole(this.key, r7, r9);
    L5:
        if ((r4.position + r4.length) <= r7) goto L7;
        return r4;
    }

    public TreeSet<SimpleCacheSpan> getSpans() {
        return this.cachedSpans;
    }

    public int hashCode() {
        return (((this.id * 31) + this.key.hashCode()) * 31) + this.metadata.hashCode();
    }

    public boolean isEmpty() {
        return this.cachedSpans.isEmpty();
    }

    public boolean isFullyLocked(long r4, long r6) {
        int r3 = 0;
    L4:
        if (r3 >= this.lockedRanges.size()) goto L10;
        if (this.lockedRanges.get(r3).contains(r4, r6) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public boolean isFullyUnlocked() {
        return this.lockedRanges.isEmpty();
    }

    public boolean lockRange(long r4, long r6) {
        int r3 = 0;
    L4:
        if (r3 >= this.lockedRanges.size()) goto L9;
        if (this.lockedRanges.get(r3).intersects(r4, r6) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return false;
    L9:
        this.lockedRanges.add(new Range(r4, r6));
        return true;
    }

    public boolean removeSpan(CacheSpan r3) {
        if (this.cachedSpans.remove(r3) == false) goto L9;
        File r4 = r3.file;
        if (r4 == null) goto L11;
        r4.delete();
        return true;
    L11:
        return true;
    L9:
        return false;
    }

    public SimpleCacheSpan setLastTouchTimestamp(SimpleCacheSpan r8, long r9, boolean r11) {
        Preconditions.z(this.cachedSpans.remove(r8));
        File r3 = (File) Preconditions.t(r8.file);
        if (r11 == false) goto L8;
        long r5 = r9;
        File r10 = SimpleCacheSpan.getCacheFile((File) Preconditions.t(r3.getParentFile()), this.id, r8.position, r5);
        if (r3.renameTo(r10) == false) goto L7;
        r3 = r10;
    L9:
        SimpleCacheSpan r12 = r8.copyWithFileAndLastTouchTimestamp(r3, r5);
        this.cachedSpans.add(r12);
        return r12;
    L7:
        Log.w(TAG, "Failed to rename " + r3 + " to " + r10);
        goto L9
    L8:
        r5 = r9;
        goto L9
    }

    public void unlockRange(long r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.lockedRanges.size()) goto L11;
        if (this.lockedRanges.get(r3).position == r4) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        this.lockedRanges.remove(r3);
        return;
    L11:
        throw new IllegalStateException();
    }

    public CachedContent(int r3, String r4, DefaultContentMetadata r5) {
        this.id = r3;
        this.key = r4;
        this.metadata = r5;
        this.cachedSpans = new TreeSet();
        this.lockedRanges = new ArrayList();
    }
}

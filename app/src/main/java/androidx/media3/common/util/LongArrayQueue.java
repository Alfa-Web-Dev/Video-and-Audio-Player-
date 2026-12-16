package androidx.media3.common.util;

import androidx.annotation.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class LongArrayQueue {
    public static final int DEFAULT_INITIAL_CAPACITY = 16;
    private long[] data;
    private int headIndex;
    private int size;
    private int tailIndex;
    private int wrapAroundMask;

    public LongArrayQueue() {
        this(16);
    }

    private void doubleArraySize() {
        long[] r3 = this.data;
        int r4 = r3.length << 1;
        if (r4 < 0) goto L7;
        long[] r5 = new long[r4];
        int r6 = r3.length;
        int r7 = this.headIndex;
        int r8 = r6 - r7;
        System.arraycopy(r3, r7, r5, 0, r8);
        System.arraycopy(this.data, 0, r5, r8, r7);
        this.headIndex = 0;
        this.tailIndex = this.size - 1;
        this.data = r5;
        this.wrapAroundMask = r5.length - 1;
        return;
    L7:
        throw new IllegalStateException();
    }

    public void add(long r3) {
        if (this.size != this.data.length) goto L5;
        doubleArraySize();
    L5:
        int r4 = (this.tailIndex + 1) & this.wrapAroundMask;
        this.tailIndex = r4;
        this.data[r4] = r3;
        this.size++;
    }

    @VisibleForTesting
    int capacity() {
        return this.data.length;
    }

    public void clear() {
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
    }

    public long element() {
        if (this.size == 0) goto L7;
        return this.data[this.headIndex];
    L7:
        throw new NoSuchElementException();
    }

    public boolean isEmpty() {
        if (this.size != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public long remove() {
        int r3 = this.size;
        if (r3 == 0) goto L7;
        long[] r4 = this.data;
        int r5 = this.headIndex;
        long r6 = r4[r5];
        this.headIndex = this.wrapAroundMask & (r5 + 1);
        this.size = r3 - 1;
        return r6;
    L7:
        throw new NoSuchElementException();
    }

    public int size() {
        return this.size;
    }

    public LongArrayQueue(int r4) {
        if (r4 >= 0) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.d(r3);
        if (r4 != 0) goto L12;
        r4 = 1;
    L12:
        if (Integer.bitCount(r4) == 1) goto L14;
        r4 = Integer.highestOneBit(r4 - 1) << 1;
    L14:
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
        long[] r5 = new long[r4];
        this.data = r5;
        this.wrapAroundMask = r5.length - 1;
        return;
    L5:
        if (r4 > 1073741824) goto L7;
        r3 = true;
        goto L8
    }
}

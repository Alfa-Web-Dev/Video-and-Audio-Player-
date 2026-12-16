package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values;

    public LongArray() {
        this(32);
    }

    public void add(long r4) {
        int r3 = this.size;
        long[] r5 = this.values;
        if (r3 != r5.length) goto L5;
        this.values = Arrays.copyOf(r5, r3 * 2);
    L5:
        long[] r6 = this.values;
        int r7 = this.size;
        this.size = r7 + 1;
        r6[r7] = r4;
    }

    public void addAll(long[] r6) {
        int r3 = this.size + r6.length;
        long[] r4 = this.values;
        if (r3 <= r4.length) goto L5;
        this.values = Arrays.copyOf(r4, Math.max(r4.length * 2, r3));
    L5:
        System.arraycopy(r6, 0, this.values, this.size, r6.length);
        this.size = r3;
    }

    public long get(int r4) {
        if (r4 < 0) goto L8;
        if (r4 >= this.size) goto L8;
        return this.values[r4];
    L8:
        throw new IndexOutOfBoundsException("Invalid index " + r4 + ", size is " + this.size);
    }

    public int size() {
        return this.size;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.values, this.size);
    }

    public LongArray(int r3) {
        this.values = new long[r3];
    }
}

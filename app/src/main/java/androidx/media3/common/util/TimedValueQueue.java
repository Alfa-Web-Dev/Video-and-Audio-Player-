package androidx.media3.common.util;

import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TimedValueQueue<V> {
    private static final int INITIAL_BUFFER_SIZE = 10;
    private int first;
    private int size;
    private long[] timestamps;
    private V[] values;

    public TimedValueQueue() {
        this(10);
    }

    private void addUnchecked(long r5, V r7) {
        int r3 = this.first;
        int r4 = this.size;
        V[] r6 = this.values;
        int r8 = (r3 + r4) % r6.length;
        this.timestamps[r8] = r5;
        r6[r8] = r7;
        this.size = r4 + 1;
    }

    private void clearBufferOnTimeDiscontinuity(long r4) {
        int r3 = this.size;
        if (r3 > 0) goto L5;
        return;
    L5:
        if (r4 > this.timestamps[((this.first + r3) - 1) % this.values.length]) goto L9;
        clear();
        return;
    }

    private void doubleCapacityIfFull() {
        int r3 = this.values.length;
        if (this.size >= r3) goto L5;
        return;
    L5:
        int r4 = r3 * 2;
        long[] r5 = new long[r4];
        V[] r6 = (V[]) newArray(r4);
        int r7 = this.first;
        int r8 = r3 - r7;
        System.arraycopy(this.timestamps, r7, r5, 0, r8);
        System.arraycopy(this.values, this.first, r6, 0, r8);
        int r9 = this.first;
        if (r9 <= 0) goto L8;
        System.arraycopy(this.timestamps, 0, r5, r8, r9);
        System.arraycopy(this.values, 0, r6, r8, this.first);
    L8:
        this.timestamps = r5;
        this.values = r6;
        this.first = 0;
    }

    private static <V> V[] newArray(int r3) {
        return (V[]) new Object[r3];
    }

    @Nullable
    private V popFirst() {
        if (this.size <= 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.z(r3);
        V[] r4 = this.values;
        int r5 = this.first;
        V r6 = r4[r5];
        r4[r5] = null;
        this.first = (r5 + 1) % r4.length;
        this.size--;
        return r6;
    L5:
        r3 = false;
        goto L6
    }

    public synchronized void add(long r3, V r4) {
        monitor-enter(this);
        clearBufferOnTimeDiscontinuity(r3);     // Catch: Throwable -> L6
        doubleCapacityIfFull();     // Catch: Throwable -> L6
        addUnchecked(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void clear() {
        monitor-enter(this);
        this.first = 0;     // Catch: Throwable -> L7
        this.size = 0;     // Catch: Throwable -> L7
        Arrays.fill(this.values, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized V poll(long r3) {
        monitor-enter(this);
        V r4 = poll(r3, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized V pollFirst() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.size != 0) goto L6;
        V r3 = null;
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = popFirst();     // Catch: Throwable -> L9
        goto L7
    }

    @Nullable
    public synchronized V pollFloor(long r3) {
        monitor-enter(this);
        V r4 = poll(r3, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized int size() {
        monitor-enter(this);
        int r3 = this.size;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public TimedValueQueue(int r3) {
        this.timestamps = new long[r3];
        this.values = (V[]) newArray(r3);
    }

    @Nullable
    private V poll(long r8, boolean r10) {
        V r3 = null;
        long r4 = Long.MAX_VALUE;
    L4:
        if (this.size <= 0) goto L12;
        long r5 = r8 - this.timestamps[this.first];
        if (r5 >= 0) goto L11;
        if (r10 == true) goto L12;
        if ((-r5) >= r4) goto L12;
    L11:
        r3 = popFirst();
        r4 = r5;
    L12:
        return r3;
    }
}

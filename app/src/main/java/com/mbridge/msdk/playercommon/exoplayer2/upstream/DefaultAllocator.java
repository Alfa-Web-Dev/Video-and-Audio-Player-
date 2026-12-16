package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultAllocator implements Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;
    private final Allocation[] singleAllocationReleaseHolder;
    private int targetBufferSize;
    private final boolean trimOnReset;

    public DefaultAllocator(boolean r3, int r4) {
        this(r3, r4, 0);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized Allocation allocate() {
        monitor-enter(this);
        this.allocatedCount++;     // Catch: Throwable -> L6
        int r3 = this.availableCount;     // Catch: Throwable -> L6
        if (r3 <= 0) goto L8;
        Allocation[] r4 = this.availableAllocations;     // Catch: Throwable -> L6
        int r5 = r3 - 1;     // Catch: Throwable -> L6
        this.availableCount = r5;     // Catch: Throwable -> L6
        Allocation r6 = r4[r5];     // Catch: Throwable -> L6
        r4[r5] = null;     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return r6;
    L8:
        r6 = new Allocation(new byte[this.individualAllocationSize], 0);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.individualAllocationSize;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized int getTotalBytesAllocated() {
        monitor-enter(this);
        int r3 = this.allocatedCount * this.individualAllocationSize;
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized void release(Allocation r3) {
        monitor-enter(this);
        Allocation[] r4 = this.singleAllocationReleaseHolder;     // Catch: Throwable -> L6
        r4[0] = r3;     // Catch: Throwable -> L6
        release(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void reset() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.trimOnReset == false) goto L9;
        setTargetBufferSize(0);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public synchronized void setTargetBufferSize(int r3) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (r3 >= this.targetBufferSize) goto L6;
        boolean r4 = true;
    L7:
        this.targetBufferSize = r3;     // Catch: Throwable -> L11
        if (r4 == false) goto L13;
        trim();     // Catch: Throwable -> L11
    L13:
        monitor-exit(this);
        return;
    L6:
        r4 = false;
        goto L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized void trim() {
        monitor-enter(this);
        int r3 = 0;
        int r4 = Math.max(0, Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);     // Catch: Throwable -> L18
        int r5 = this.availableCount;     // Catch: Throwable -> L18
        if (r4 < r5) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.initialAllocationBlock == null) goto L24;
        int r6 = r5 - 1;     // Catch: Throwable -> L18
    L10:
        if (r3 > r6) goto L20;
        Allocation[] r7 = this.availableAllocations;     // Catch: Throwable -> L18
        Allocation r8 = r7[r3];     // Catch: Throwable -> L18
        byte[] r9 = r8.data;     // Catch: Throwable -> L18
        byte[] r10 = this.initialAllocationBlock;     // Catch: Throwable -> L18
        if (r9 == r10) goto L13;
        Allocation r11 = r7[r6];     // Catch: Throwable -> L18
        if (r11.data != r10) goto L16;
        r7[r3] = r11;     // Catch: Throwable -> L18
        r7[r6] = r8;     // Catch: Throwable -> L18
        r6 = r6 - 1;     // Catch: Throwable -> L18
        r3 = r3 + 1;     // Catch: Throwable -> L18
        goto L10
    L16:
        r6 = r6 - 1;     // Catch: Throwable -> L18
        goto L10
    L13:
        r3 = r3 + 1;     // Catch: Throwable -> L18
        goto L10
    L20:
        r4 = Math.max(r4, r3);     // Catch: Throwable -> L18
        if (r4 < this.availableCount) goto L24;
        monitor-exit(this);
        return;
    L24:
        Arrays.fill(this.availableAllocations, r4, this.availableCount, null);     // Catch: Throwable -> L18
        this.availableCount = r4;     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public DefaultAllocator(boolean r6, int r7, int r8) {
        int r3 = 0;
        if (r7 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        if (r8 < 0) goto L9;
        boolean r5 = true;
    L10:
        Assertions.checkArgument(r5);
        this.trimOnReset = r6;
        this.individualAllocationSize = r7;
        this.availableCount = r8;
        this.availableAllocations = new Allocation[r8 + 100];
        if (r8 <= 0) goto L15;
        this.initialAllocationBlock = new byte[r8 * r7];
    L13:
        if (r3 >= r8) goto L16;
        this.availableAllocations[r3] = new Allocation(this.initialAllocationBlock, r3 * r7);
        r3 = r3 + 1;
    L16:
        this.singleAllocationReleaseHolder = new Allocation[1];
        return;
    L15:
        this.initialAllocationBlock = null;
        goto L16
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator
    public synchronized void release(Allocation[] r7) {
        monitor-enter(this);
        int r3 = this.availableCount;     // Catch: Throwable -> L6
        int r4 = r7.length + r3;     // Catch: Throwable -> L6
        Allocation[] r5 = this.availableAllocations;     // Catch: Throwable -> L6
        if (r4 < r5.length) goto L8;
        this.availableAllocations = (Allocation[]) Arrays.copyOf(r5, Math.max(r5.length * 2, r3 + r7.length));     // Catch: Throwable -> L6
    L8:
        int r6 = r7.length;     // Catch: Throwable -> L6
        int r8 = 0;
    L9:
        if (r8 >= r6) goto L18;
        Allocation r9 = r7[r8];     // Catch: Throwable -> L6
        byte[] r10 = r9.data;     // Catch: Throwable -> L6
        if (r10 == this.initialAllocationBlock) goto L17;
        if (r10.length == this.individualAllocationSize) goto L17;
        throw new IllegalArgumentException("Unexpected allocation: " + System.identityHashCode(r9.data) + ", " + System.identityHashCode(this.initialAllocationBlock) + ", " + r9.data.length + ", " + this.individualAllocationSize);     // Catch: Throwable -> L6
    L17:
        Allocation[] r11 = this.availableAllocations;     // Catch: Throwable -> L6
        int r12 = this.availableCount;     // Catch: Throwable -> L6
        this.availableCount = r12 + 1;     // Catch: Throwable -> L6
        r11[r12] = r9;     // Catch: Throwable -> L6
        r8 = r8 + 1;     // Catch: Throwable -> L6
        goto L9
    L18:
        this.allocatedCount -= r7.length;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}

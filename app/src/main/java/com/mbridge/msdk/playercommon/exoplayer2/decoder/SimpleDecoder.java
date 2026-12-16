package com.mbridge.msdk.playercommon.exoplayer2.decoder;

import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.lang.Exception;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends Exception> implements Decoder<I, O, E> {
    private int availableInputBufferCount;
    private final I[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final O[] availableOutputBuffers;
    private final Thread decodeThread;
    private I dequeuedInputBuffer;
    private E exception;
    private boolean flushed;
    private final Object lock;
    private final ArrayDeque<I> queuedInputBuffers;
    private final ArrayDeque<O> queuedOutputBuffers;
    private boolean released;
    private int skippedOutputBufferCount;

    protected SimpleDecoder(I[] r4, O[] r5) {
        this.lock = new Object();
        this.queuedInputBuffers = new ArrayDeque();
        this.queuedOutputBuffers = new ArrayDeque();
        this.availableInputBuffers = r4;
        this.availableInputBufferCount = r4.length;
        int r6 = 0;
        int r3 = 0;
    L4:
        if (r3 >= this.availableInputBufferCount) goto L6;
        ((I[]) this.availableInputBuffers)[r3] = createInputBuffer();
        r3 = r3 + 1;
        goto L4
    L6:
        this.availableOutputBuffers = r5;
        this.availableOutputBufferCount = r5.length;
    L8:
        if (r6 >= this.availableOutputBufferCount) goto L10;
        ((O[]) this.availableOutputBuffers)[r6] = createOutputBuffer();
        r6 = r6 + 1;
        goto L8
    L10:
        Thread r7 = new AnonymousClass1(this);
        this.decodeThread = r7;
        r7.start();
    }

    static /* synthetic */ void access$000(SimpleDecoder r3) {
        r3.run();
    }

    private boolean canDecodeBuffer() {
        if (this.queuedInputBuffers.isEmpty() == false) goto L5;
        return false;
    L5:
        if (this.availableOutputBufferCount <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean decode() throws InterruptedException {
        Object r3 = this.lock;
        monitor-enter(r3);
    L58:
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.released == true) goto L12;
        if (canDecodeBuffer() == true) goto L12;
        this.lock.wait();     // Catch: Throwable -> L9
    L12:
        if (this.released == false) goto L15;
        monitor-exit(r3);     // Catch: Throwable -> L9
        return false;
    L15:
        I r4 = this.queuedInputBuffers.removeFirst();     // Catch: Throwable -> L9
        O[] r5 = this.availableOutputBuffers;     // Catch: Throwable -> L9
        int r6 = this.availableOutputBufferCount - 1;     // Catch: Throwable -> L9
        this.availableOutputBufferCount = r6;     // Catch: Throwable -> L9
        O r7 = r5[r6];     // Catch: Throwable -> L9
        boolean r8 = this.flushed;     // Catch: Throwable -> L9
        this.flushed = false;     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        if (r4.isEndOfStream() == false) goto L21;
        r7.addFlag(4);
    L40:
        Object r9 = this.lock;
        monitor-enter(r9);
    L45:
        th = move-exception;
        throw th;
    L43:
        if (this.flushed == false) goto L48;
        releaseOutputBufferInternal(r7);     // Catch: Throwable -> L45
    L51:
        releaseInputBufferInternal(r4);     // Catch: Throwable -> L45
        monitor-exit(r9);     // Catch: Throwable -> L45
        return true;
    L48:
        if (r7.isDecodeOnly() == false) goto L50;
        this.skippedOutputBufferCount++;     // Catch: Throwable -> L45
        releaseOutputBufferInternal(r7);     // Catch: Throwable -> L45
        goto L51
    L50:
        r7.skippedOutputBufferCount = this.skippedOutputBufferCount;     // Catch: Throwable -> L45
        this.skippedOutputBufferCount = 0;     // Catch: Throwable -> L45
        this.queuedOutputBuffers.addLast(r7);     // Catch: Throwable -> L45
        goto L51
    L21:
        if (r4.isDecodeOnly() == false) goto L63;
        r7.addFlag(Integer.MIN_VALUE);
    L63:
        this.exception = (E) decode(r4, r7, r8);     // Catch: OutOfMemoryError -> L25 RuntimeException -> L27
    L32:
        if (this.exception == null) goto L40;
        Object r10 = this.lock;
        monitor-enter(r10);
        monitor-exit(r10);     // Catch: Throwable -> L37
        return false;
    L37:
        th = move-exception;
        throw th;
    L25:
        e = move-exception;
        this.exception = (E) createUnexpectedDecodeException(e);
    L27:
        e = move-exception;
        this.exception = (E) createUnexpectedDecodeException(e);
        goto L32
    }

    private void maybeNotifyDecodeLoop() {
        if (canDecodeBuffer() == false) goto L6;
        this.lock.notify();
        return;
    }

    private void maybeThrowException() throws Exception {
        E r3 = this.exception;
        if (r3 != null) goto L5;
        return;
    L5:
        throw r3;
    }

    private void releaseInputBufferInternal(I r4) {
        r4.clear();
        I[] r3 = this.availableInputBuffers;
        int r5 = this.availableInputBufferCount;
        this.availableInputBufferCount = r5 + 1;
        r3[r5] = r4;
    }

    private void releaseOutputBufferInternal(O r4) {
        r4.clear();
        O[] r3 = this.availableOutputBuffers;
        int r5 = this.availableOutputBufferCount;
        this.availableOutputBufferCount = r5 + 1;
        r3[r5] = r4;
    }

    private void run() {
    L9:
        if (decode() == true) goto L9;
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    protected abstract I createInputBuffer();

    protected abstract O createOutputBuffer();

    protected abstract E createUnexpectedDecodeException(Throwable r3);

    protected abstract E decode(I r3, O r4, boolean r5);

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ Object dequeueInputBuffer() throws Exception {
        return dequeueInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ Object dequeueOutputBuffer() throws Exception {
        return dequeueOutputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final void flush() {
        Object r3 = this.lock;
        monitor-enter(r3);
        this.flushed = true;     // Catch: Throwable -> L8
        this.skippedOutputBufferCount = 0;     // Catch: Throwable -> L8
        I r4 = this.dequeuedInputBuffer;     // Catch: Throwable -> L8
        if (r4 == null) goto L11;
        releaseInputBufferInternal(r4);     // Catch: Throwable -> L8
        this.dequeuedInputBuffer = null;     // Catch: Throwable -> L8
    L11:
        if (this.queuedInputBuffers.isEmpty() == true) goto L14;
        releaseInputBufferInternal(this.queuedInputBuffers.removeFirst());     // Catch: Throwable -> L8
    L14:
        if (this.queuedOutputBuffers.isEmpty() == true) goto L16;
        releaseOutputBufferInternal(this.queuedOutputBuffers.removeFirst());     // Catch: Throwable -> L8
        goto L14
    L16:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(Object r3) throws Exception {
        queueInputBuffer((DecoderInputBuffer) r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void release() {
        Object r3 = this.lock;
        monitor-enter(r3);
        this.released = true;     // Catch: Throwable -> L11
        this.lock.notify();     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        this.decodeThread.join();     // Catch: InterruptedException -> L9
        return;
    L9:
        Thread.currentThread().interrupt();
        return;
    L11:
        th = move-exception;
        throw th;
    }

    protected void releaseOutputBuffer(O r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        releaseOutputBufferInternal(r3);     // Catch: Throwable -> L7
        maybeNotifyDecodeLoop();     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected final void setInitialInputBufferSize(int r5) {
        int r3 = 0;
        if (this.availableInputBufferCount != this.availableInputBuffers.length) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        I[] r6 = this.availableInputBuffers;
        int r7 = r6.length;
    L7:
        if (r3 >= r7) goto L9;
        r6[r3].ensureSpaceForWrite(r5);
        r3 = r3 + 1;
        goto L7
    L9:
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final I dequeueInputBuffer() throws Exception {
        Object r3 = this.lock;
        monitor-enter(r3);
        maybeThrowException();     // Catch: Throwable -> L15
        if (this.dequeuedInputBuffer != null) goto L7;
        boolean r4 = true;
    L8:
        Assertions.checkState(r4);     // Catch: Throwable -> L15
        int r5 = this.availableInputBufferCount;     // Catch: Throwable -> L15
        if (r5 != 0) goto L11;
        I r6 = null;
    L12:
        this.dequeuedInputBuffer = r6;     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        return r6;
    L11:
        I[] r7 = this.availableInputBuffers;     // Catch: Throwable -> L15
        int r8 = r5 - 1;     // Catch: Throwable -> L15
        this.availableInputBufferCount = r8;     // Catch: Throwable -> L15
        r6 = r7[r8];     // Catch: Throwable -> L15
        goto L12
    L7:
        r4 = false;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public final O dequeueOutputBuffer() throws Exception {
        Object r3 = this.lock;
        monitor-enter(r3);
        maybeThrowException();     // Catch: Throwable -> L9
        if (this.queuedOutputBuffers.isEmpty() == true) goto L7;
        O r4 = this.queuedOutputBuffers.removeFirst();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r4;
    L7:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return null;
    L9:
        th = move-exception;
        throw th;
    }

    public final void queueInputBuffer(I r3) throws Exception {
        Object r4 = this.lock;
        monitor-enter(r4);
        maybeThrowException();     // Catch: Throwable -> L11
        if (r3 != this.dequeuedInputBuffer) goto L7;
        boolean r5 = true;
    L8:
        Assertions.checkArgument(r5);     // Catch: Throwable -> L11
        this.queuedInputBuffers.addLast(r3);     // Catch: Throwable -> L11
        maybeNotifyDecodeLoop();     // Catch: Throwable -> L11
        this.dequeuedInputBuffer = null;     // Catch: Throwable -> L11
        monitor-exit(r4);     // Catch: Throwable -> L11
        return;
    L7:
        r5 = false;
    L11:
        th = move-exception;
        throw th;
    }
}

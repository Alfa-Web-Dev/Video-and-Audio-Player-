package androidx.datastore.preferences.protobuf;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class IterableByteBufferInputStream extends InputStream {
    private long currentAddress;
    private byte[] currentArray;
    private int currentArrayOffset;
    private ByteBuffer currentByteBuffer;
    private int currentByteBufferPos;
    private int currentIndex;
    private int dataSize;
    private boolean hasArray;
    private Iterator<ByteBuffer> iterator;

    IterableByteBufferInputStream(Iterable<ByteBuffer> r3) {
        this.iterator = r3.iterator();
        this.dataSize = 0;
        Iterator<ByteBuffer> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ByteBuffer r5 = r4.next();
        this.dataSize++;
        goto L4
    L6:
        this.currentIndex = -1;
        if (getNextByteBuffer() == true) goto L11;
        this.currentByteBuffer = Internal.EMPTY_BYTE_BUFFER;
        this.currentIndex = 0;
        this.currentByteBufferPos = 0;
        this.currentAddress = 0;
        return;
    }

    private boolean getNextByteBuffer() {
        this.currentIndex++;
        if (this.iterator.hasNext() == true) goto L5;
        return false;
    L5:
        ByteBuffer r3 = this.iterator.next();
        this.currentByteBuffer = r3;
        this.currentByteBufferPos = r3.position();
        if (this.currentByteBuffer.hasArray() == false) goto L8;
        this.hasArray = true;
        this.currentArray = this.currentByteBuffer.array();
        this.currentArrayOffset = this.currentByteBuffer.arrayOffset();
    L9:
        return true;
    L8:
        this.hasArray = false;
        this.currentAddress = UnsafeUtil.addressOffset(this.currentByteBuffer);
        this.currentArray = null;
        goto L9
    }

    private void updateCurrentByteBufferPos(int r3) {
        int r4 = this.currentByteBufferPos + r3;
        this.currentByteBufferPos = r4;
        if (r4 != this.currentByteBuffer.limit()) goto L6;
        getNextByteBuffer();
        return;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.currentIndex != this.dataSize) goto L7;
        return -1;
    L7:
        if (this.hasArray == false) goto L10;
        int r3 = this.currentArray[this.currentByteBufferPos + this.currentArrayOffset] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        updateCurrentByteBufferPos(1);
        return r3;
    L10:
        int r4 = UnsafeUtil.getByte(((long) this.currentByteBufferPos) + this.currentAddress) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        updateCurrentByteBufferPos(1);
        return r4;
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        if (this.currentIndex != this.dataSize) goto L6;
        return -1;
    L6:
        int r3 = this.currentByteBuffer.limit();
        int r7 = this.currentByteBufferPos;
        int r8 = r3 - r7;
        if (r6 <= r8) goto L10;
        r6 = r8;
    L10:
        if (this.hasArray == false) goto L13;
        System.arraycopy(this.currentArray, r7 + this.currentArrayOffset, r4, r5, r6);
        updateCurrentByteBufferPos(r6);
        return r6;
    L13:
        int r9 = this.currentByteBuffer.position();
        Java8Compatibility.position(this.currentByteBuffer, this.currentByteBufferPos);
        this.currentByteBuffer.get(r4, r5, r6);
        Java8Compatibility.position(this.currentByteBuffer, r9);
        updateCurrentByteBufferPos(r6);
        return r6;
    }
}

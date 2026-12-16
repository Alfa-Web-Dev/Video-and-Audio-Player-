package org.apache.http.util;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class ByteArrayBuffer implements Serializable {
    private static final long serialVersionUID = 4359112959524048036L;
    private byte[] buffer;
    private int len;

    public ByteArrayBuffer(int r3) {
        if (r3 < 0) goto L7;
        this.buffer = new byte[r3];
        return;
    L7:
        throw new IllegalArgumentException("Buffer capacity may not be negative");
    }

    private void expand(int r4) {
        byte[] r5 = new byte[Math.max(this.buffer.length << 1, r4)];
        System.arraycopy(this.buffer, 0, r5, 0, this.len);
        this.buffer = r5;
    }

    public void append(byte[] r4, int r5, int r6) {
        if (r4 == null) goto L21;
        if (r5 >= 0) goto L6;
    L19:
        StringBuffer r3 = new StringBuffer();
        r3.append("off: ");
        r3.append(r5);
        r3.append(" len: ");
        r3.append(r6);
        r3.append(" b.length: ");
        r3.append(r4.length);
        throw new IndexOutOfBoundsException(r3.toString());
    L6:
        if (r5 > r4.length) goto L19;
        if (r6 < 0) goto L19;
        int r7 = r5 + r6;
        if (r7 < 0) goto L19;
        if (r7 > r4.length) goto L19;
        if (r6 != 0) goto L14;
        return;
    L14:
        int r8 = this.len + r6;
        if (r8 <= this.buffer.length) goto L17;
        expand(r8);
    L17:
        System.arraycopy(r4, r5, this.buffer, this.len, r6);
        this.len = r8;
        return;
    }

    public byte[] buffer() {
        return this.buffer;
    }

    public int byteAt(int r3) {
        return this.buffer[r3];
    }

    public int capacity() {
        return this.buffer.length;
    }

    public void clear() {
        this.len = 0;
    }

    public void ensureCapacity(int r3) {
        if (r3 <= 0) goto L9;
        int r4 = this.buffer.length;
        int r5 = this.len;
        if (r3 <= (r4 - r5)) goto L8;
        expand(r5 + r3);
        return;
    L8:
        return;
    }

    public int indexOf(byte r3, int r4, int r5) {
        if (r4 >= 0) goto L4;
        r4 = 0;
    L4:
        int r6 = this.len;
        if (r5 <= r6) goto L8;
        r5 = r6;
    L8:
        if (r4 <= r5) goto L10;
        return -1;
    L10:
        if (r4 >= r5) goto L15;
        if (this.buffer[r4] == r3) goto L13;
        r4 = r4 + 1;
        goto L10
    L13:
        return r4;
    L15:
        return -1;
    }

    public boolean isEmpty() {
        if (this.len != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isFull() {
        if (this.len != this.buffer.length) goto L6;
        return true;
    L6:
        return false;
    }

    public int length() {
        return this.len;
    }

    public void setLength(int r4) {
        if (r4 >= 0) goto L4;
    L7:
        StringBuffer r3 = new StringBuffer();
        r3.append("len: ");
        r3.append(r4);
        r3.append(" < 0 or > buffer len: ");
        r3.append(this.buffer.length);
        throw new IndexOutOfBoundsException(r3.toString());
    L4:
        if (r4 > this.buffer.length) goto L7;
        this.len = r4;
    }

    public byte[] toByteArray() {
        int r3 = this.len;
        byte[] r4 = new byte[r3];
        if (r3 <= 0) goto L5;
        System.arraycopy(this.buffer, 0, r4, 0, r3);
    L5:
        return r4;
    }

    public int indexOf(byte r3) {
        return indexOf(r3, 0, this.len);
    }

    public void append(int r4) {
        int r3 = this.len + 1;
        if (r3 <= this.buffer.length) goto L5;
        expand(r3);
    L5:
        this.buffer[this.len] = (byte) r4;
        this.len = r3;
    }

    public void append(char[] r4, int r5, int r6) {
        if (r4 == null) goto L25;
        if (r5 >= 0) goto L6;
    L21:
        StringBuffer r3 = new StringBuffer();
        r3.append("off: ");
        r3.append(r5);
        r3.append(" len: ");
        r3.append(r6);
        r3.append(" b.length: ");
        r3.append(r4.length);
        throw new IndexOutOfBoundsException(r3.toString());
    L6:
        if (r5 > r4.length) goto L21;
        if (r6 < 0) goto L21;
        int r7 = r5 + r6;
        if (r7 < 0) goto L21;
        if (r7 > r4.length) goto L21;
        if (r6 != 0) goto L14;
        return;
    L14:
        int r8 = this.len;
        int r9 = r6 + r8;
        if (r9 <= this.buffer.length) goto L17;
        expand(r9);
    L17:
        if (r8 >= r9) goto L19;
        this.buffer[r8] = (byte) r4[r5];
        r5 = r5 + 1;
        r8 = r8 + 1;
        goto L17
    L19:
        this.len = r9;
        return;
    }

    public void append(CharArrayBuffer r3, int r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        append(r3.buffer(), r4, r5);
    }
}

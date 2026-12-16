package cz.msebera.android.httpclient.util;

import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.protocol.HTTP;
import java.io.Serializable;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class CharArrayBuffer implements CharSequence, Serializable {
    private static final long serialVersionUID = -6208952725094867135L;
    private char[] buffer;
    private int len;

    public CharArrayBuffer(int r3) {
        Args.notNegative(r3, "Buffer capacity");
        this.buffer = new char[r3];
    }

    private void expand(int r4) {
        char[] r5 = new char[Math.max(this.buffer.length << 1, r4)];
        System.arraycopy(this.buffer, 0, r5, 0, this.len);
        this.buffer = r5;
    }

    public void append(char[] r4, int r5, int r6) {
        if (r4 == null) goto L21;
        if (r5 < 0) goto L20;
        if (r5 > r4.length) goto L20;
        if (r6 < 0) goto L20;
        int r3 = r5 + r6;
        if (r3 < 0) goto L20;
        if (r3 > r4.length) goto L20;
        if (r6 != 0) goto L14;
        return;
    L14:
        int r7 = this.len + r6;
        if (r7 <= this.buffer.length) goto L17;
        expand(r7);
    L17:
        System.arraycopy(r4, r5, this.buffer, this.len, r6);
        this.len = r7;
        return;
    L20:
        throw new IndexOutOfBoundsException("off: " + r5 + " len: " + r6 + " b.length: " + r4.length);
    }

    public char[] buffer() {
        return this.buffer;
    }

    public int capacity() {
        return this.buffer.length;
    }

    @Override // java.lang.CharSequence
    public char charAt(int r3) {
        return this.buffer[r3];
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

    public int indexOf(int r3, int r4, int r5) {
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

    @Override // java.lang.CharSequence
    public int length() {
        return this.len;
    }

    public void setLength(int r4) {
        if (r4 < 0) goto L8;
        if (r4 > this.buffer.length) goto L8;
        this.len = r4;
        return;
    L8:
        throw new IndexOutOfBoundsException("len: " + r4 + " < 0 or > buffer len: " + this.buffer.length);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int r4, int r5) {
        if (r4 < 0) goto L13;
        if (r5 > this.len) goto L11;
        if (r4 > r5) goto L9;
        return CharBuffer.wrap(this.buffer, r4, r5);
    L9:
        throw new IndexOutOfBoundsException("beginIndex: " + r4 + " > endIndex: " + r5);
    L11:
        throw new IndexOutOfBoundsException("endIndex: " + r5 + " > length: " + this.len);
    L13:
        throw new IndexOutOfBoundsException("Negative beginIndex: " + r4);
    }

    public String substring(int r4, int r5) {
        if (r4 < 0) goto L13;
        if (r5 > this.len) goto L11;
        if (r4 > r5) goto L9;
        return new String(this.buffer, r4, r5 - r4);
    L9:
        throw new IndexOutOfBoundsException("beginIndex: " + r4 + " > endIndex: " + r5);
    L11:
        throw new IndexOutOfBoundsException("endIndex: " + r5 + " > length: " + this.len);
    L13:
        throw new IndexOutOfBoundsException("Negative beginIndex: " + r4);
    }

    public String substringTrimmed(int r4, int r5) {
        if (r4 < 0) goto L21;
        if (r5 > this.len) goto L19;
        if (r4 > r5) goto L17;
    L6:
        if (r4 >= r5) goto L10;
        if (HTTP.isWhitespace(this.buffer[r4]) == false) goto L10;
        r4 = r4 + 1;
    L10:
        if (r5 <= r4) goto L15;
        if (HTTP.isWhitespace(this.buffer[r5 - 1]) == false) goto L15;
        r5 = r5 - 1;
    L15:
        return new String(this.buffer, r4, r5 - r4);
    L17:
        throw new IndexOutOfBoundsException("beginIndex: " + r4 + " > endIndex: " + r5);
    L19:
        throw new IndexOutOfBoundsException("endIndex: " + r5 + " > length: " + this.len);
    L21:
        throw new IndexOutOfBoundsException("Negative beginIndex: " + r4);
    }

    public char[] toCharArray() {
        int r3 = this.len;
        char[] r4 = new char[r3];
        if (r3 <= 0) goto L5;
        System.arraycopy(this.buffer, 0, r4, 0, r3);
    L5:
        return r4;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.buffer, 0, this.len);
    }

    public int indexOf(int r3) {
        return indexOf(r3, 0, this.len);
    }

    public void append(String r6) {
        if (r6 != null) goto L5;
        r6 = "null";
    L5:
        int r3 = r6.length();
        int r4 = this.len + r3;
        if (r4 <= this.buffer.length) goto L8;
        expand(r4);
    L8:
        r6.getChars(0, r3, this.buffer, this.len);
        this.len = r4;
    }

    public void append(CharArrayBuffer r3, int r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        append(r3.buffer, r4, r5);
    }

    public void append(CharArrayBuffer r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        append(r3.buffer, 0, r3.len);
    }

    public void append(char r4) {
        int r3 = this.len + 1;
        if (r3 <= this.buffer.length) goto L5;
        expand(r3);
    L5:
        this.buffer[this.len] = r4;
        this.len = r3;
    }

    public void append(byte[] r4, int r5, int r6) {
        if (r4 == null) goto L25;
        if (r5 < 0) goto L22;
        if (r5 > r4.length) goto L22;
        if (r6 < 0) goto L22;
        int r3 = r5 + r6;
        if (r3 < 0) goto L22;
        if (r3 > r4.length) goto L22;
        if (r6 != 0) goto L14;
        return;
    L14:
        int r7 = this.len;
        int r8 = r6 + r7;
        if (r8 <= this.buffer.length) goto L17;
        expand(r8);
    L17:
        if (r7 >= r8) goto L19;
        this.buffer[r7] = (char) (r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r5 = r5 + 1;
        r7 = r7 + 1;
        goto L17
    L19:
        this.len = r8;
        return;
    L22:
        throw new IndexOutOfBoundsException("off: " + r5 + " len: " + r6 + " b.length: " + r4.length);
    }

    public void append(ByteArrayBuffer r3, int r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        append(r3.buffer(), r4, r5);
    }

    public void append(Object r3) {
        append(String.valueOf(r3));
    }
}

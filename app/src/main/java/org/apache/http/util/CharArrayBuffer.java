package org.apache.http.util;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;
import org.apache.http.protocol.HTTP;

/* JADX INFO: loaded from: classes7.dex */
public final class CharArrayBuffer implements Serializable {
    private static final long serialVersionUID = -6208952725094867135L;
    private char[] buffer;
    private int len;

    public CharArrayBuffer(int r3) {
        if (r3 < 0) goto L7;
        this.buffer = new char[r3];
        return;
    L7:
        throw new IllegalArgumentException("Buffer capacity may not be negative");
    }

    private void expand(int r4) {
        char[] r5 = new char[Math.max(this.buffer.length << 1, r4)];
        System.arraycopy(this.buffer, 0, r5, 0, this.len);
        this.buffer = r5;
    }

    public void append(char[] r4, int r5, int r6) {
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

    public char[] buffer() {
        return this.buffer;
    }

    public int capacity() {
        return this.buffer.length;
    }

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

    public String substring(int r3, int r4) {
        return new String(this.buffer, r3, r4 - r3);
    }

    public String substringTrimmed(int r4, int r5) {
        if (r4 >= 0) goto L4;
        StringBuffer r3 = new StringBuffer();
        r3.append("Negative beginIndex: ");
        r3.append(r4);
        throw new IndexOutOfBoundsException(r3.toString());
    L4:
        if (r5 > this.len) goto L18;
        if (r4 > r5) goto L16;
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
    L16:
        StringBuffer r6 = new StringBuffer();
        r6.append("beginIndex: ");
        r6.append(r4);
        r6.append(" > endIndex: ");
        r6.append(r5);
        throw new IndexOutOfBoundsException(r6.toString());
    L18:
        StringBuffer r7 = new StringBuffer();
        r7.append("endIndex: ");
        r7.append(r5);
        r7.append(" > length: ");
        r7.append(this.len);
        throw new IndexOutOfBoundsException(r7.toString());
    }

    public char[] toCharArray() {
        int r3 = this.len;
        char[] r4 = new char[r3];
        if (r3 <= 0) goto L5;
        System.arraycopy(this.buffer, 0, r4, 0, r3);
    L5:
        return r4;
    }

    public String toString() {
        return new String(this.buffer, 0, this.len);
    }

    public int indexOf(int r3) {
        return indexOf(r3, 0, this.len);
    }

    public void append(String r6) {
        if (r6 != null) goto L4;
        r6 = "null";
    L4:
        int r3 = r6.length();
        int r4 = this.len + r3;
        if (r4 <= this.buffer.length) goto L7;
        expand(r4);
    L7:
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
        this.buffer[r8] = (char) (r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r5 = r5 + 1;
        r8 = r8 + 1;
        goto L17
    L19:
        this.len = r9;
        return;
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

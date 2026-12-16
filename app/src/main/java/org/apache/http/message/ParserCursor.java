package org.apache.http.message;

import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ParserCursor {
    private final int lowerBound;
    private int pos;
    private final int upperBound;

    public ParserCursor(int r3, int r4) {
        if (r3 < 0) goto L10;
        if (r3 > r4) goto L8;
        this.lowerBound = r3;
        this.upperBound = r4;
        this.pos = r3;
        return;
    L8:
        throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
    L10:
        throw new IndexOutOfBoundsException("Lower bound cannot be negative");
    }

    public boolean atEnd() {
        if (this.pos < this.upperBound) goto L6;
        return true;
    L6:
        return false;
    }

    public int getLowerBound() {
        return this.lowerBound;
    }

    public int getPos() {
        return this.pos;
    }

    public int getUpperBound() {
        return this.upperBound;
    }

    public String toString() {
        CharArrayBuffer r3 = new CharArrayBuffer(16);
        r3.append('[');
        r3.append(Integer.toString(this.lowerBound));
        r3.append('>');
        r3.append(Integer.toString(this.pos));
        r3.append('>');
        r3.append(Integer.toString(this.upperBound));
        r3.append(']');
        return r3.toString();
    }

    public void updatePos(int r4) {
        if (r4 >= this.lowerBound) goto L5;
        StringBuffer r3 = new StringBuffer();
        r3.append("pos: ");
        r3.append(r4);
        r3.append(" < lowerBound: ");
        r3.append(this.lowerBound);
        throw new IndexOutOfBoundsException(r3.toString());
    L5:
        if (r4 > this.upperBound) goto L8;
        this.pos = r4;
        return;
    L8:
        StringBuffer r5 = new StringBuffer();
        r5.append("pos: ");
        r5.append(r4);
        r5.append(" > upperBound: ");
        r5.append(this.upperBound);
        throw new IndexOutOfBoundsException(r5.toString());
    }
}

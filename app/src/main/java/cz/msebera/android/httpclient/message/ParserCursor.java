package cz.msebera.android.httpclient.message;

/* JADX INFO: loaded from: classes6.dex */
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
        return '[' + Integer.toString(this.lowerBound) + '>' + Integer.toString(this.pos) + '>' + Integer.toString(this.upperBound) + ']';
    }

    public void updatePos(int r4) {
        if (r4 < this.lowerBound) goto L11;
        if (r4 > this.upperBound) goto L9;
        this.pos = r4;
        return;
    L9:
        throw new IndexOutOfBoundsException("pos: " + r4 + " > upperBound: " + this.upperBound);
    L11:
        throw new IndexOutOfBoundsException("pos: " + r4 + " < lowerBound: " + this.lowerBound);
    }
}

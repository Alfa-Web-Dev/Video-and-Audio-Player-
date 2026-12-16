package androidx.constraintlayout.core.parser;

import androidx.annotation.NonNull;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class CLElement implements Cloneable {
    protected static int sBaseIndent = 2;
    protected static int sMaxLine = 80;
    protected CLContainer mContainer;
    private final char[] mContent;
    protected long mEnd;
    private int mLine;
    protected long mStart;

    static {
    }

    public CLElement(char[] r3) {
        this.mStart = -1;
        this.mEnd = Long.MAX_VALUE;
        this.mContent = r3;
    }

    protected void addIndent(StringBuilder r3, int r4) {
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3.append(TokenParser.SP);
        r5 = r5 + 1;
        goto L3
    }

    @NonNull
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo40clone() throws CloneNotSupportedException {
        return clone();
    }

    public String content() {
        String r3 = new String(this.mContent);
        if (r3.length() >= 1) goto L6;
        return "";
    L6:
        long r4 = this.mEnd;
        if (r4 == Long.MAX_VALUE) goto L13;
        long r5 = this.mStart;
        if (r4 < r5) goto L13;
        return r3.substring((int) r5, ((int) r4) + 1);
    L13:
        long r6 = this.mStart;
        return r3.substring((int) r6, ((int) r6) + 1);
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof CLElement) == true) goto L8;
        return false;
    L8:
        CLElement r8 = (CLElement) r7;
        if (this.mStart == r8.mStart) goto L12;
        return false;
    L12:
        if (this.mEnd == r8.mEnd) goto L15;
        return false;
    L15:
        if (this.mLine == r8.mLine) goto L18;
        return false;
    L18:
        if (Arrays.equals(this.mContent, r8.mContent) == true) goto L21;
        return false;
    L21:
        return Objects.equals(this.mContainer, r8.mContainer);
    }

    public CLElement getContainer() {
        return this.mContainer;
    }

    protected String getDebugName() {
        if (CLParser.sDebug == true) goto L5;
        return "";
    L5:
        return getStrClass() + " -> ";
    }

    public long getEnd() {
        return this.mEnd;
    }

    public float getFloat() {
        if ((this instanceof CLNumber) == true) goto L5;
        return Float.NaN;
    L5:
        return ((CLNumber) this).getFloat();
    }

    public int getInt() {
        if ((this instanceof CLNumber) == true) goto L5;
        return 0;
    L5:
        return ((CLNumber) this).getInt();
    }

    public int getLine() {
        return this.mLine;
    }

    public long getStart() {
        return this.mStart;
    }

    protected String getStrClass() {
        String r3 = getClass().toString();
        return r3.substring(r3.lastIndexOf(46) + 1);
    }

    public boolean hasContent() {
        char[] r3 = this.mContent;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.length < 1) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        int r3 = Arrays.hashCode(this.mContent) * 31;
        long r4 = this.mStart;
        int r5 = (r3 + ((int) (r4 ^ (r4 >>> 32)))) * 31;
        long r6 = this.mEnd;
        int r7 = (r5 + ((int) (r6 ^ (r6 >>> 32)))) * 31;
        CLContainer r8 = this.mContainer;
        if (r8 == null) goto L5;
        int r9 = r8.hashCode();
    L7:
        return ((r7 + r9) * 31) + this.mLine;
    L5:
        r9 = 0;
        goto L7
    }

    public boolean isDone() {
        if (this.mEnd == Long.MAX_VALUE) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isStarted() {
        if (this.mStart <= (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean notStarted() {
        if (this.mStart != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public void setContainer(CLContainer r3) {
        this.mContainer = r3;
    }

    public void setEnd(long r5) {
        if (this.mEnd != Long.MAX_VALUE) goto L13;
        this.mEnd = r5;
        if (CLParser.sDebug == false) goto L8;
        System.out.println("closing " + hashCode() + " -> " + this);
    L8:
        CLContainer r6 = this.mContainer;
        if (r6 == null) goto L12;
        r6.add(this);
        return;
    L12:
        return;
    }

    public void setLine(int r3) {
        this.mLine = r3;
    }

    public void setStart(long r3) {
        this.mStart = r3;
    }

    protected String toFormattedJSON(int r3, int r4) {
        return "";
    }

    protected String toJSON() {
        return "";
    }

    public String toString() {
        long r3 = this.mStart;
        long r4 = this.mEnd;
        if (r3 > r4) goto L10;
        if (r4 == Long.MAX_VALUE) goto L10;
        return getStrClass() + " (" + this.mStart + " : " + this.mEnd + ") <<" + new String(this.mContent).substring((int) this.mStart, ((int) this.mEnd) + 1) + ">>";
    L10:
        return getClass() + " (INVALID, " + this.mStart + "-" + this.mEnd + ")";
    }

    @NonNull
    public CLElement clone() {
        return (CLElement) super.clone();
    L5:
        throw new AssertionError();
    }
}

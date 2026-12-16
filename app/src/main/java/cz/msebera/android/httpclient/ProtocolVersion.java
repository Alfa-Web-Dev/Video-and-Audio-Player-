package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class ProtocolVersion implements Serializable, Cloneable {
    private static final long serialVersionUID = 8950662842175091068L;
    protected final int major;
    protected final int minor;
    protected final String protocol;

    public ProtocolVersion(String r3, int r4, int r5) {
        this.protocol = (String) Args.notNull(r3, "Protocol name");
        this.major = Args.notNegative(r4, "Protocol minor version");
        this.minor = Args.notNegative(r5, "Protocol minor version");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public int compareToVersion(ProtocolVersion r4) {
        Args.notNull(r4, "Protocol version");
        Args.check(this.protocol.equals(r4.protocol), "Versions for different protocols cannot be compared: %s %s", new Object[]{this, r4});
        int r3 = getMajor() - r4.getMajor();
        if (r3 == 0) goto L5;
        return r3;
    L5:
        return getMinor() - r4.getMinor();
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProtocolVersion) == true) goto L8;
        return false;
    L8:
        ProtocolVersion r6 = (ProtocolVersion) r5;
        if (this.protocol.equals(r6.protocol) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.major != r6.major) goto L15;
        if (this.minor != r6.minor) goto L15;
        return true;
    }

    public ProtocolVersion forVersion(int r3, int r4) {
        if (r3 != this.major) goto L8;
        if (r4 != this.minor) goto L8;
        return this;
    L8:
        return new ProtocolVersion(this.protocol, r3, r4);
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final boolean greaterEquals(ProtocolVersion r3) {
        if (isComparable(r3) == true) goto L5;
        return false;
    L5:
        if (compareToVersion(r3) < 0) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return (this.protocol.hashCode() ^ (this.major * 100000)) ^ this.minor;
    }

    public boolean isComparable(ProtocolVersion r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (this.protocol.equals(r3.protocol) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean lessEquals(ProtocolVersion r3) {
        if (isComparable(r3) == true) goto L5;
        return false;
    L5:
        if (compareToVersion(r3) > 0) goto L10;
        return true;
    L10:
        return false;
    }

    public String toString() {
        return this.protocol + '/' + Integer.toString(this.major) + '.' + Integer.toString(this.minor);
    }
}

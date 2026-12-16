package org.apache.http;

import java.io.Serializable;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ProtocolVersion implements Serializable, Cloneable {
    private static final long serialVersionUID = 8950662842175091068L;
    protected final int major;
    protected final int minor;
    protected final String protocol;

    public ProtocolVersion(String r3, int r4, int r5) {
        if (r3 == null) goto L13;
        if (r4 < 0) goto L11;
        if (r5 < 0) goto L9;
        this.protocol = r3;
        this.major = r4;
        this.minor = r5;
        return;
    L9:
        throw new IllegalArgumentException("Protocol minor version number may not be negative");
    L11:
        throw new IllegalArgumentException("Protocol major version number must not be negative.");
    L13:
        throw new IllegalArgumentException("Protocol name must not be null.");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public int compareToVersion(ProtocolVersion r4) {
        if (r4 == null) goto L12;
        if (this.protocol.equals(r4.protocol) == false) goto L9;
        int r3 = getMajor() - r4.getMajor();
        if (r3 == 0) goto L8;
        return r3;
    L8:
        return getMinor() - r4.getMinor();
    L9:
        StringBuffer r5 = new StringBuffer();
        r5.append("Versions for different protocols cannot be compared. ");
        r5.append(this);
        r5.append(" ");
        r5.append(r4);
        throw new IllegalArgumentException(r5.toString());
    L12:
        throw new IllegalArgumentException("Protocol version must not be null.");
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
        CharArrayBuffer r3 = new CharArrayBuffer(16);
        r3.append(this.protocol);
        r3.append('/');
        r3.append(Integer.toString(this.major));
        r3.append('.');
        r3.append(Integer.toString(this.minor));
        return r3.toString();
    }
}

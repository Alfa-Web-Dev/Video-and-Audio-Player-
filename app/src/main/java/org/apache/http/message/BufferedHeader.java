package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.FormattedHeader;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BufferedHeader implements FormattedHeader, Cloneable, Serializable {
    private static final long serialVersionUID = -2768352615787625448L;
    private final CharArrayBuffer buffer;
    private final String name;
    private final int valuePos;

    public BufferedHeader(CharArrayBuffer r5) throws ParseException {
        if (r5 == null) goto L15;
        int r3 = r5.indexOf(58);
        if (r3 == (-1)) goto L12;
        String r4 = r5.substringTrimmed(0, r3);
        if (r4.length() == 0) goto L10;
        this.buffer = r5;
        this.name = r4;
        this.valuePos = r3 + 1;
        return;
    L10:
        StringBuffer r6 = new StringBuffer();
        r6.append("Invalid header: ");
        r6.append(r5.toString());
        throw new ParseException(r6.toString());
    L12:
        StringBuffer r7 = new StringBuffer();
        r7.append("Invalid header: ");
        r7.append(r5.toString());
        throw new ParseException(r7.toString());
    L15:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.FormattedHeader
    public CharArrayBuffer getBuffer() {
        return this.buffer;
    }

    @Override // org.apache.http.Header
    public HeaderElement[] getElements() throws ParseException {
        ParserCursor r3 = new ParserCursor(0, this.buffer.length());
        r3.updatePos(this.valuePos);
        return BasicHeaderValueParser.DEFAULT.parseElements(this.buffer, r3);
    }

    @Override // org.apache.http.Header
    public String getName() {
        return this.name;
    }

    @Override // org.apache.http.Header
    public String getValue() {
        CharArrayBuffer r3 = this.buffer;
        return r3.substringTrimmed(this.valuePos, r3.length());
    }

    @Override // org.apache.http.FormattedHeader
    public int getValuePos() {
        return this.valuePos;
    }

    public String toString() {
        return this.buffer.toString();
    }
}

package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.FormattedHeader;
import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.ParseException;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class BufferedHeader implements FormattedHeader, Cloneable, Serializable {
    private static final long serialVersionUID = -2768352615787625448L;
    private final CharArrayBuffer buffer;
    private final String name;
    private final int valuePos;

    public BufferedHeader(CharArrayBuffer r5) throws ParseException {
        Args.notNull(r5, "Char array buffer");
        int r3 = r5.indexOf(58);
        if (r3 == (-1)) goto L11;
        String r4 = r5.substringTrimmed(0, r3);
        if (r4.isEmpty() == true) goto L9;
        this.buffer = r5;
        this.name = r4;
        this.valuePos = r3 + 1;
        return;
    L9:
        throw new ParseException("Invalid header: " + r5.toString());
    L11:
        throw new ParseException("Invalid header: " + r5.toString());
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // cz.msebera.android.httpclient.FormattedHeader
    public CharArrayBuffer getBuffer() {
        return this.buffer;
    }

    @Override // cz.msebera.android.httpclient.Header
    public HeaderElement[] getElements() throws ParseException {
        ParserCursor r3 = new ParserCursor(0, this.buffer.length());
        r3.updatePos(this.valuePos);
        return BasicHeaderValueParser.INSTANCE.parseElements(this.buffer, r3);
    }

    @Override // cz.msebera.android.httpclient.NameValuePair
    public String getName() {
        return this.name;
    }

    @Override // cz.msebera.android.httpclient.NameValuePair
    public String getValue() {
        CharArrayBuffer r3 = this.buffer;
        return r3.substringTrimmed(this.valuePos, r3.length());
    }

    @Override // cz.msebera.android.httpclient.FormattedHeader
    public int getValuePos() {
        return this.valuePos;
    }

    public String toString() {
        return this.buffer.toString();
    }
}

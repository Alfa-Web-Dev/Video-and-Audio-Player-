package org.apache.http.impl.cookie;

import java.util.ArrayList;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.annotation.Immutable;
import org.apache.http.message.BasicHeaderElement;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.ParserCursor;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NetscapeDraftHeaderParser {
    public static final NetscapeDraftHeaderParser DEFAULT = null;

    static {
        DEFAULT = new NetscapeDraftHeaderParser();
    }

    public NetscapeDraftHeaderParser() {
    }

    private NameValuePair parseNameValuePair(CharArrayBuffer r9, ParserCursor r10) {
        int r3 = r10.getPos();
        int r4 = r10.getPos();
        int r5 = r10.getUpperBound();
    L3:
        boolean r6 = true;
        if (r3 >= r5) goto L11;
        char r7 = r9.charAt(r3);
        if (r7 == '=') goto L11;
        if (r7 == ';') goto L9;
        r3 = r3 + 1;
        goto L3
    L9:
        boolean r8 = true;
    L12:
        if (r3 != r5) goto L14;
        String r11 = r9.substringTrimmed(r4, r5);
        r8 = true;
    L15:
        if (r8 == false) goto L18;
        r10.updatePos(r3);
        return new BasicNameValuePair(r11, null);
    L18:
        int r12 = r3;
    L19:
        if (r12 >= r5) goto L24;
        if (r9.charAt(r12) == ';') goto L25;
        r12 = r12 + 1;
    L25:
        if (r3 >= r12) goto L29;
        if (HTTP.isWhitespace(r9.charAt(r3)) == false) goto L29;
        r3 = r3 + 1;
    L29:
        int r13 = r12;
    L30:
        if (r13 <= r3) goto L34;
        if (HTTP.isWhitespace(r9.charAt(r13 - 1)) == false) goto L34;
        r13 = r13 - 1;
    L34:
        String r14 = r9.substring(r3, r13);
        if (r6 == false) goto L37;
        r12 = r12 + 1;
    L37:
        r10.updatePos(r12);
        return new BasicNameValuePair(r11, r14);
    L24:
        r6 = r8;
        goto L25
    L14:
        r11 = r9.substringTrimmed(r4, r3);
        r3 = r3 + 1;
    L11:
        r8 = false;
        goto L12
    }

    public HeaderElement parseHeader(CharArrayBuffer r4, ParserCursor r5) throws ParseException {
        if (r4 == null) goto L13;
        if (r5 == null) goto L11;
        NameValuePair r3 = parseNameValuePair(r4, r5);
        ArrayList r6 = new ArrayList();
    L6:
        if (r5.atEnd() == true) goto L9;
        r6.add(parseNameValuePair(r4, r5));
        goto L6
    L9:
        return new BasicHeaderElement(r3.getName(), r3.getValue(), (NameValuePair[]) r6.toArray(new NameValuePair[r6.size()]));
    L11:
        throw new IllegalArgumentException("Parser cursor may not be null");
    L13:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }
}

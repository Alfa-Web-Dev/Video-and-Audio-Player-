package org.apache.http.message;

import java.util.ArrayList;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHeaderValueParser implements HeaderValueParser {
    private static final char[] ALL_DELIMITERS = null;
    public static final BasicHeaderValueParser DEFAULT = null;
    private static final char ELEM_DELIMITER = ',';
    private static final char PARAM_DELIMITER = ';';

    static {
        DEFAULT = new BasicHeaderValueParser();
        ALL_DELIMITERS = new char[]{PARAM_DELIMITER, ELEM_DELIMITER};
    }

    public BasicHeaderValueParser() {
    }

    private static boolean isOneOf(char r3, char[] r4) {
        if (r4 == null) goto L12;
        int r5 = 0;
    L6:
        if (r5 >= r4.length) goto L12;
        if (r3 == r4[r5]) goto L9;
        r5 = r5 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public static final HeaderElement[] parseElements(String r3, HeaderValueParser r4) throws ParseException {
        if (r3 == null) goto L8;
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        CharArrayBuffer r5 = new CharArrayBuffer(r3.length());
        r5.append(r3);
        return r4.parseElements(r5, new ParserCursor(0, r3.length()));
    L8:
        throw new IllegalArgumentException("Value to parse may not be null");
    }

    public static final HeaderElement parseHeaderElement(String r3, HeaderValueParser r4) throws ParseException {
        if (r3 == null) goto L8;
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        CharArrayBuffer r5 = new CharArrayBuffer(r3.length());
        r5.append(r3);
        return r4.parseHeaderElement(r5, new ParserCursor(0, r3.length()));
    L8:
        throw new IllegalArgumentException("Value to parse may not be null");
    }

    public static final NameValuePair parseNameValuePair(String r3, HeaderValueParser r4) throws ParseException {
        if (r3 == null) goto L8;
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        CharArrayBuffer r5 = new CharArrayBuffer(r3.length());
        r5.append(r3);
        return r4.parseNameValuePair(r5, new ParserCursor(0, r3.length()));
    L8:
        throw new IllegalArgumentException("Value to parse may not be null");
    }

    public static final NameValuePair[] parseParameters(String r3, HeaderValueParser r4) throws ParseException {
        if (r3 == null) goto L8;
        if (r4 != null) goto L5;
        r4 = DEFAULT;
    L5:
        CharArrayBuffer r5 = new CharArrayBuffer(r3.length());
        r5.append(r3);
        return r4.parseParameters(r5, new ParserCursor(0, r3.length()));
    L8:
        throw new IllegalArgumentException("Value to parse may not be null");
    }

    protected HeaderElement createHeaderElement(String r3, String r4, NameValuePair[] r5) {
        return new BasicHeaderElement(r3, r4, r5);
    }

    protected NameValuePair createNameValuePair(String r3, String r4) {
        return new BasicNameValuePair(r3, r4);
    }

    @Override // org.apache.http.message.HeaderValueParser
    public HeaderElement[] parseElements(CharArrayBuffer r4, ParserCursor r5) {
        if (r4 == null) goto L17;
        if (r5 == null) goto L15;
        ArrayList r3 = new ArrayList();
    L6:
        if (r5.atEnd() == true) goto L13;
        HeaderElement r6 = parseHeaderElement(r4, r5);
        if (r6.getName().length() != 0) goto L11;
        if (r6.getValue() == null) goto L6;
    L11:
        r3.add(r6);
        goto L6
    L13:
        return (HeaderElement[]) r3.toArray(new HeaderElement[r3.size()]);
    L15:
        throw new IllegalArgumentException("Parser cursor may not be null");
    L17:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }

    @Override // org.apache.http.message.HeaderValueParser
    public HeaderElement parseHeaderElement(CharArrayBuffer r4, ParserCursor r5) {
        if (r4 == null) goto L15;
        if (r5 == null) goto L13;
        NameValuePair r3 = parseNameValuePair(r4, r5);
        if (r5.atEnd() == false) goto L7;
    L9:
        NameValuePair[] r6 = null;
    L11:
        return createHeaderElement(r3.getName(), r3.getValue(), r6);
    L7:
        if (r4.charAt(r5.getPos() - 1) == ',') goto L9;
        r6 = parseParameters(r4, r5);
        goto L11
    L13:
        throw new IllegalArgumentException("Parser cursor may not be null");
    L15:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }

    @Override // org.apache.http.message.HeaderValueParser
    public NameValuePair parseNameValuePair(CharArrayBuffer r3, ParserCursor r4) {
        return parseNameValuePair(r3, r4, ALL_DELIMITERS);
    }

    @Override // org.apache.http.message.HeaderValueParser
    public NameValuePair[] parseParameters(CharArrayBuffer r4, ParserCursor r5) {
        if (r4 == null) goto L23;
        if (r5 == null) goto L21;
        int r3 = r5.getPos();
        int r6 = r5.getUpperBound();
    L5:
        if (r3 >= r6) goto L9;
        if (HTTP.isWhitespace(r4.charAt(r3)) == false) goto L9;
        r3 = r3 + 1;
    L9:
        r5.updatePos(r3);
        if (r5.atEnd() == true) goto L12;
        ArrayList r7 = new ArrayList();
    L15:
        if (r5.atEnd() == true) goto L19;
        r7.add(parseNameValuePair(r4, r5));
        if (r4.charAt(r5.getPos() - 1) != ',') goto L15;
    L19:
        return (NameValuePair[]) r7.toArray(new NameValuePair[r7.size()]);
    L12:
        return new NameValuePair[0];
    L21:
        throw new IllegalArgumentException("Parser cursor may not be null");
    L23:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }

    public NameValuePair parseNameValuePair(CharArrayBuffer r13, ParserCursor r14, char[] r15) {
        if (r13 == null) goto L65;
        if (r14 == null) goto L63;
        int r3 = r14.getPos();
        int r4 = r14.getPos();
        int r5 = r14.getUpperBound();
    L5:
        boolean r6 = true;
        if (r3 >= r5) goto L14;
        char r7 = r13.charAt(r3);
        if (r7 == '=') goto L14;
        if (isOneOf(r7, r15) == true) goto L12;
        r3 = r3 + 1;
        goto L5
    L12:
        boolean r8 = true;
    L15:
        if (r3 != r5) goto L17;
        String r9 = r13.substringTrimmed(r4, r5);
        r8 = true;
    L18:
        if (r8 == false) goto L21;
        r14.updatePos(r3);
        return createNameValuePair(r9, null);
    L21:
        int r10 = r3;
        boolean r11 = false;
        boolean r12 = false;
    L23:
        if (r10 >= r5) goto L40;
        char r16 = r13.charAt(r10);
        if (r16 != '\"') goto L28;
        if (r11 == true) goto L28;
        r12 = !r12;
    L28:
        if (r12 == true) goto L33;
        if (r11 == true) goto L33;
        if (isOneOf(r16, r15) == false) goto L33;
    L41:
        if (r3 >= r10) goto L45;
        if (HTTP.isWhitespace(r13.charAt(r3)) == false) goto L45;
        r3 = r3 + 1;
    L45:
        int r17 = r10;
    L46:
        if (r17 <= r3) goto L51;
        if (HTTP.isWhitespace(r13.charAt(r17 - 1)) == false) goto L51;
        r17 = r17 - 1;
    L51:
        if ((r17 - r3) >= 2) goto L53;
    L57:
        String r18 = r13.substring(r3, r17);
        if (r6 == false) goto L60;
        r10 = r10 + 1;
    L60:
        r14.updatePos(r10);
        return createNameValuePair(r9, r18);
    L53:
        if (r13.charAt(r3) != '\"') goto L57;
        if (r13.charAt(r17 - 1) != '\"') goto L57;
        r3 = r3 + 1;
        r17 = r17 - 1;
    L33:
        if (r11 == false) goto L35;
    L34:
        r11 = false;
    L39:
        r10 = r10 + 1;
        goto L23
    L35:
        if (r12 == false) goto L34;
        if (r16 != '\\') goto L34;
        r11 = true;
        goto L39
    L40:
        r6 = r8;
        goto L41
    L17:
        r9 = r13.substringTrimmed(r4, r3);
        r3 = r3 + 1;
    L14:
        r8 = false;
        goto L15
    L63:
        throw new IllegalArgumentException("Parser cursor may not be null");
    L65:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }
}

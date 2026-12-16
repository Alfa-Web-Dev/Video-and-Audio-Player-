package org.apache.http.message;

import cz.msebera.android.httpclient.message.TokenParser;
import org.apache.http.HeaderElement;
import org.apache.http.NameValuePair;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHeaderValueFormatter implements HeaderValueFormatter {
    public static final BasicHeaderValueFormatter DEFAULT = null;
    public static final String SEPARATORS = " ;,:@()<>\\\"/[]?={}\t";
    public static final String UNSAFE_CHARS = "\"\\";

    static {
        DEFAULT = new BasicHeaderValueFormatter();
    }

    public BasicHeaderValueFormatter() {
    }

    public static final String formatElements(HeaderElement[] r3, boolean r4, HeaderValueFormatter r5) {
        if (r5 != null) goto L5;
        r5 = DEFAULT;
    L5:
        return r5.formatElements(null, r3, r4).toString();
    }

    public static final String formatHeaderElement(HeaderElement r3, boolean r4, HeaderValueFormatter r5) {
        if (r5 != null) goto L5;
        r5 = DEFAULT;
    L5:
        return r5.formatHeaderElement(null, r3, r4).toString();
    }

    public static final String formatNameValuePair(NameValuePair r3, boolean r4, HeaderValueFormatter r5) {
        if (r5 != null) goto L5;
        r5 = DEFAULT;
    L5:
        return r5.formatNameValuePair(null, r3, r4).toString();
    }

    public static final String formatParameters(NameValuePair[] r3, boolean r4, HeaderValueFormatter r5) {
        if (r5 != null) goto L5;
        r5 = DEFAULT;
    L5:
        return r5.formatParameters(null, r3, r4).toString();
    }

    protected void doFormatValue(CharArrayBuffer r5, String r6, boolean r7) {
        int r3 = 0;
        if (r7 == true) goto L10;
        int r4 = 0;
    L6:
        if (r4 >= r6.length()) goto L10;
        if (r7 == true) goto L10;
        r7 = isSeparator(r6.charAt(r4));
        r4 = r4 + 1;
    L10:
        if (r7 == false) goto L13;
        r5.append(TokenParser.DQUOTE);
    L13:
        if (r3 >= r6.length()) goto L18;
        char r8 = r6.charAt(r3);
        if (isUnsafe(r8) == false) goto L17;
        r5.append(TokenParser.ESCAPE);
    L17:
        r5.append(r8);
        r3 = r3 + 1;
        goto L13
    L18:
        if (r7 == false) goto L27;
        r5.append(TokenParser.DQUOTE);
        return;
    }

    protected int estimateElementsLen(HeaderElement[] r4) {
        int r3 = 0;
        if (r4 != null) goto L5;
    L12:
        return 0;
    L5:
        if (r4.length < 1) goto L12;
        int r5 = (r4.length - 1) * 2;
    L9:
        if (r3 >= r4.length) goto L11;
        r5 = r5 + estimateHeaderElementLen(r4[r3]);
        r3 = r3 + 1;
        goto L9
    L11:
        return r5;
    }

    protected int estimateHeaderElementLen(HeaderElement r5) {
        int r3 = 0;
        if (r5 != null) goto L5;
        return 0;
    L5:
        int r4 = r5.getName().length();
        String r6 = r5.getValue();
        if (r6 == null) goto L8;
        r4 = r4 + (r6.length() + 3);
    L8:
        int r7 = r5.getParameterCount();
        if (r7 <= 0) goto L12;
    L10:
        if (r3 >= r7) goto L12;
        r4 = r4 + (estimateNameValuePairLen(r5.getParameter(r3)) + 2);
        r3 = r3 + 1;
    L12:
        return r4;
    }

    protected int estimateNameValuePairLen(NameValuePair r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        int r4 = r3.getName().length();
        String r5 = r3.getValue();
        if (r5 != null) goto L8;
        return r4;
    L8:
        return r4 + (r5.length() + 3);
    }

    protected int estimateParametersLen(NameValuePair[] r4) {
        int r3 = 0;
        if (r4 != null) goto L5;
    L12:
        return 0;
    L5:
        if (r4.length < 1) goto L12;
        int r5 = (r4.length - 1) * 2;
    L9:
        if (r3 >= r4.length) goto L11;
        r5 = r5 + estimateNameValuePairLen(r4[r3]);
        r3 = r3 + 1;
        goto L9
    L11:
        return r5;
    }

    protected boolean isSeparator(char r3) {
        if (" ;,:@()<>\\\"/[]?={}\t".indexOf(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean isUnsafe(char r3) {
        if ("\"\\".indexOf(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // org.apache.http.message.HeaderValueFormatter
    public CharArrayBuffer formatElements(CharArrayBuffer r3, HeaderElement[] r4, boolean r5) {
        if (r4 == null) goto L15;
        int r6 = estimateElementsLen(r4);
        if (r3 != null) goto L6;
        r3 = new CharArrayBuffer(r6);
    L7:
        int r7 = 0;
    L9:
        if (r7 >= r4.length) goto L13;
        if (r7 <= 0) goto L12;
        r3.append(", ");
    L12:
        formatHeaderElement(r3, r4[r7], r5);
        r7 = r7 + 1;
        goto L9
    L13:
        return r3;
    L6:
        r3.ensureCapacity(r6);
        goto L7
    L15:
        throw new IllegalArgumentException("Header element array must not be null.");
    }

    @Override // org.apache.http.message.HeaderValueFormatter
    public CharArrayBuffer formatHeaderElement(CharArrayBuffer r4, HeaderElement r5, boolean r6) {
        if (r5 == null) goto L17;
        int r3 = estimateHeaderElementLen(r5);
        if (r4 != null) goto L6;
        r4 = new CharArrayBuffer(r3);
    L7:
        r4.append(r5.getName());
        String r7 = r5.getValue();
        if (r7 == null) goto L10;
        r4.append('=');
        doFormatValue(r4, r7, r6);
    L10:
        int r8 = r5.getParameterCount();
        if (r8 <= 0) goto L15;
        int r9 = 0;
    L13:
        if (r9 >= r8) goto L15;
        r4.append("; ");
        formatNameValuePair(r4, r5.getParameter(r9), r6);
        r9 = r9 + 1;
    L15:
        return r4;
    L6:
        r4.ensureCapacity(r3);
        goto L7
    L17:
        throw new IllegalArgumentException("Header element must not be null.");
    }

    @Override // org.apache.http.message.HeaderValueFormatter
    public CharArrayBuffer formatNameValuePair(CharArrayBuffer r3, NameValuePair r4, boolean r5) {
        if (r4 == null) goto L12;
        int r6 = estimateNameValuePairLen(r4);
        if (r3 != null) goto L6;
        r3 = new CharArrayBuffer(r6);
    L7:
        r3.append(r4.getName());
        String r7 = r4.getValue();
        if (r7 == null) goto L10;
        r3.append('=');
        doFormatValue(r3, r7, r5);
    L10:
        return r3;
    L6:
        r3.ensureCapacity(r6);
        goto L7
    L12:
        throw new IllegalArgumentException("NameValuePair must not be null.");
    }

    @Override // org.apache.http.message.HeaderValueFormatter
    public CharArrayBuffer formatParameters(CharArrayBuffer r3, NameValuePair[] r4, boolean r5) {
        if (r4 == null) goto L15;
        int r6 = estimateParametersLen(r4);
        if (r3 != null) goto L6;
        r3 = new CharArrayBuffer(r6);
    L7:
        int r7 = 0;
    L9:
        if (r7 >= r4.length) goto L13;
        if (r7 <= 0) goto L12;
        r3.append("; ");
    L12:
        formatNameValuePair(r3, r4[r7], r5);
        r7 = r7 + 1;
        goto L9
    L13:
        return r3;
    L6:
        r3.ensureCapacity(r6);
        goto L7
    L15:
        throw new IllegalArgumentException("Parameters must not be null.");
    }
}

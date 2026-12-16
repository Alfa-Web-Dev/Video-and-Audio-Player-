package org.jaudiotagger.logging;

import java.text.StringCharacterIterator;

/* JADX INFO: loaded from: classes7.dex */
public class XMLTagDisplayFormatter extends AbstractTagDisplayFormatter {
    private static XMLTagDisplayFormatter formatter = null;
    protected static final String xmlCDataTagClose = "]]>";
    protected static final String xmlCDataTagOpen = "<![CDATA[";
    protected static final String xmlCloseEnd = ">";
    protected static final String xmlCloseStart = "</";
    protected static final String xmlOpenEnd = ">";
    protected static final String xmlOpenStart = "<";
    protected static final String xmlSingleTagClose = " />";
    StringBuffer sb;

    public XMLTagDisplayFormatter() {
        this.sb = new StringBuffer();
    }

    public static String replaceXMLCharacters(String r3) {
        StringBuffer r4 = new StringBuffer();
        StringCharacterIterator r5 = new StringCharacterIterator(r3);
        char r6 = r5.first();
    L4:
        if (r6 == 65535) goto L23;
        if (r6 != '\"') goto L8;
        r4.append("&quot;");
    L21:
        r6 = r5.next();
        goto L4
    L8:
        if (r6 != '<') goto L10;
        r4.append("&lt;");
        goto L21
    L10:
        if (r6 != '>') goto L12;
        r4.append("&gt;");
        goto L21
    L12:
        if (r6 != '&') goto L14;
        r4.append("&amp;");
        goto L21
    L14:
        if (r6 == '\'') goto L16;
        r4.append(r6);
        goto L21
    L16:
        r4.append("&apos;");
        goto L21
    L23:
        return r4.toString();
    }

    public static String xmlCData(String r4) {
        StringBuffer r3 = new StringBuffer();
        int r5 = 0;
    L4:
        if (r5 >= r4.length()) goto L14;
        char r6 = r4.charAt(r5);
        if (Character.isLetterOrDigit(r6) == false) goto L8;
    L11:
        r3.append(r6);
    L12:
        r5 = r5 + 1;
        goto L4
    L8:
        if (Character.isSpaceChar(r6) == true) goto L11;
        r3.append("&#x");
        r3.append(Integer.toString(Character.codePointAt(r4, r5), 16));
        goto L12
    L14:
        return xmlCDataTagOpen + r3 + xmlCDataTagClose;
    }

    public static String xmlClose(String r3) {
        return xmlCloseStart + r3 + ">";
    }

    public static String xmlFullTag(String r3, String r4) {
        return xmlOpen(r3) + xmlCData(r4) + xmlClose(r3);
    }

    public static String xmlOpen(String r3) {
        return xmlOpenStart + r3 + ">";
    }

    public static String xmlOpenHeading(String r3, String r4) {
        return xmlOpen(r3 + " id=\"" + r4 + "\"");
    }

    public static String xmlSingleTag(String r3) {
        return xmlOpenStart + r3 + xmlSingleTagClose;
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void addElement(String r3, String r4) {
        this.sb.append(xmlFullTag(r3, replaceXMLCharacters(r4)));
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void closeHeadingElement(String r3) {
        this.sb.append(xmlClose(r3));
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void openHeadingElement(String r3, String r4) {
        if (r4.length() != 0) goto L6;
        this.sb.append(xmlOpen(r3));
        return;
    L6:
        this.sb.append(xmlOpenHeading(r3, replaceXMLCharacters(r4)));
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public String toString() {
        return this.sb.toString();
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void addElement(String r3, int r4) {
        addElement(r3, String.valueOf(r4));
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void addElement(String r3, boolean r4) {
        addElement(r3, String.valueOf(r4));
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void openHeadingElement(String r3, boolean r4) {
        openHeadingElement(r3, String.valueOf(r4));
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void openHeadingElement(String r3, int r4) {
        openHeadingElement(r3, String.valueOf(r4));
    }
}

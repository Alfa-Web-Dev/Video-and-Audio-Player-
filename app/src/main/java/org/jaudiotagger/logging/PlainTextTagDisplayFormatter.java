package org.jaudiotagger.logging;

/* JADX INFO: loaded from: classes7.dex */
public class PlainTextTagDisplayFormatter extends AbstractTagDisplayFormatter {
    private static PlainTextTagDisplayFormatter formatter;
    StringBuffer indent;
    StringBuffer sb;

    public PlainTextTagDisplayFormatter() {
        this.sb = new StringBuffer();
        this.indent = new StringBuffer();
    }

    public static AbstractTagDisplayFormatter getInstanceOf() {
        if (formatter != null) goto L6;
        formatter = new PlainTextTagDisplayFormatter();
    L6:
        return formatter;
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void addElement(String r3, String r4) {
        StringBuffer r5 = this.sb;
        r5.append(this.indent);
        r5.append(r3);
        r5.append(":");
        r5.append(r4);
        r5.append('\n');
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void closeHeadingElement(String r3) {
        decreaseLevel();
    }

    public void decreaseLevel() {
        this.level--;
        StringBuffer r3 = this.indent;
        this.indent = new StringBuffer(r3.substring(0, r3.length() - 2));
    }

    public void increaseLevel() {
        this.level++;
        this.indent.append("  ");
    }

    @Override // org.jaudiotagger.logging.AbstractTagDisplayFormatter
    public void openHeadingElement(String r3, String r4) {
        addElement(r3, r4);
        increaseLevel();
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

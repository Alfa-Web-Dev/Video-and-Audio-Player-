package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HeaderElementIterator;
import org.apache.http.HeaderIterator;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHeaderElementIterator implements HeaderElementIterator {
    private CharArrayBuffer buffer;
    private HeaderElement currentElement;
    private ParserCursor cursor;
    private final HeaderIterator headerIt;
    private final HeaderValueParser parser;

    public BasicHeaderElementIterator(HeaderIterator r3, HeaderValueParser r4) {
        this.currentElement = null;
        this.buffer = null;
        this.cursor = null;
        if (r3 == null) goto L10;
        if (r4 == null) goto L8;
        this.headerIt = r3;
        this.parser = r4;
        return;
    L8:
        throw new IllegalArgumentException("Parser may not be null");
    L10:
        throw new IllegalArgumentException("Header iterator may not be null");
    }

    private void bufferHeaderValue() {
        this.cursor = null;
        this.buffer = null;
    L4:
        if (this.headerIt.hasNext() == false) goto L17;
        Header r3 = this.headerIt.nextHeader();
        if ((r3 instanceof FormattedHeader) == true) goto L7;
        String r4 = r3.getValue();
        if (r4 == null) goto L4;
        CharArrayBuffer r5 = new CharArrayBuffer(r4.length());
        this.buffer = r5;
        r5.append(r4);
        this.cursor = new ParserCursor(0, this.buffer.length());
        return;
    L7:
        FormattedHeader r6 = (FormattedHeader) r3;
        CharArrayBuffer r7 = r6.getBuffer();
        this.buffer = r7;
        ParserCursor r8 = new ParserCursor(0, r7.length());
        this.cursor = r8;
        r8.updatePos(r6.getValuePos());
        return;
    }

    private void parseNextElement() {
    L3:
        if (this.headerIt.hasNext() == false) goto L5;
    L8:
        ParserCursor r3 = this.cursor;
        if (r3 != null) goto L11;
    L12:
        bufferHeaderValue();
    L14:
        if (this.cursor == null) goto L3;
    L16:
        if (this.cursor.atEnd() == true) goto L24;
        HeaderElement r4 = this.parser.parseHeaderElement(this.buffer, this.cursor);
        if (r4.getName().length() != 0) goto L21;
        if (r4.getValue() == null) goto L16;
    L21:
        this.currentElement = r4;
        return;
    L24:
        if (this.cursor.atEnd() == false) goto L3;
        this.cursor = null;
        this.buffer = null;
        goto L3
    L11:
        if (r3.atEnd() == false) goto L14;
    L5:
        if (this.cursor != null) goto L8;
    }

    @Override // org.apache.http.HeaderElementIterator, java.util.Iterator
    public boolean hasNext() {
        if (this.currentElement != null) goto L6;
        parseNextElement();
    L6:
        if (this.currentElement == null) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextElement();
    }

    @Override // org.apache.http.HeaderElementIterator
    public HeaderElement nextElement() throws NoSuchElementException {
        if (this.currentElement != null) goto L5;
        parseNextElement();
    L5:
        HeaderElement r3 = this.currentElement;
        if (r3 == null) goto L10;
        this.currentElement = null;
        return r3;
    L10:
        throw new NoSuchElementException("No more header elements available");
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Remove not supported");
    }

    public BasicHeaderElementIterator(HeaderIterator r3) {
        this(r3, BasicHeaderValueParser.DEFAULT);
    }
}

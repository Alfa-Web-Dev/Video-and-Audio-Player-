package org.apache.http.message;

import java.util.List;
import java.util.NoSuchElementException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;

/* JADX INFO: loaded from: classes7.dex */
public class BasicListHeaderIterator implements HeaderIterator {
    protected final List allHeaders;
    protected int currentIndex;
    protected String headerName;
    protected int lastIndex;

    public BasicListHeaderIterator(List r3, String r4) {
        if (r3 == null) goto L7;
        this.allHeaders = r3;
        this.headerName = r4;
        this.currentIndex = findNext(-1);
        this.lastIndex = -1;
        return;
    L7:
        throw new IllegalArgumentException("Header list must not be null.");
    }

    protected boolean filterHeader(int r3) {
        if (this.headerName != null) goto L6;
        return true;
    L6:
        String r4 = ((Header) this.allHeaders.get(r3)).getName();
        return this.headerName.equalsIgnoreCase(r4);
    }

    protected int findNext(int r4) {
        if (r4 >= (-1)) goto L5;
        return -1;
    L5:
        int r3 = this.allHeaders.size() - 1;
        boolean r5 = false;
    L6:
        if (r5 == true) goto L9;
        if (r4 >= r3) goto L9;
        r4 = r4 + 1;
        r5 = filterHeader(r4);
    L9:
        if (r5 == false) goto L11;
        return r4;
    L11:
        return -1;
    }

    @Override // org.apache.http.HeaderIterator, java.util.Iterator
    public boolean hasNext() {
        if (this.currentIndex < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextHeader();
    }

    @Override // org.apache.http.HeaderIterator
    public Header nextHeader() throws NoSuchElementException {
        int r3 = this.currentIndex;
        if (r3 < 0) goto L7;
        this.lastIndex = r3;
        this.currentIndex = findNext(r3);
        return (Header) this.allHeaders.get(r3);
    L7:
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        int r3 = this.lastIndex;
        if (r3 < 0) goto L7;
        this.allHeaders.remove(r3);
        this.lastIndex = -1;
        this.currentIndex--;
        return;
    L7:
        throw new IllegalStateException("No header to remove.");
    }
}

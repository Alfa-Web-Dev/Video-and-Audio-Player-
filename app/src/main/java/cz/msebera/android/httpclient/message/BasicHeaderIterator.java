package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderIterator;
import cz.msebera.android.httpclient.util.Args;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public class BasicHeaderIterator implements HeaderIterator {
    protected final Header[] allHeaders;
    protected int currentIndex;
    protected String headerName;

    public BasicHeaderIterator(Header[] r3, String r4) {
        this.allHeaders = (Header[]) Args.notNull(r3, "Header array");
        this.headerName = r4;
        this.currentIndex = findNext(-1);
    }

    protected boolean filterHeader(int r3) {
        String r4 = this.headerName;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.equalsIgnoreCase(this.allHeaders[r3].getName()) == true) goto L11;
        return false;
    L11:
        return true;
    }

    protected int findNext(int r4) {
        if (r4 >= (-1)) goto L5;
        return -1;
    L5:
        int r3 = this.allHeaders.length - 1;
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

    @Override // cz.msebera.android.httpclient.HeaderIterator, java.util.Iterator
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

    @Override // cz.msebera.android.httpclient.HeaderIterator
    public Header nextHeader() throws NoSuchElementException {
        int r3 = this.currentIndex;
        if (r3 < 0) goto L7;
        this.currentIndex = findNext(r3);
        return this.allHeaders[r3];
    L7:
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Removing headers is not supported.");
    }
}

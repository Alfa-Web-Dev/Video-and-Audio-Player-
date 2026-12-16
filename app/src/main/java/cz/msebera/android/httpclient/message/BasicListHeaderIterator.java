package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderIterator;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public class BasicListHeaderIterator implements HeaderIterator {
    protected final List<Header> allHeaders;
    protected int currentIndex;
    protected String headerName;
    protected int lastIndex;

    public BasicListHeaderIterator(List<Header> r3, String r4) {
        this.allHeaders = (List) Args.notNull(r3, "Header list");
        this.headerName = r4;
        this.currentIndex = findNext(-1);
        this.lastIndex = -1;
    }

    protected boolean filterHeader(int r3) {
        if (this.headerName != null) goto L6;
        return true;
    L6:
        String r4 = this.allHeaders.get(r3).getName();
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
        this.lastIndex = r3;
        this.currentIndex = findNext(r3);
        return this.allHeaders.get(r3);
    L7:
        throw new NoSuchElementException("Iteration already finished.");
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        if (this.lastIndex < 0) goto L5;
        boolean r3 = true;
    L6:
        Asserts.check(r3, "No header to remove");
        this.allHeaders.remove(this.lastIndex);
        this.lastIndex = -1;
        this.currentIndex--;
        return;
    L5:
        r3 = false;
        goto L6
    }
}

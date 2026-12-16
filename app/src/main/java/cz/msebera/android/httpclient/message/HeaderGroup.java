package cz.msebera.android.httpclient.message;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderIterator;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class HeaderGroup implements Cloneable, Serializable {
    private static final long serialVersionUID = 2608834160639271617L;
    private final Header[] EMPTY;
    private final List<Header> headers;

    public HeaderGroup() {
        this.EMPTY = new Header[0];
        this.headers = new ArrayList(16);
    }

    public void addHeader(Header r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.headers.add(r3);
    }

    public void clear() {
        this.headers.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean containsHeader(String r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.headers.size()) goto L10;
        if (this.headers.get(r3).getName().equalsIgnoreCase(r4) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public HeaderGroup copy() {
        HeaderGroup r3 = new HeaderGroup();
        r3.headers.addAll(this.headers);
        return r3;
    }

    public Header[] getAllHeaders() {
        List<Header> r3 = this.headers;
        return (Header[]) r3.toArray(new Header[r3.size()]);
    }

    public Header getCondensedHeader(String r6) {
        Header[] r3 = getHeaders(r6);
        if (r3.length != 0) goto L6;
        return null;
    L6:
        int r4 = 1;
        if (r3.length == 1) goto L9;
        CharArrayBuffer r5 = new CharArrayBuffer(128);
        r5.append(r3[0].getValue());
    L12:
        if (r4 >= r3.length) goto L15;
        r5.append(", ");
        r5.append(r3[r4].getValue());
        r4 = r4 + 1;
        goto L12
    L15:
        return new BasicHeader(r6.toLowerCase(Locale.ROOT), r5.toString());
    L9:
        return r3[0];
    }

    public Header getFirstHeader(String r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.headers.size()) goto L9;
        Header r5 = this.headers.get(r3);
        if (r5.getName().equalsIgnoreCase(r4) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return null;
    }

    public Header[] getHeaders(String r5) {
        ArrayList r3 = null;
        int r4 = 0;
    L4:
        if (r4 >= this.headers.size()) goto L11;
        Header r6 = this.headers.get(r4);
        if (r6.getName().equalsIgnoreCase(r5) == false) goto L10;
        if (r3 != null) goto L9;
        r3 = new ArrayList();
    L9:
        r3.add(r6);
    L10:
        r4 = r4 + 1;
        goto L4
    L11:
        if (r3 == null) goto L15;
        return (Header[]) r3.toArray(new Header[r3.size()]);
    L15:
        return this.EMPTY;
    }

    public Header getLastHeader(String r4) {
        int r3 = this.headers.size() - 1;
    L3:
        if (r3 < 0) goto L8;
        Header r5 = this.headers.get(r3);
        if (r5.getName().equalsIgnoreCase(r4) == true) goto L6;
        r3 = r3 - 1;
        goto L3
    L6:
        return r5;
    L8:
        return null;
    }

    public HeaderIterator iterator() {
        return new BasicListHeaderIterator(this.headers, null);
    }

    public void removeHeader(Header r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.headers.remove(r3);
    }

    public void setHeaders(Header[] r3) {
        clear();
        if (r3 != null) goto L5;
        return;
    L5:
        Collections.addAll(this.headers, r3);
    }

    public String toString() {
        return this.headers.toString();
    }

    public void updateHeader(Header r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r3 = 0;
    L6:
        if (r3 >= this.headers.size()) goto L12;
        if (this.headers.get(r3).getName().equalsIgnoreCase(r4.getName()) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        this.headers.set(r3, r4);
        return;
    L12:
        this.headers.add(r4);
    }

    public HeaderIterator iterator(String r3) {
        return new BasicListHeaderIterator(this.headers, r3);
    }
}

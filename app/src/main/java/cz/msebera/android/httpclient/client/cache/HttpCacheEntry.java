package cz.msebera.android.httpclient.client.cache;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderIterator;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.StatusLine;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.utils.DateUtils;
import cz.msebera.android.httpclient.message.HeaderGroup;
import cz.msebera.android.httpclient.util.Args;
import java.io.Serializable;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class HttpCacheEntry implements Serializable {
    private static final String REQUEST_METHOD_HEADER_NAME = "Hc-Request-Method";
    private static final long serialVersionUID = -6300496422359477413L;
    private final Date date;
    private final Date requestDate;
    private final Resource resource;
    private final Date responseDate;
    private final HeaderGroup responseHeaders;
    private final StatusLine statusLine;
    private final Map<String, String> variantMap;

    public HttpCacheEntry(Date r3, Date r4, StatusLine r5, Header[] r6, Resource r7, Map<String, String> r8, String r9) {
        Args.notNull(r3, "Request date");
        Args.notNull(r4, "Response date");
        Args.notNull(r5, "Status line");
        Args.notNull(r6, "Response headers");
        this.requestDate = r3;
        this.responseDate = r4;
        this.statusLine = r5;
        HeaderGroup r10 = new HeaderGroup();
        this.responseHeaders = r10;
        r10.setHeaders(r6);
        this.resource = r7;
        if (r8 == null) goto L5;
        HashMap r11 = new HashMap(r8);
    L6:
        this.variantMap = r11;
        this.date = parseDate();
        return;
    L5:
        r11 = null;
        goto L6
    }

    private Date parseDate() {
        Header r3 = getFirstHeader("Date");
        if (r3 != null) goto L7;
        return null;
    L7:
        return DateUtils.parseDate(r3.getValue());
    }

    public Header[] getAllHeaders() {
        HeaderGroup r3 = new HeaderGroup();
        HeaderIterator r4 = this.responseHeaders.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Header r5 = (Header) r4.next();
        if (REQUEST_METHOD_HEADER_NAME.equals(r5.getName()) == true) goto L4;
        r3.addHeader(r5);
        goto L4
    L9:
        return r3.getAllHeaders();
    }

    public Date getDate() {
        return this.date;
    }

    public Header getFirstHeader(String r3) {
        if (REQUEST_METHOD_HEADER_NAME.equalsIgnoreCase(r3) == false) goto L7;
        return null;
    L7:
        return this.responseHeaders.getFirstHeader(r3);
    }

    public Header[] getHeaders(String r3) {
        if (REQUEST_METHOD_HEADER_NAME.equalsIgnoreCase(r3) == false) goto L7;
        return new Header[0];
    L7:
        return this.responseHeaders.getHeaders(r3);
    }

    public ProtocolVersion getProtocolVersion() {
        return this.statusLine.getProtocolVersion();
    }

    public String getReasonPhrase() {
        return this.statusLine.getReasonPhrase();
    }

    public Date getRequestDate() {
        return this.requestDate;
    }

    public String getRequestMethod() {
        Header r3 = this.responseHeaders.getFirstHeader(REQUEST_METHOD_HEADER_NAME);
        if (r3 != null) goto L5;
        return "GET";
    L5:
        return r3.getValue();
    }

    public Resource getResource() {
        return this.resource;
    }

    public Date getResponseDate() {
        return this.responseDate;
    }

    public int getStatusCode() {
        return this.statusLine.getStatusCode();
    }

    public StatusLine getStatusLine() {
        return this.statusLine;
    }

    public Map<String, String> getVariantMap() {
        return Collections.unmodifiableMap(this.variantMap);
    }

    public boolean hasVariants() {
        if (getFirstHeader("Vary") == null) goto L6;
        return true;
    L6:
        return false;
    }

    public String toString() {
        return "[request date=" + this.requestDate + "; response date=" + this.responseDate + "; statusLine=" + this.statusLine + "]";
    }

    public HttpCacheEntry(Date r9, Date r10, StatusLine r11, Header[] r12, Resource r13, Map<String, String> r14) {
        this(r9, r10, r11, r12, r13, r14, null);
    }

    public HttpCacheEntry(Date r8, Date r9, StatusLine r10, Header[] r11, Resource r12) {
        this(r8, r9, r10, r11, r12, new HashMap());
    }

    public HttpCacheEntry(Date r9, Date r10, StatusLine r11, Header[] r12, Resource r13, String r14) {
        this(r9, r10, r11, r12, r13, new HashMap(), r14);
    }
}

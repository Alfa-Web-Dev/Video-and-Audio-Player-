package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.cache.HeaderConstants;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntry;
import cz.msebera.android.httpclient.client.utils.DateUtils;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
class CacheValidityPolicy {
    public static final long MAX_AGE = 2147483648L;

    CacheValidityPolicy() {
    }

    protected boolean contentLengthHeaderMatchesActualLength(HttpCacheEntry r5) {
        if (hasContentLengthHeader(r5) == true) goto L5;
        return true;
    L5:
        if (r5.getResource() != null) goto L7;
        return false;
    L7:
        if (getContentLengthValue(r5) == r5.getResource().length()) goto L14;
        return false;
    L14:
        return true;
    }

    protected long getAgeValue(HttpCacheEntry r12) {
        Header[] r13 = r12.getHeaders("Age");
        int r3 = r13.length;
        int r4 = 0;
        long r5 = 0;
    L3:
        if (r4 >= r3) goto L14;
        long r7 = 2147483648L;
        long r9 = Long.parseLong(r13[r4].getValue());     // Catch: NumberFormatException -> L15
        if (r9 < 0) goto L11;
        r7 = r9;
    L11:
        if (r7 <= r5) goto L13;
        r5 = r7;
    L13:
        r4 = r4 + 1;
        goto L3
    L14:
        return r5;
    }

    protected long getApparentAgeSecs(HttpCacheEntry r6) {
        Date r3 = r6.getDate();
        if (r3 != null) goto L6;
        return 2147483648L;
    L6:
        long r4 = r6.getResponseDate().getTime() - r3.getTime();
        if (r4 >= 0) goto L10;
        return 0;
    L10:
        return r4 / 1000;
    }

    protected long getContentLengthValue(HttpCacheEntry r3) {
        Header r4 = r3.getFirstHeader("Content-Length");
        if (r4 != null) goto L8;
        return -1;
    L8:
        return Long.parseLong(r4.getValue());
    L10:
        return -1;
    }

    protected long getCorrectedInitialAgeSecs(HttpCacheEntry r5) {
        return getCorrectedReceivedAgeSecs(r5) + getResponseDelaySecs(r5);
    }

    protected long getCorrectedReceivedAgeSecs(HttpCacheEntry r5) {
        long r3 = getApparentAgeSecs(r5);
        long r4 = getAgeValue(r5);
        if (r3 <= r4) goto L5;
        return r3;
    L5:
        return r4;
    }

    public long getCurrentAgeSecs(HttpCacheEntry r3, Date r4) {
        return getCorrectedInitialAgeSecs(r3) + getResidentTimeSecs(r3, r4);
    }

    @Deprecated
    protected Date getDateValue(HttpCacheEntry r3) {
        return r3.getDate();
    }

    protected Date getExpirationDate(HttpCacheEntry r3) {
        Header r4 = r3.getFirstHeader("Expires");
        if (r4 != null) goto L7;
        return null;
    L7:
        return DateUtils.parseDate(r4.getValue());
    }

    public long getFreshnessLifetimeSecs(HttpCacheEntry r6) {
        long r3 = getMaxAge(r6);
        if (r3 <= (-1)) goto L5;
        return r3;
    L5:
        Date r4 = r6.getDate();
        if (r4 != null) goto L8;
        return 0;
    L8:
        Date r7 = getExpirationDate(r6);
        if (r7 != null) goto L12;
        return 0;
    L12:
        return (r7.getTime() - r4.getTime()) / 1000;
    }

    public long getHeuristicFreshnessLifetimeSecs(HttpCacheEntry r3, float r4, long r5) {
        Date r6 = r3.getDate();
        Date r7 = getLastModifiedValue(r3);
        if (r6 == null) goto L10;
        if (r7 == null) goto L10;
        long r8 = r6.getTime() - r7.getTime();
        if (r8 >= 0) goto L9;
        return 0;
    L9:
        return (long) (r4 * (r8 / 1000));
    L10:
        return r5;
    }

    protected Date getLastModifiedValue(HttpCacheEntry r3) {
        Header r4 = r3.getFirstHeader("Last-Modified");
        if (r4 != null) goto L7;
        return null;
    L7:
        return DateUtils.parseDate(r4.getValue());
    }

    protected long getMaxAge(HttpCacheEntry r14) {
        Header[] r15 = r14.getHeaders("Cache-Control");
        int r3 = r15.length;
        long r5 = -1;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L19;
        HeaderElement[] r7 = r15[r4].getElements();
        int r8 = r7.length;
        int r9 = 0;
    L5:
        if (r9 >= r8) goto L18;
        HeaderElement r10 = r7[r9];
        if ("max-age".equals(r10.getName()) == false) goto L9;
    L20:
        long r11 = Long.parseLong(r10.getValue());     // Catch: NumberFormatException -> L16
        if (r5 != (-1)) goto L14;
    L15:
        r5 = r11;
    L17:
        r9 = r9 + 1;
        goto L5
    L14:
        if (r11 >= r5) goto L17;
    L16:
        r5 = 0;
        goto L17
    L9:
        if ("s-maxage".equals(r10.getName()) == false) goto L17;
    L18:
        r4 = r4 + 1;
        goto L3
    L19:
        return r5;
    }

    protected long getResidentTimeSecs(HttpCacheEntry r3, Date r4) {
        return (r4.getTime() - r3.getResponseDate().getTime()) / 1000;
    }

    protected long getResponseDelaySecs(HttpCacheEntry r5) {
        return (r5.getResponseDate().getTime() - r5.getRequestDate().getTime()) / 1000;
    }

    public long getStalenessSecs(HttpCacheEntry r4, Date r5) {
        long r3 = getCurrentAgeSecs(r4, r5);
        long r6 = getFreshnessLifetimeSecs(r4);
        if (r3 > r6) goto L7;
        return 0;
    L7:
        return r3 - r6;
    }

    public boolean hasCacheControlDirective(HttpCacheEntry r8, String r9) {
        Header[] r10 = r8.getHeaders("Cache-Control");
        int r3 = r10.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L12;
        HeaderElement[] r5 = r10[r4].getElements();
        int r6 = r5.length;
        int r7 = 0;
    L5:
        if (r7 >= r6) goto L11;
        if (r9.equalsIgnoreCase(r5[r7].getName()) == true) goto L8;
        r7 = r7 + 1;
        goto L5
    L8:
        return true;
    L11:
        r4 = r4 + 1;
        goto L3
    L12:
        return false;
    }

    protected boolean hasContentLengthHeader(HttpCacheEntry r3) {
        if (r3.getFirstHeader("Content-Length") == null) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isResponseFresh(HttpCacheEntry r3, Date r4) {
        if (getCurrentAgeSecs(r3, r4) >= getFreshnessLifetimeSecs(r3)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isResponseHeuristicallyFresh(HttpCacheEntry r3, Date r4, float r5, long r6) {
        if (getCurrentAgeSecs(r3, r4) >= getHeuristicFreshnessLifetimeSecs(r3, r5, r6)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isRevalidatable(HttpCacheEntry r3) {
        if (r3.getFirstHeader("ETag") == null) goto L5;
        return true;
    L5:
        if (r3.getFirstHeader("Last-Modified") != null) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean mayReturnStaleIfError(HttpRequest r3, HttpCacheEntry r4, Date r5) {
        long r6 = getStalenessSecs(r4, r5);
        if (mayReturnStaleIfError(r3.getHeaders("Cache-Control"), r6) == false) goto L5;
        return true;
    L5:
        if (mayReturnStaleIfError(r4.getHeaders("Cache-Control"), r6) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public boolean mayReturnStaleWhileRevalidating(HttpCacheEntry r13, Date r14) {
        Header[] r3 = r13.getHeaders("Cache-Control");
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L15;
        HeaderElement[] r6 = r3[r5].getElements();
        int r7 = r6.length;
        int r8 = 0;
    L5:
        if (r8 >= r7) goto L14;
        HeaderElement r9 = r6[r8];
        if (HeaderConstants.STALE_WHILE_REVALIDATE.equalsIgnoreCase(r9.getName()) == false) goto L13;
        if (getStalenessSecs(r13, r14) > Integer.parseInt(r9.getValue())) goto L13;
        return true;
    L13:
        r8 = r8 + 1;
        goto L5
    L14:
        r5 = r5 + 1;
        goto L3
    L15:
        return false;
    }

    public boolean mustRevalidate(HttpCacheEntry r3) {
        return hasCacheControlDirective(r3, HeaderConstants.CACHE_CONTROL_MUST_REVALIDATE);
    }

    public boolean proxyRevalidate(HttpCacheEntry r3) {
        return hasCacheControlDirective(r3, HeaderConstants.CACHE_CONTROL_PROXY_REVALIDATE);
    }

    private boolean mayReturnStaleIfError(Header[] r11, long r12) {
        int r3 = r11.length;
        int r4 = 0;
        boolean r5 = false;
    L3:
        if (r4 >= r3) goto L14;
        HeaderElement[] r6 = r11[r4].getElements();
        int r7 = r6.length;
        int r8 = 0;
    L5:
        if (r8 >= r7) goto L13;
        HeaderElement r9 = r6[r8];
        if (HeaderConstants.STALE_IF_ERROR.equals(r9.getName()) == false) goto L12;
        if (r12 > Integer.parseInt(r9.getValue())) goto L12;
        r5 = true;
    L12:
        r8 = r8 + 1;
    L13:
        r4 = r4 + 1;
        goto L3
    L14:
        return r5;
    }
}

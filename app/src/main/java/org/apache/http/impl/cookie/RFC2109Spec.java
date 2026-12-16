package org.apache.http.impl.cookie;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookiePathComparator;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class RFC2109Spec extends CookieSpecBase {
    private static final String[] DATE_PATTERNS = null;
    private static final CookiePathComparator PATH_COMPARATOR = null;
    private final String[] datepatterns;
    private final boolean oneHeader;

    static {
        PATH_COMPARATOR = new CookiePathComparator();
        DATE_PATTERNS = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", DateUtils.PATTERN_RFC1036, "EEE MMM d HH:mm:ss yyyy"};
    }

    public RFC2109Spec(String[] r3, boolean r4) {
        if (r3 == null) goto L5;
        this.datepatterns = (String[]) r3.clone();
    L6:
        this.oneHeader = r4;
        registerAttribHandler("version", new RFC2109VersionHandler());
        registerAttribHandler("path", new BasicPathHandler());
        registerAttribHandler("domain", new RFC2109DomainHandler());
        registerAttribHandler("max-age", new BasicMaxAgeHandler());
        registerAttribHandler("secure", new BasicSecureHandler());
        registerAttribHandler("comment", new BasicCommentHandler());
        registerAttribHandler("expires", new BasicExpiresHandler(this.datepatterns));
        return;
    L5:
        this.datepatterns = DATE_PATTERNS;
        goto L6
    }

    private List<Header> doFormatManyHeaders(List<Cookie> r6) {
        ArrayList r3 = new ArrayList(r6.size());
        Iterator<Cookie> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Cookie r4 = r7.next();
        int r5 = r4.getVersion();
        CharArrayBuffer r8 = new CharArrayBuffer(40);
        r8.append("Cookie: ");
        r8.append("$Version=");
        r8.append(Integer.toString(r5));
        r8.append("; ");
        formatCookieAsVer(r8, r4, r5);
        r3.add(new BufferedHeader(r8));
        goto L4
    L6:
        return r3;
    }

    private List<Header> doFormatOneHeader(List<Cookie> r5) {
        Iterator<Cookie> r3 = r5.iterator();
        int r4 = Integer.MAX_VALUE;
    L4:
        if (r3.hasNext() == false) goto L8;
        Cookie r6 = r3.next();
        if (r6.getVersion() >= r4) goto L4;
        r4 = r6.getVersion();
        goto L4
    L8:
        CharArrayBuffer r7 = new CharArrayBuffer(r5.size() * 40);
        r7.append("Cookie");
        r7.append(": ");
        r7.append("$Version=");
        r7.append(Integer.toString(r4));
        Iterator<Cookie> r8 = r5.iterator();
    L10:
        if (r8.hasNext() == false) goto L12;
        Cookie r9 = r8.next();
        r7.append("; ");
        formatCookieAsVer(r7, r9, r4);
        goto L10
    L12:
        ArrayList r10 = new ArrayList(1);
        r10.add(new BufferedHeader(r7));
        return r10;
    }

    protected void formatCookieAsVer(CharArrayBuffer r4, Cookie r5, int r6) {
        formatParamAsVer(r4, r5.getName(), r5.getValue(), r6);
        if (r5.getPath() == null) goto L10;
        if ((r5 instanceof ClientCookie) == false) goto L10;
        if (((ClientCookie) r5).containsAttribute("path") == false) goto L10;
        r4.append("; ");
        formatParamAsVer(r4, "$Path", r5.getPath(), r6);
    L10:
        if (r5.getDomain() != null) goto L12;
        return;
    L12:
        if ((r5 instanceof ClientCookie) == true) goto L14;
        return;
    L14:
        if (((ClientCookie) r5).containsAttribute("domain") == false) goto L19;
        r4.append("; ");
        formatParamAsVer(r4, "$Domain", r5.getDomain(), r6);
        return;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public List<Header> formatCookies(List<Cookie> r3) {
        if (r3 == null) goto L17;
        if (r3.isEmpty() == true) goto L15;
        if (r3.size() <= 1) goto L9;
        ArrayList r4 = new ArrayList(r3);
        Collections.sort(r4, PATH_COMPARATOR);
        r3 = r4;
    L9:
        if (this.oneHeader == false) goto L13;
        return doFormatOneHeader(r3);
    L13:
        return doFormatManyHeaders(r3);
    L15:
        throw new IllegalArgumentException("List of cookies may not be empty");
    L17:
        throw new IllegalArgumentException("List of cookies may not be null");
    }

    protected void formatParamAsVer(CharArrayBuffer r3, String r4, String r5, int r6) {
        r3.append(r4);
        r3.append("=");
        if (r5 == null) goto L9;
        if (r6 <= 0) goto L7;
        r3.append(TokenParser.DQUOTE);
        r3.append(r5);
        r3.append(TokenParser.DQUOTE);
        return;
    L7:
        r3.append(r5);
        return;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public int getVersion() {
        return 1;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public Header getVersionHeader() {
        return null;
    }

    @Override // org.apache.http.cookie.CookieSpec
    public List<Cookie> parse(Header r3, CookieOrigin r4) throws MalformedCookieException {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r3.getName().equalsIgnoreCase("Set-Cookie") == false) goto L9;
        return parse(r3.getElements(), r4);
    L9:
        throw new MalformedCookieException("Unrecognized cookie header '" + r3.toString() + "'");
    L11:
        throw new IllegalArgumentException("Cookie origin may not be null");
    L13:
        throw new IllegalArgumentException("Header may not be null");
    }

    public String toString() {
        return "rfc2109";
    }

    @Override // org.apache.http.impl.cookie.CookieSpecBase, org.apache.http.cookie.CookieSpec
    public void validate(Cookie r4, CookieOrigin r5) throws MalformedCookieException {
        if (r4 == null) goto L14;
        String r3 = r4.getName();
        if (r3.indexOf(32) != (-1)) goto L12;
        if (r3.startsWith("$") == true) goto L10;
        super.validate(r4, r5);
        return;
    L10:
        throw new CookieRestrictionViolationException("Cookie name may not start with $");
    L12:
        throw new CookieRestrictionViolationException("Cookie name may not contain blanks");
    L14:
        throw new IllegalArgumentException("Cookie may not be null");
    }

    public RFC2109Spec() {
        this(null, false);
    }
}

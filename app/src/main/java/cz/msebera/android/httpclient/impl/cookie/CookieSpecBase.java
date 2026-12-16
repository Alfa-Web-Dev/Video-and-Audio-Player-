package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.HeaderElement;
import cz.msebera.android.httpclient.NameValuePair;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.Cookie;
import cz.msebera.android.httpclient.cookie.CookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.CookieOrigin;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.util.Args;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public abstract class CookieSpecBase extends AbstractCookieSpec {
    public CookieSpecBase() {
    }

    protected static String getDefaultDomain(CookieOrigin r3) {
        return r3.getHost();
    }

    protected static String getDefaultPath(CookieOrigin r3) {
        String r4 = r3.getPath();
        int r5 = r4.lastIndexOf(47);
        if (r5 < 0) goto L8;
        if (r5 != 0) goto L7;
        r5 = 1;
    L7:
        return r4.substring(0, r5);
    L8:
        return r4;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public boolean match(Cookie r3, CookieOrigin r4) {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        Iterator<CookieAttributeHandler> r5 = getAttribHandlers().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (r5.next().match(r3, r4) == true) goto L4;
        return false;
    L9:
        return true;
    }

    protected List<Cookie> parse(HeaderElement[] r10, CookieOrigin r11) throws MalformedCookieException {
        ArrayList r3 = new ArrayList(r10.length);
        int r4 = r10.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L17;
        HeaderElement r6 = r10[r5];
        String r7 = r6.getName();
        String r8 = r6.getValue();
        if (r7 == null) goto L16;
        if (r7.isEmpty() == true) goto L16;
        BasicClientCookie r9 = new BasicClientCookie(r7, r8);
        r9.setPath(getDefaultPath(r11));
        r9.setDomain(getDefaultDomain(r11));
        NameValuePair[] r12 = r6.getParameters();
        int r13 = r12.length - 1;
    L10:
        if (r13 < 0) goto L15;
        NameValuePair r14 = r12[r13];
        String r15 = r14.getName().toLowerCase(Locale.ROOT);
        r9.setAttribute(r15, r14.getValue());
        CookieAttributeHandler r16 = findAttribHandler(r15);
        if (r16 == null) goto L14;
        r16.parse(r9, r14.getValue());
    L14:
        r13 = r13 - 1;
        goto L10
    L15:
        r3.add(r9);
    L16:
        r5 = r5 + 1;
        goto L3
    L17:
        return r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieSpec
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        Args.notNull(r4, "Cookie origin");
        Iterator<CookieAttributeHandler> r5 = getAttribHandlers().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().validate(r3, r4);
        goto L4
    }

    protected CookieSpecBase(HashMap<String, CookieAttributeHandler> r3) {
        super(r3);
    }

    protected CookieSpecBase(CommonCookieAttributeHandler... r3) {
        super(r3);
    }
}

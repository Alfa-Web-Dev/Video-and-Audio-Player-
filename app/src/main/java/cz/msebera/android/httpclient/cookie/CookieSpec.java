package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.annotation.Obsolete;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface CookieSpec {
    List<Header> formatCookies(List<Cookie> r3);

    @Obsolete
    int getVersion();

    @Obsolete
    Header getVersionHeader();

    boolean match(Cookie r3, CookieOrigin r4);

    List<Cookie> parse(Header r3, CookieOrigin r4) throws MalformedCookieException;

    void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException;
}

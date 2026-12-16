package org.apache.http.cookie;

import java.util.List;
import org.apache.http.Header;

/* JADX INFO: loaded from: classes7.dex */
public interface CookieSpec {
    List<Header> formatCookies(List<Cookie> r3);

    int getVersion();

    Header getVersionHeader();

    boolean match(Cookie r3, CookieOrigin r4);

    List<Cookie> parse(Header r3, CookieOrigin r4) throws MalformedCookieException;

    void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException;
}

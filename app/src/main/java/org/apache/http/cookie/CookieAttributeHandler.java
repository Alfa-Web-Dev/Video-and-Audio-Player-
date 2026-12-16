package org.apache.http.cookie;

/* JADX INFO: loaded from: classes7.dex */
public interface CookieAttributeHandler {
    boolean match(Cookie r3, CookieOrigin r4);

    void parse(SetCookie r3, String r4) throws MalformedCookieException;

    void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException;
}

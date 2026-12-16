package org.apache.http.client;

import java.util.Date;
import java.util.List;
import org.apache.http.cookie.Cookie;

/* JADX INFO: loaded from: classes7.dex */
public interface CookieStore {
    void addCookie(Cookie r3);

    void clear();

    boolean clearExpired(Date r3);

    List<Cookie> getCookies();
}

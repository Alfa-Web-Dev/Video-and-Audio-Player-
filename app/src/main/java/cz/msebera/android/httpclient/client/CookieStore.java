package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.cookie.Cookie;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface CookieStore {
    void addCookie(Cookie r3);

    void clear();

    boolean clearExpired(Date r3);

    List<Cookie> getCookies();
}

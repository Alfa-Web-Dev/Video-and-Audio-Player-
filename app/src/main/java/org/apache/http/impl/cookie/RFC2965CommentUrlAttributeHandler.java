package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieAttributeHandler;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;
import org.apache.http.cookie.SetCookie2;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RFC2965CommentUrlAttributeHandler implements CookieAttributeHandler {
    public RFC2965CommentUrlAttributeHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public boolean match(Cookie r3, CookieOrigin r4) {
        return true;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if ((r3 instanceof SetCookie2) == false) goto L6;
        ((SetCookie2) r3).setCommentURL(r4);
        return;
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void validate(Cookie r3, CookieOrigin r4) throws MalformedCookieException {
    }
}

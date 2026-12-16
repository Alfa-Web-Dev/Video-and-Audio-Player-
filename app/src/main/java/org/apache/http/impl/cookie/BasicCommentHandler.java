package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicCommentHandler extends AbstractCookieAttributeHandler {
    public BasicCommentHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L6;
        r3.setComment(r4);
        return;
    L6:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}

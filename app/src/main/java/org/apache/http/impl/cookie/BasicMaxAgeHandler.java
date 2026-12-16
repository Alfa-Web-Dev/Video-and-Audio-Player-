package org.apache.http.impl.cookie;

import java.util.Date;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicMaxAgeHandler extends AbstractCookieAttributeHandler {
    public BasicMaxAgeHandler() {
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r8, String r9) throws MalformedCookieException {
        if (r8 == null) goto L15;
        if (r9 == null) goto L13;
        int r3 = Integer.parseInt(r9);     // Catch: NumberFormatException -> L10
        if (r3 < 0) goto L9;
        r8.setExpiryDate(new Date(System.currentTimeMillis() + (((long) r3) * 1000)));
        return;
    L9:
        throw new MalformedCookieException("Negative max-age attribute: " + r9);
    L11:
        throw new MalformedCookieException("Invalid max-age attribute: " + r9);
    L13:
        throw new MalformedCookieException("Missing value for max-age attribute");
    L15:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}

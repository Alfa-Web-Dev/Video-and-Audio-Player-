package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.MalformedCookieException;
import org.apache.http.cookie.SetCookie;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BasicExpiresHandler extends AbstractCookieAttributeHandler {
    private final String[] datepatterns;

    public BasicExpiresHandler(String[] r3) {
        if (r3 == null) goto L7;
        this.datepatterns = r3;
        return;
    L7:
        throw new IllegalArgumentException("Array of date patterns may not be null");
    }

    @Override // org.apache.http.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        if (r3 == null) goto L11;
        if (r4 == null) goto L9;
        r3.setExpiryDate(DateUtils.parseDate(r4, this.datepatterns));     // Catch: DateParseException -> L6
        return;
    L7:
        throw new MalformedCookieException("Unable to parse expires attribute: " + r4);
    L9:
        throw new MalformedCookieException("Missing value for expires attribute");
    L11:
        throw new IllegalArgumentException("Cookie may not be null");
    }
}

package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class BasicMaxAgeHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {
    public BasicMaxAgeHandler() {
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "max-age";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r8, String r9) throws MalformedCookieException {
        Args.notNull(r8, "Cookie");
        if (r9 == null) goto L13;
        int r3 = Integer.parseInt(r9);     // Catch: NumberFormatException -> L10
        if (r3 < 0) goto L9;
        r8.setExpiryDate(new Date(System.currentTimeMillis() + (((long) r3) * 1000)));
        return;
    L9:
        throw new MalformedCookieException("Negative 'max-age' attribute: " + r9);
    L11:
        throw new MalformedCookieException("Invalid 'max-age' attribute: " + r9);
    L13:
        throw new MalformedCookieException("Missing value for 'max-age' attribute");
    }
}

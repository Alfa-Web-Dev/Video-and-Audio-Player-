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
public class BasicExpiresHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {
    private final String[] datepatterns;

    public BasicExpiresHandler(String[] r3) {
        Args.notNull(r3, "Array of date patterns");
        this.datepatterns = r3;
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "expires";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r3, String r4) throws MalformedCookieException {
        Args.notNull(r3, "Cookie");
        if (r4 == null) goto L11;
        Date r5 = cz.msebera.android.httpclient.client.utils.DateUtils.parseDate(r4, this.datepatterns);
        if (r5 == null) goto L9;
        r3.setExpiryDate(r5);
        return;
    L9:
        throw new MalformedCookieException("Invalid 'expires' attribute: " + r4);
    L11:
        throw new MalformedCookieException("Missing value for 'expires' attribute");
    }
}

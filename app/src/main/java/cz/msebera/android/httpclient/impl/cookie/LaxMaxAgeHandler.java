package cz.msebera.android.httpclient.impl.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler;
import cz.msebera.android.httpclient.cookie.MalformedCookieException;
import cz.msebera.android.httpclient.cookie.SetCookie;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.TextUtils;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class LaxMaxAgeHandler extends AbstractCookieAttributeHandler implements CommonCookieAttributeHandler {
    private static final Pattern MAX_AGE_PATTERN = null;

    static {
        MAX_AGE_PATTERN = Pattern.compile("^\\-?[0-9]+$");
    }

    public LaxMaxAgeHandler() {
    }

    @Override // cz.msebera.android.httpclient.cookie.CommonCookieAttributeHandler
    public String getAttributeName() {
        return "max-age";
    }

    @Override // cz.msebera.android.httpclient.cookie.CookieAttributeHandler
    public void parse(SetCookie r8, String r9) throws MalformedCookieException {
        Args.notNull(r8, "Cookie");
        if (TextUtils.isBlank(r9) == false) goto L6;
        return;
    L6:
        if (MAX_AGE_PATTERN.matcher(r9).matches() == false) goto L17;
        int r10 = Integer.parseInt(r9);     // Catch: NumberFormatException -> L14
        if (r10 < 0) goto L11;
        Date r3 = new Date(System.currentTimeMillis() + (((long) r10) * 1000));
    L12:
        r8.setExpiryDate(r3);
        return;
    L11:
        r3 = new Date(Long.MIN_VALUE);
    L19:
        return;
    }
}

package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class LaxRedirectStrategy extends DefaultRedirectStrategy {
    public static final LaxRedirectStrategy INSTANCE = null;
    private static final String[] REDIRECT_METHODS = null;

    static {
        INSTANCE = new LaxRedirectStrategy();
        REDIRECT_METHODS = new String[]{"GET", "POST", "HEAD", "DELETE"};
    }

    public LaxRedirectStrategy() {
    }

    @Override // cz.msebera.android.httpclient.impl.client.DefaultRedirectStrategy
    protected boolean isRedirectable(String r6) {
        String[] r3 = REDIRECT_METHODS;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (r3[r5].equalsIgnoreCase(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}

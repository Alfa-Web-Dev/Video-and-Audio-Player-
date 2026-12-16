package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.impl.cookie.BasicClientCookie;
import java.util.Comparator;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class CookiePriorityComparator implements Comparator<Cookie> {
    public static final CookiePriorityComparator INSTANCE = null;

    static {
        INSTANCE = new CookiePriorityComparator();
    }

    public CookiePriorityComparator() {
    }

    private int getPathLength(Cookie r3) {
        String r4 = r3.getPath();
        if (r4 != null) goto L5;
        return 1;
    L5:
        return r4.length();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Cookie r3, Cookie r4) {
        return compare2(r3, r4);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Cookie r3, Cookie r4) {
        int r5 = getPathLength(r3);
        int r6 = getPathLength(r4) - r5;
        if (r6 == 0) goto L5;
    L13:
        return r6;
    L5:
        if ((r3 instanceof BasicClientCookie) == false) goto L13;
        if ((r4 instanceof BasicClientCookie) == false) goto L13;
        Date r7 = ((BasicClientCookie) r3).getCreationDate();
        Date r8 = ((BasicClientCookie) r4).getCreationDate();
        if (r7 == null) goto L13;
        if (r8 == null) goto L13;
        return (int) (r7.getTime() - r8.getTime());
    }
}

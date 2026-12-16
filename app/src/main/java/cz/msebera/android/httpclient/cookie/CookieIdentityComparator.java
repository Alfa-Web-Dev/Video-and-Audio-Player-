package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class CookieIdentityComparator implements Serializable, Comparator<Cookie> {
    private static final long serialVersionUID = 4466565437490631532L;

    public CookieIdentityComparator() {
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Cookie r3, Cookie r4) {
        return compare2(r3, r4);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Cookie r7, Cookie r8) {
        int r3 = r7.getName().compareTo(r8.getName());
        if (r3 != 0) goto L18;
        String r4 = r7.getDomain();
        String r5 = "";
        if (r4 != null) goto L8;
        r4 = "";
    L10:
        String r6 = r8.getDomain();
        if (r6 != null) goto L14;
    L17:
        r3 = r4.compareToIgnoreCase(r5);
        goto L18
    L14:
        if (r6.indexOf(46) != (-1)) goto L16;
        r5 = r6 + ".local";
        goto L17
    L16:
        r5 = r6;
        goto L17
    L8:
        if (r4.indexOf(46) != (-1)) goto L10;
        r4 = r4 + ".local";
    L18:
        if (r3 != 0) goto L28;
        String r9 = r7.getPath();
        String r10 = "/";
        if (r9 != null) goto L22;
        r9 = "/";
    L22:
        String r11 = r8.getPath();
        if (r11 == null) goto L27;
        r10 = r11;
    L27:
        return r9.compareTo(r10);
    L28:
        return r3;
    }
}

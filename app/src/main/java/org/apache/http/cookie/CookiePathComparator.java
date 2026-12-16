package org.apache.http.cookie;

import java.io.Serializable;
import java.util.Comparator;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class CookiePathComparator implements Serializable, Comparator<Cookie> {
    private static final long serialVersionUID = 7523645369616405818L;

    public CookiePathComparator() {
    }

    private String normalizePath(Cookie r3) {
        String r4 = r3.getPath();
        if (r4 != null) goto L6;
        r4 = "/";
    L6:
        if (r4.endsWith("/") == false) goto L8;
        return r4;
    L8:
        return r4 + '/';
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Cookie r3, Cookie r4) {
        return compare2(r3, r4);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Cookie r3, Cookie r4) {
        String r5 = normalizePath(r3);
        String r6 = normalizePath(r4);
        if (r5.equals(r6) == false) goto L6;
        return 0;
    L6:
        if (r5.startsWith(r6) == false) goto L10;
        return -1;
    L10:
        if (r6.startsWith(r5) == false) goto L13;
        return 1;
    L13:
        return 0;
    }
}

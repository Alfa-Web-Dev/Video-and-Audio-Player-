package org.apache.http.impl.cookie;

import java.util.Collection;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecFactory;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BrowserCompatSpecFactory implements CookieSpecFactory {
    public BrowserCompatSpecFactory() {
    }

    @Override // org.apache.http.cookie.CookieSpecFactory
    public CookieSpec newInstance(HttpParams r3) {
        if (r3 == null) goto L10;
        Collection r4 = (Collection) r3.getParameter("http.protocol.cookie-datepatterns");
        if (r4 == null) goto L6;
        String[] r5 = (String[]) r4.toArray(new String[r4.size()]);
    L8:
        return new BrowserCompatSpec(r5);
    L6:
        r5 = null;
        goto L8
    L10:
        return new BrowserCompatSpec();
    }
}

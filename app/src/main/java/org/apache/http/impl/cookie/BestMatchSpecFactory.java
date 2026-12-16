package org.apache.http.impl.cookie;

import java.util.Collection;
import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecFactory;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class BestMatchSpecFactory implements CookieSpecFactory {
    public BestMatchSpecFactory() {
    }

    @Override // org.apache.http.cookie.CookieSpecFactory
    public CookieSpec newInstance(HttpParams r4) {
        if (r4 == null) goto L10;
        Collection r3 = (Collection) r4.getParameter("http.protocol.cookie-datepatterns");
        if (r3 == null) goto L6;
        String[] r5 = (String[]) r3.toArray(new String[r3.size()]);
    L8:
        return new BestMatchSpec(r5, r4.getBooleanParameter("http.protocol.single-cookie-header", false));
    L6:
        r5 = null;
        goto L8
    L10:
        return new BestMatchSpec();
    }
}

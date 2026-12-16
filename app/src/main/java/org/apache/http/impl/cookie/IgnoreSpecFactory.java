package org.apache.http.impl.cookie;

import org.apache.http.annotation.Immutable;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecFactory;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class IgnoreSpecFactory implements CookieSpecFactory {
    public IgnoreSpecFactory() {
    }

    @Override // org.apache.http.cookie.CookieSpecFactory
    public CookieSpec newInstance(HttpParams r3) {
        return new IgnoreSpec();
    }
}

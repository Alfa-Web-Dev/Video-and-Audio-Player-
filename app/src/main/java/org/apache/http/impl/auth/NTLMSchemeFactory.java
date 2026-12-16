package org.apache.http.impl.auth;

import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NTLMSchemeFactory implements AuthSchemeFactory {
    public NTLMSchemeFactory() {
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    public AuthScheme newInstance(HttpParams r3) {
        return new NTLMScheme(new NTLMEngineImpl());
    }
}

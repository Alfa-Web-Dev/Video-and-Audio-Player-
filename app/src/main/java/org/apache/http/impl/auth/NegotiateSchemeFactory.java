package org.apache.http.impl.auth;

import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeFactory;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NegotiateSchemeFactory implements AuthSchemeFactory {
    private final SpnegoTokenGenerator spengoGenerator;
    private final boolean stripPort;

    public NegotiateSchemeFactory(SpnegoTokenGenerator r3, boolean r4) {
        this.spengoGenerator = r3;
        this.stripPort = r4;
    }

    public SpnegoTokenGenerator getSpengoGenerator() {
        return this.spengoGenerator;
    }

    public boolean isStripPort() {
        return this.stripPort;
    }

    @Override // org.apache.http.auth.AuthSchemeFactory
    public AuthScheme newInstance(HttpParams r3) {
        return new NegotiateScheme(this.spengoGenerator, this.stripPort);
    }

    public NegotiateSchemeFactory(SpnegoTokenGenerator r3) {
        this(r3, false);
    }

    public NegotiateSchemeFactory() {
        this(null, false);
    }
}

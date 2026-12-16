package com.google.api.client.http.javanet;

import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultConnectionFactory implements ConnectionFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Proxy f35292a;

    public DefaultConnectionFactory() {
        this(null);
    }

    @Override // com.google.api.client.http.javanet.ConnectionFactory
    public HttpURLConnection a(URL r3) {
        Proxy r4 = this.f35292a;
        if (r4 != null) goto L5;
        URLConnection r5 = r3.openConnection();
    L7:
        return (HttpURLConnection) r5;
    L5:
        r5 = r3.openConnection(r4);
        goto L7
    }

    public DefaultConnectionFactory(Proxy r3) {
        this.f35292a = r3;
    }
}

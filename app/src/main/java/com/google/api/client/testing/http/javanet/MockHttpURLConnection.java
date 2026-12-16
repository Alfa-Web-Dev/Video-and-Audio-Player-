package com.google.api.client.testing.http.javanet;

import com.google.api.client.util.Beta;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockHttpURLConnection extends HttpURLConnection {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f35481f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f35482g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f35484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f35485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InputStream f35486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f35487e;

    static {
        f35481f = new byte[1];
        f35482g = new byte[5];
    }

    @Override // java.net.URLConnection
    public void connect() {
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f35486d;
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String r3) {
        List r4 = (List) this.f35487e.get(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return (String) r4.get(0);
    }

    @Override // java.net.URLConnection
    public Map getHeaderFields() {
        return this.f35487e;
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        if (((HttpURLConnection) this).responseCode >= 400) goto L7;
        return this.f35485c;
    L7:
        throw new IOException();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        OutputStream r3 = this.f35484b;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return super.getOutputStream();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() {
        return ((HttpURLConnection) this).responseCode;
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean r3) {
        this.f35483a = true;
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }
}

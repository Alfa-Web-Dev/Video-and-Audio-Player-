package com.google.api.client.auth.oauth2;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.Clock;
import com.google.api.client.util.Objects;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class Credential implements HttpExecuteInterceptor, HttpRequestInitializer, HttpUnsuccessfulResponseHandler {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Logger f34982m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f34983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AccessMethod f34984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Clock f34985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f34986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f34987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f34988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HttpTransport f34989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HttpExecuteInterceptor f34990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final JsonFactory f34991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f34992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Collection f34993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HttpRequestInitializer f34994l;

    public interface AccessMethod {
        void a(HttpRequest r3, String r4);

        String b(HttpRequest r3);
    }

    public static class Builder {
    }

    static {
        f34982m = Logger.getLogger(Credential.class.getName());
    }

    @Override // com.google.api.client.http.HttpExecuteInterceptor
    public void a(HttpRequest r5) {
        this.f34983a.lock();
        Long r3 = i();     // Catch: Throwable -> L9
        if (this.f34986d == null) goto L11;
        if (r3 != null) goto L7;
    L15:
        this.f34984b.a(r5, this.f34986d);     // Catch: Throwable -> L9
    L13:
        this.f34983a.unlock();
        return;
    L7:
        if (r3.longValue() > 60) goto L15;
    L11:
        n();     // Catch: Throwable -> L9
        if (this.f34986d != null) goto L15;
    L9:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    @Override // com.google.api.client.http.HttpRequestInitializer
    public void b(HttpRequest r3) {
        r3.u(this);
        r3.z(this);
    }

    @Override // com.google.api.client.http.HttpUnsuccessfulResponseHandler
    public boolean c(HttpRequest r5, HttpResponse r6, boolean r7) {
        List r8 = r6.f().i();
        boolean r3 = true;
        if (r8 == null) goto L10;
        Iterator r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L10;
        String r4 = (String) r9.next();
        if (r4.startsWith("Bearer ") == false) goto L6;
        boolean r10 = BearerToken.f34979a.matcher(r4).find();
        boolean r11 = true;
    L11:
        if (r11 == false) goto L13;
    L16:
        if (r10 == true) goto L34;
    L33:
        return false;
    L34:
        this.f34983a.lock();     // Catch: IOException -> L28
    L24:
        th = move-exception;
        this.f34983a.unlock();     // Catch: IOException -> L28
        throw th;     // Catch: IOException -> L28
    L19:
        if (Objects.a(this.f34986d, this.f34984b.b(r5)) == false) goto L26;
        if (n() == true) goto L26;
        r3 = false;
        goto L26
    L26:
        this.f34983a.unlock();     // Catch: IOException -> L28
        return r3;
    L28:
        e = move-exception;
        f34982m.log(Level.SEVERE, "unable to refresh token", e);
        goto L33
    L13:
        if (r6.h() != 401) goto L15;
        r10 = true;
        goto L16
    L15:
        r10 = false;
    L10:
        r10 = false;
        r11 = false;
        goto L11
    }

    protected TokenResponse d() {
        if (this.f34988f != null) goto L7;
        return null;
    L7:
        return new RefreshTokenRequest(this.f34989g, this.f34991i, new GenericUrl(this.f34992j), this.f34988f).j(this.f34990h).n(this.f34994l).b();
    }

    public final String e() {
        this.f34983a.lock();
        String r3 = this.f34986d;     // Catch: Throwable -> L6
        this.f34983a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public final HttpExecuteInterceptor f() {
        return this.f34990h;
    }

    public final Clock g() {
        return this.f34985c;
    }

    public final Long h() {
        this.f34983a.lock();
        Long r3 = this.f34987e;     // Catch: Throwable -> L6
        this.f34983a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public final Long i() {
        this.f34983a.lock();
        Long r3 = this.f34987e;     // Catch: Throwable -> L10
        if (r3 != null) goto L7;
        this.f34983a.unlock();
        return null;
    L7:
        Long r4 = Long.valueOf((r3.longValue() - this.f34985c.currentTimeMillis()) / 1000);     // Catch: Throwable -> L10
        this.f34983a.unlock();
        return r4;
    L10:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public final JsonFactory j() {
        return this.f34991i;
    }

    public final String k() {
        this.f34983a.lock();
        String r3 = this.f34988f;     // Catch: Throwable -> L6
        this.f34983a.unlock();
        return r3;
    L6:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public final String l() {
        return this.f34992j;
    }

    public final HttpTransport m() {
        return this.f34989g;
    }

    public final boolean n() {
        this.f34983a.lock();
        boolean r3 = true;
        TokenResponse r4 = d();     // Catch: Throwable -> L10 TokenResponseException -> L12
        if (r4 == null) goto L32;
        r(r4);     // Catch: Throwable -> L10 TokenResponseException -> L12
        Iterator r5 = this.f34993k.iterator();     // Catch: Throwable -> L10 TokenResponseException -> L12
    L7:
        if (r5.hasNext() == false) goto L14;
        ((CredentialRefreshListener) r5.next()).b(this, r4);     // Catch: Throwable -> L10 TokenResponseException -> L12
    L14:
        this.f34983a.unlock();
        return true;
    L32:
        this.f34983a.unlock();
        return false;
    L12:
        e = move-exception;
        if (400 <= e.d()) goto L19;
    L21:
        r3 = false;
    L23:
        if (e.g() == null) goto L26;
        if (r3 == false) goto L26;
        o(null);     // Catch: Throwable -> L10
        q(null);     // Catch: Throwable -> L10
    L26:
        Iterator r6 = this.f34993k.iterator();     // Catch: Throwable -> L10
    L28:
        if (r6.hasNext() == false) goto L31;
        ((CredentialRefreshListener) r6.next()).a(this, e.g());     // Catch: Throwable -> L10
        goto L28
    L31:
        if (r3 == false) goto L32;
        throw e;     // Catch: Throwable -> L10
    L19:
        if (e.d() >= 500) goto L21;
    L10:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public Credential o(String r3) {
        this.f34983a.lock();
        this.f34986d = r3;     // Catch: Throwable -> L6
        this.f34983a.unlock();
        return this;
    L6:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public Credential p(Long r3) {
        this.f34983a.lock();
        this.f34987e = r3;     // Catch: Throwable -> L6
        this.f34983a.unlock();
        return this;
    L6:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    }

    public Credential q(Long r7) {
        if (r7 != null) goto L4;
        Long r8 = null;
    L6:
        return p(r8);
    L4:
        r8 = Long.valueOf(this.f34985c.currentTimeMillis() + (r7.longValue() * 1000));
        goto L6
    }

    public Credential r(TokenResponse r3) {
        o(r3.c());
        if (r3.f() == null) goto L5;
        s(r3.f());
    L5:
        q(r3.e());
        return this;
    }

    public Credential s(String r3) {
        this.f34983a.lock();
        if (r3 != null) goto L22;
    L17:
        this.f34988f = r3;     // Catch: Throwable -> L13
        this.f34983a.unlock();
        return this;
    L13:
        th = move-exception;
        this.f34983a.unlock();
        throw th;
    L22:
        if (this.f34991i != null) goto L7;
    L15:
        boolean r4 = false;
    L16:
        Preconditions.b(r4, "Please use the Builder and call setJsonFactory, setTransport, setClientAuthentication and setTokenServerUrl/setTokenServerEncodedUrl");     // Catch: Throwable -> L13
        goto L17
    L7:
        if (this.f34989g == null) goto L15;
        if (this.f34990h == null) goto L15;
        if (this.f34992j == null) goto L15;
        r4 = true;
        goto L16
    }
}

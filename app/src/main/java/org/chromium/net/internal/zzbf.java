package org.chromium.net.internal;

import android.net.TrafficStats;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class zzbf extends HttpURLConnection {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f98602q = "zzbf";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronetEngine f98603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzbk f98604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UrlRequest f98605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f98606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f98607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f98608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f98609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f98610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final zzbh f98611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private zzbi f98612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private UrlResponseInfo f98613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private IOException f98614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f98615m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f98616n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f98617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Map f98618p;

    static {
    }

    public zzbf(URL r3, CronetEngine r4) {
        super(r3);
        zzd.b("CronetHttpURLConnection#CronetHttpURLConnection");
        this.f98603a = r4;     // Catch: Throwable -> L6
        this.f98604b = new zzbk();     // Catch: Throwable -> L6
        this.f98611i = new zzbh(this);     // Catch: Throwable -> L6
        this.f98606d = new ArrayList();     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    static /* synthetic */ URL a(zzbf r3) {
        return ((HttpURLConnection) r3).url;
    }

    static /* synthetic */ URL b(zzbf r3, URL r4) {
        ((HttpURLConnection) r3).url = r4;
        return r4;
    }

    static /* bridge */ /* synthetic */ UrlRequest c(zzbf r3) {
        return r3.f98605c;
    }

    static /* bridge */ /* synthetic */ zzbh d(zzbf r3) {
        return r3.f98611i;
    }

    static /* bridge */ /* synthetic */ zzbi e(zzbf r3) {
        return r3.f98612j;
    }

    static /* bridge */ /* synthetic */ zzbk f(zzbf r3) {
        return r3.f98604b;
    }

    static /* bridge */ /* synthetic */ void g(zzbf r3, IOException r4) {
        r3.f98614l = r4;
    }

    static /* bridge */ /* synthetic */ void h(zzbf r3, boolean r4) {
        r3.f98616n = true;
    }

    static /* bridge */ /* synthetic */ void i(zzbf r3, boolean r4) {
        r3.f98615m = true;
    }

    static /* bridge */ /* synthetic */ void j(zzbf r3, UrlResponseInfo r4) {
        r3.f98613k = r4;
    }

    static /* synthetic */ boolean l(zzbf r3) {
        return ((HttpURLConnection) r3).instanceFollowRedirects;
    }

    static /* synthetic */ boolean m(zzbf r3) {
        return ((HttpURLConnection) r3).instanceFollowRedirects;
    }

    private final int n(String r4) {
        int r3 = 0;
    L3:
        List r5 = this.f98606d;
        if (r3 >= r5.size()) goto L9;
        if (((String) ((Pair) r5.get(r3)).first).equalsIgnoreCase(r4) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return r3;
    L9:
        return -1;
    }

    private final List o() {
        List r3 = this.f98617o;
        if (r3 == null) goto L5;
        return r3;
    L5:
        this.f98617o = new ArrayList();
        Iterator<Map.Entry<String, String>> r4 = this.f98613k.getAllHeadersAsList().iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        Map.Entry<String, String> r5 = r4.next();
        if (r5.getKey().equalsIgnoreCase("Content-Encoding") == true) goto L7;
        this.f98617o.add(new AbstractMap.SimpleImmutableEntry(r5));
        goto L7
    L11:
        List r6 = Collections.unmodifiableList(this.f98617o);
        this.f98617o = r6;
        return r6;
    }

    private final Map.Entry p(int r3) {
        r();     // Catch: IOException -> L10
        List r4 = o();
        if (r3 < r4.size()) goto L7;
        return null;
    L7:
        return (Map.Entry) r4.get(r3);
    L13:
        return null;
    }

    private final Map q() {
        Map r3 = this.f98618p;
        if (r3 == null) goto L5;
        return r3;
    L5:
        TreeMap r4 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator r5 = o().iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        Map.Entry r6 = (Map.Entry) r5.next();
        ArrayList r7 = new ArrayList();
        if (r4.containsKey(r6.getKey()) == false) goto L11;
        r7.addAll((Collection) r4.get(r6.getKey()));
    L11:
        r7.add((String) r6.getValue());
        r4.put((String) r6.getKey(), Collections.unmodifiableList(r7));
        goto L7
    L12:
        Map r8 = Collections.unmodifiableMap(r4);
        this.f98618p = r8;
        return r8;
    }

    private final void r() {
        zzd.b("CronetHttpURLConnection#getResponse");
        zzbi r3 = this.f98612j;     // Catch: Throwable -> L6
        if (r3 == null) goto L9;
        r3.h();     // Catch: Throwable -> L6
        this.f98612j.close();     // Catch: Throwable -> L6
    L9:
        if (this.f98616n == true) goto L12;
        t();     // Catch: Throwable -> L6
        this.f98604b.a(0);     // Catch: Throwable -> L6
    L12:
        if (this.f98616n == false) goto L23;
        IOException r4 = this.f98614l;     // Catch: Throwable -> L6
        if (r4 == null) goto L16;
        throw r4;     // Catch: Throwable -> L6
    L16:
        if (this.f98613k == null) goto L20;
        Trace.endSection();
        return;
    L20:
        throw new NullPointerException("Response info is null when there is no exception.");     // Catch: Throwable -> L6
    L23:
        throw new IllegalStateException("No response.");     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L26
    L28:
        throw th;
    L26:
        th = move-exception;
        th.addSuppressed(th);
        goto L28
    }

    private final void s(String r3, String r4, boolean r5) {
        if (((HttpURLConnection) this).connected == true) goto L13;
        int r6 = n(r3);
        if (r6 < 0) goto L10;
        if (r5 == false) goto L9;
        this.f98606d.remove(r6);
        goto L10
    L9:
        throw new UnsupportedOperationException("Cannot add multiple headers of the same key, " + r3 + ". crbug.com/432719.");
    L10:
        this.f98606d.add(Pair.create(r3, r4));
        return;
    L13:
        throw new IllegalStateException("Cannot modify request property after connection is made.");
    }

    private final void t() {
        if (((HttpURLConnection) this).connected == true) goto L73;
        zzbi r3 = this.f98612j;
        if (r3 != null) goto L8;
    L11:
        zzd.b("CronetHttpURLConnection#startRequest");
        CronetEngine r4 = this.f98603a;     // Catch: Throwable -> L17
        String r5 = getURL().toString();     // Catch: Throwable -> L17
        zzbe r6 = new zzbe(this);     // Catch: Throwable -> L17
        zzbk r7 = this.f98604b;     // Catch: Throwable -> L17
        ExperimentalUrlRequest.Builder r8 = (ExperimentalUrlRequest.Builder) r4.newUrlRequestBuilder(r5, r6, r7);     // Catch: Throwable -> L17
        if (((HttpURLConnection) this).doOutput == true) goto L15;
    L33:
        Iterator r9 = this.f98606d.iterator();     // Catch: Throwable -> L17
    L35:
        if (r9.hasNext() == false) goto L38;
        Pair r10 = (Pair) r9.next();     // Catch: Throwable -> L17
        r8.addHeader((String) r10.first, (String) r10.second);     // Catch: Throwable -> L17
        goto L35
    L38:
        if (getUseCaches() == true) goto L40;
        r8.disableCache();     // Catch: Throwable -> L17
    L40:
        r8.setHttpMethod(((HttpURLConnection) this).method);     // Catch: Throwable -> L17
        if (this.f98607e == true) goto L48;
        int r11 = TrafficStats.getThreadStatsTag();     // Catch: Throwable -> L17
        if (r11 == (-1)) goto L47;
        this.f98608f = r11;     // Catch: Throwable -> L17
        this.f98607e = true;     // Catch: Throwable -> L17
    L47:
        if (this.f98607e == true) goto L48;
    L50:
        if (this.f98609g == false) goto L53;
    L59:
        r8.setTrafficStatsUid(this.f98610h);     // Catch: Throwable -> L17
    L60:
        ExperimentalUrlRequest r12 = r8.build();     // Catch: Throwable -> L17
        this.f98605c = r12;     // Catch: Throwable -> L17
        r12.start();     // Catch: Throwable -> L17
        ((HttpURLConnection) this).connected = true;     // Catch: Throwable -> L17
        Trace.endSection();
        return;
    L53:
        if (Build.VERSION.SDK_INT < 28) goto L60;
        int r13 = a.a();     // Catch: Throwable -> L17
        if (r13 == (-1)) goto L58;
        this.f98610h = r13;     // Catch: Throwable -> L17
        this.f98609g = true;     // Catch: Throwable -> L17
    L58:
        if (this.f98609g == false) goto L60;
    L48:
        r8.setTrafficStatsTag(this.f98608f);     // Catch: Throwable -> L17
        goto L50
    L15:
        if (((HttpURLConnection) this).method.equals("GET") == false) goto L19;
        ((HttpURLConnection) this).method = "POST";     // Catch: Throwable -> L17
    L19:
        zzbi r14 = this.f98612j;     // Catch: Throwable -> L17
        if (r14 == null) goto L28;
        r8.setUploadDataProvider(r14.d(), r7);     // Catch: Throwable -> L17
        if (getRequestProperty("Content-Length") != null) goto L31;
        if (u() == true) goto L31;
        s("Content-Length", Long.toString(this.f98612j.d().getLength()), false);     // Catch: Throwable -> L17
    L31:
        if (getRequestProperty("Content-Type") != null) goto L33;
        s("Content-Type", "application/x-www-form-urlencoded", false);     // Catch: Throwable -> L17
        goto L33
    L28:
        if (getRequestProperty("Content-Length") != null) goto L31;
        s("Content-Length", "0", false);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L65
    L67:
        throw th;
    L65:
        th = move-exception;
        th.addSuppressed(th);
        goto L67
    L8:
        if (r3.k() == true) goto L11;
        return;
    }

    private final boolean u() {
        if (((HttpURLConnection) this).chunkLength <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String r3, String r4) {
        s(r3, r4, false);
    }

    @Override // java.net.URLConnection
    public final void connect() {
        getOutputStream();
        t();
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        if (((HttpURLConnection) this).connected == false) goto L6;
        this.f98605c.cancel();
        return;
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        r();     // Catch: IOException -> L9
        if (this.f98613k.getHttpStatusCode() >= 400) goto L6;
        return null;
    L6:
        return this.f98611i;
    L12:
        return null;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int r3) {
        Map.Entry r4 = p(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return (String) r4.getValue();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int r3) {
        Map.Entry r4 = p(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return (String) r4.getKey();
    }

    @Override // java.net.URLConnection
    public final Map getHeaderFields() {
        r();     // Catch: IOException -> L5
        return q();
    L6:
        return Collections.EMPTY_MAP;
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() {
        r();
        if (((HttpURLConnection) this).instanceFollowRedirects == true) goto L10;
        if (this.f98615m == false) goto L10;
        throw new IOException("Cannot read response body of a redirect.");
    L10:
        if (this.f98613k.getHttpStatusCode() >= 400) goto L14;
        return this.f98611i;
    L14:
        throw new FileNotFoundException(((HttpURLConnection) this).url.toString());
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() {
        if (this.f98612j != null) goto L27;
        if (((HttpURLConnection) this).doOutput == false) goto L27;
        if (((HttpURLConnection) this).connected == true) goto L25;
        if (u() == false) goto L11;
        this.f98612j = new zzba(this, ((HttpURLConnection) this).chunkLength, this.f98604b);
        t();
        goto L27
    L11:
        long r3 = ((HttpURLConnection) this).fixedContentLength;
        long r4 = ((HttpURLConnection) this).fixedContentLengthLong;
        if (r4 == (-1)) goto L15;
        r3 = r4;
    L15:
        if (r3 == (-1)) goto L17;
        this.f98612j = new zzbd(this, r3, this.f98604b);
        t();
        goto L27
    L17:
        String r5 = f98602q;
        if (Log.isLoggable(r5, 3) == false) goto L20;
        org.chromium.base.zzn.a(r5, "Outputstream is being buffered in memory.", new Object[0]);
    L20:
        String r6 = getRequestProperty("Content-Length");
        if (r6 != null) goto L23;
        this.f98612j = new zzax(this);
        goto L27
    L23:
        this.f98612j = new zzax(this, Long.parseLong(r6));
        goto L27
    L25:
        throw new ProtocolException("Cannot write to OutputStream after receiving response.");
    L27:
        return this.f98612j;
    }

    @Override // java.net.URLConnection
    public final Map getRequestProperties() {
        if (((HttpURLConnection) this).connected == true) goto L15;
        TreeMap r3 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator r4 = this.f98606d.iterator();
    L6:
        if (r4.hasNext() == false) goto L13;
        Pair r5 = (Pair) r4.next();
        if (r3.containsKey(r5.first) == true) goto L11;
        ArrayList r6 = new ArrayList();
        r6.add((String) r5.second);
        r3.put((String) r5.first, Collections.unmodifiableList(r6));
        goto L6
    L11:
        throw new IllegalStateException("Should not have multiple values.");
    L13:
        return Collections.unmodifiableMap(r3);
    L15:
        throw new IllegalStateException("Cannot access request headers after connection is set.");
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String r3) {
        int r4 = n(r3);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        return (String) ((Pair) this.f98606d.get(r4)).second;
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() {
        r();
        return this.f98613k.getHttpStatusCode();
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() {
        r();
        return this.f98613k.getHttpStatusText();
    }

    final void k(ByteBuffer r3) {
        zzd.b("CronetHttpURLConnection#getMoreData");
        this.f98605c.read(r3);     // Catch: Throwable -> L6
        this.f98604b.a(getReadTimeout());     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int r3) {
        org.chromium.base.zzn.a(f98602q, "setConnectTimeout is not supported by CronetHttpURLConnection", new Object[0]);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String r3, String r4) {
        s(r3, r4, true);
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return false;
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String r3) {
        r();     // Catch: IOException -> L10
        Map r4 = q();
        if (r4.containsKey(r3) == false) goto L8;
        List r5 = (List) r4.get(r3);
        return (String) r5.get(r5.size() - 1);
    L8:
        return null;
    L13:
        return null;
    }
}

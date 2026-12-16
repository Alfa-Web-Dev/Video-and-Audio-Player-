package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class HttpUrlFetcher implements DataFetcher<InputStream> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HttpUrlConnectionFactory f24588g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GlideUrl f24589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpUrlConnectionFactory f24591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HttpURLConnection f24592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f24593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f24594f;

    private static class DefaultHttpUrlConnectionFactory implements HttpUrlConnectionFactory {
        DefaultHttpUrlConnectionFactory() {
        }

        @Override // com.bumptech.glide.load.data.HttpUrlFetcher.HttpUrlConnectionFactory
        public HttpURLConnection a(URL r3) {
            return (HttpURLConnection) r3.openConnection();
        }
    }

    interface HttpUrlConnectionFactory {
        HttpURLConnection a(URL r3);
    }

    static {
        f24588g = new DefaultHttpUrlConnectionFactory();
    }

    public HttpUrlFetcher(GlideUrl r3, int r4) {
        this(r3, r4, f24588g);
    }

    private HttpURLConnection d(URL r4, Map r5) {
        HttpURLConnection r6 = this.f24591c.a(r4);     // Catch: IOException -> L10
        Iterator r7 = r5.entrySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        Map.Entry r3 = (Map.Entry) r7.next();
        r6.addRequestProperty((String) r3.getKey(), (String) r3.getValue());
        goto L6
    L8:
        r6.setConnectTimeout(this.f24590b);
        r6.setReadTimeout(this.f24590b);
        r6.setUseCaches(false);
        r6.setDoInput(true);
        r6.setInstanceFollowRedirects(false);
        return r6;
    L10:
        e = move-exception;
        throw new HttpException("URL.openConnection threw", 0, e);
    }

    private static int e(HttpURLConnection r3) {
        return r3.getResponseCode();
    L4:
        e = move-exception;
        if (Log.isLoggable("HttpUrlFetcher", 3) == false) goto L12;
        Log.d("HttpUrlFetcher", "Failed to get a response code", e);
        return -1;
    L12:
        return -1;
    }

    private InputStream f(HttpURLConnection r5) {
    L6:
        e = move-exception;
        throw new HttpException("Failed to obtain InputStream", e(r5), e);
    L4:
        if (TextUtils.isEmpty(r5.getContentEncoding()) == false) goto L9;
        this.f24593e = ContentLengthInputStream.b(r5.getInputStream(), r5.getContentLength());     // Catch: IOException -> L6
    L13:
        return this.f24593e;
    L9:
        if (Log.isLoggable("HttpUrlFetcher", 3) == false) goto L11;
        Log.d("HttpUrlFetcher", "Got non empty content encoding: " + r5.getContentEncoding());     // Catch: IOException -> L6
    L11:
        this.f24593e = r5.getInputStream();     // Catch: IOException -> L6
        goto L13
    }

    private static boolean g(int r3) {
        if ((r3 / 100) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean h(int r3) {
        if ((r3 / 100) != 3) goto L6;
        return true;
    L6:
        return false;
    }

    private InputStream i(URL r3, int r4, URL r5, Map r6) {
        if (r4 >= 5) goto L44;
        if (r5 != null) goto L50;
    L10:
        HttpURLConnection r7 = d(r3, r6);
        this.f24592d = r7;
        r7.connect();     // Catch: IOException -> L40
        this.f24593e = this.f24592d.getInputStream();     // Catch: IOException -> L40
        if (this.f24594f == false) goto L16;
        return null;
    L16:
        int r8 = e(this.f24592d);
        if (g(r8) == false) goto L21;
        return f(this.f24592d);
    L21:
        if (h(r8) == false) goto L32;
        String r9 = this.f24592d.getHeaderField("Location");
        if (TextUtils.isEmpty(r9) == true) goto L31;
        URL r10 = new URL(r3, r9);     // Catch: MalformedURLException -> L27
        b();
        return i(r10, r4 + 1, r3, r6);
    L27:
        e = move-exception;
        throw new HttpException("Bad redirect url: " + r9, r8, e);
    L31:
        throw new HttpException("Received empty or null redirect url", r8);
    L32:
        if (r8 == (-1)) goto L34;
    L37:
        e = move-exception;
        throw new HttpException("Failed to get a response message", r8, e);
    L36:
        throw new HttpException(this.f24592d.getResponseMessage(), r8);     // Catch: IOException -> L37
    L34:
        throw new HttpException(r8);
    L40:
        e = move-exception;
        throw new HttpException("Failed to connect or obtain data", e(this.f24592d), e);
    L50:
        if (r3.toURI().equals(r5.toURI()) == false) goto L10;
        throw new HttpException("In re-direct loop", -1);     // Catch: URISyntaxException -> L45
    L44:
        throw new HttpException("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        InputStream r3 = this.f24593e;
        if (r3 != null) goto L11;
    L5:
        HttpURLConnection r4 = this.f24592d;
        if (r4 == null) goto L8;
        r4.disconnect();
    L8:
        this.f24592d = null;
        return;
    L11:
        r3.close();     // Catch: IOException -> L10
        goto L5
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void c(Priority r9, DataFetcher.DataCallback r10) {
        long r3 = LogTime.b();
        r10.d(i(this.f24589a.h(), 0, null, this.f24589a.e()));     // Catch: Throwable -> L8 IOException -> L10
    L5:
        if (Log.isLoggable("HttpUrlFetcher", 2) == false) goto L26;
        Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.a(r3));
        return;
    L26:
        return;
    L8:
        th = move-exception;
        if (Log.isLoggable("HttpUrlFetcher", 2) == false) goto L23;
        Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.a(r3));
    L23:
        throw th;
    L10:
        e = move-exception;
        if (Log.isLoggable("HttpUrlFetcher", 3) == false) goto L15;
        Log.d("HttpUrlFetcher", "Failed to load data for url", e);     // Catch: Throwable -> L8
    L15:
        r10.e(e);     // Catch: Throwable -> L8
        if (Log.isLoggable("HttpUrlFetcher", 2) == false) goto L27;
        Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + LogTime.a(r3));
        return;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
        this.f24594f = true;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public DataSource getDataSource() {
        return DataSource.f24536b;
    }

    HttpUrlFetcher(GlideUrl r3, int r4, HttpUrlConnectionFactory r5) {
        this.f24589a = r3;
        this.f24590b = r4;
        this.f24591c = r5;
    }
}

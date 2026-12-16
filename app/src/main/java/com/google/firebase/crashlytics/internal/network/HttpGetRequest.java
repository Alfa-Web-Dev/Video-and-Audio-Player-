package com.google.firebase.crashlytics.internal.network;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class HttpGetRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f42706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f42707c;

    public HttpGetRequest(String r3, Map r4) {
        this.f42705a = r3;
        this.f42706b = r4;
        this.f42707c = new HashMap();
    }

    private String a(Map r7) {
        StringBuilder r3 = new StringBuilder();
        Iterator r8 = r7.entrySet().iterator();
        Map.Entry r4 = (Map.Entry) r8.next();
        r3.append((String) r4.getKey());
        r3.append("=");
        if (r4.getValue() == null) goto L5;
        String r5 = URLEncoder.encode((String) r4.getValue(), "UTF-8");
    L6:
        r3.append(r5);
    L8:
        if (r8.hasNext() == false) goto L15;
        Map.Entry r6 = (Map.Entry) r8.next();
        r3.append("&");
        r3.append((String) r6.getKey());
        r3.append("=");
        if (r6.getValue() == null) goto L12;
        String r9 = URLEncoder.encode((String) r6.getValue(), "UTF-8");
    L13:
        r3.append(r9);
        goto L8
    L12:
        r9 = "";
        goto L13
    L15:
        return r3.toString();
    L5:
        r5 = "";
        goto L6
    }

    private String b(String r3, Map r4) {
        String r5 = a(r4);
        if (r5.isEmpty() == false) goto L6;
        return r3;
    L6:
        if (r3.contains("?") == false) goto L13;
        if (r3.endsWith("&") == true) goto L11;
        r5 = "&" + r5;
    L11:
        return r3 + r5;
    L13:
        return r3 + "?" + r5;
    }

    private String e(InputStream r5) {
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r5, "UTF-8"));
        char[] r6 = new char[8192];
        StringBuilder r4 = new StringBuilder();
    L3:
        int r7 = r3.read(r6);
        if (r7 == (-1)) goto L7;
        r4.append(r6, 0, r7);
        goto L3
    L7:
        return r4.toString();
    }

    public HttpResponse c() {
        CrashlyticsWorkers.d();
        InputStream r3 = null;
        String r4 = null;
        r3 = null;
        String r5 = b(this.f42705a, this.f42706b);     // Catch: Throwable -> L21
        Logger.f().i("GET Request URL: " + r5);     // Catch: Throwable -> L21
        HttpsURLConnection r6 = (HttpsURLConnection) new URL(r5).openConnection();     // Catch: Throwable -> L21
        r6.setReadTimeout(10000);     // Catch: Throwable -> L9
        r6.setConnectTimeout(10000);     // Catch: Throwable -> L9
        r6.setRequestMethod("GET");     // Catch: Throwable -> L9
        Iterator r7 = this.f42707c.entrySet().iterator();     // Catch: Throwable -> L9
    L7:
        if (r7.hasNext() == false) goto L11;
        Map.Entry r8 = (Map.Entry) r7.next();     // Catch: Throwable -> L9
        r6.addRequestProperty((String) r8.getKey(), (String) r8.getValue());     // Catch: Throwable -> L9
        goto L7
    L11:
        r6.connect();     // Catch: Throwable -> L9
        int r9 = r6.getResponseCode();     // Catch: Throwable -> L9
        InputStream r10 = r6.getInputStream();     // Catch: Throwable -> L9
        if (r10 != null) goto L30;
    L17:
        if (r10 == null) goto L19;
        r10.close();
    L19:
        r6.disconnect();
        return new HttpResponse(r9, r4);
    L30:
        r4 = e(r10);     // Catch: Throwable -> L15
    L15:
        th = th;
        r3 = r10;
    L23:
        if (r3 == null) goto L25;
        r3.close();
    L25:
        if (r6 == null) goto L27;
        r6.disconnect();
    L27:
        throw th;
    L9:
        th = th;
    L21:
        th = th;
        r6 = null;
        goto L23
    }

    public HttpGetRequest d(String r3, String r4) {
        this.f42707c.put(r3, r4);
        return this;
    }
}

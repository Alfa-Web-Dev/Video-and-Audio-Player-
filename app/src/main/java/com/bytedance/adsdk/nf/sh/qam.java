package com.bytedance.adsdk.nf.sh;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements sh {
    private final HttpURLConnection qam;

    public qam(HttpURLConnection r3) {
        this.qam = r3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.qam.disconnect();
    }

    @Override // com.bytedance.adsdk.nf.sh.sh
    public String lej() {
        return this.qam.getContentType();
    }

    @Override // com.bytedance.adsdk.nf.sh.sh
    public InputStream nf() throws IOException {
        return this.qam.getInputStream();
    }

    @Override // com.bytedance.adsdk.nf.sh.sh
    public boolean qam() {
        if ((this.qam.getResponseCode() / 100) != 2) goto L11;
        return true;
    L11:
        return false;
    L12:
        return false;
    }

    @Override // com.bytedance.adsdk.nf.sh.sh
    public String sh() {
    L8:
        e = move-exception;
        return e.getMessage();
    L3:
        if (qam() == false) goto L6;
        return null;
    L6:
        return "Unable to fetch " + this.qam.getURL() + ". Failed with " + this.qam.getResponseCode() + "\n" + qam(this.qam);
    }

    private String qam(HttpURLConnection r3) throws IOException {
        BufferedReader r4 = new BufferedReader(new InputStreamReader(r3.getErrorStream()));
        StringBuilder r5 = new StringBuilder();
    L18:
        String r6 = r4.readLine();     // Catch: Throwable -> L7
        if (r6 == null) goto L20;
        r5.append(r6);     // Catch: Throwable -> L7
        r5.append('\n');     // Catch: Throwable -> L7
        goto L18
    L20:
        r4.close();     // Catch: Exception -> L14
    L11:
        return r5.toString();
    L7:
        th = move-exception;
        r4.close();     // Catch: Exception -> L15
    L13:
        throw th;
    }
}

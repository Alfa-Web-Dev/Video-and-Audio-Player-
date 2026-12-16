package com.airbnb.lottie.network;

import androidx.annotation.RestrictTo;
import com.airbnb.lottie.utils.Logger;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DefaultLottieFetchResult implements LottieFetchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f23081a;

    public DefaultLottieFetchResult(HttpURLConnection r3) {
        this.f23081a = r3;
    }

    private String a(HttpURLConnection r3) {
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

    @Override // com.airbnb.lottie.network.LottieFetchResult
    public String P() {
    L8:
        e = move-exception;
        Logger.d("get error failed ", e);
        return e.getMessage();
    L3:
        if (v0() == false) goto L6;
        return null;
    L6:
        return "Unable to fetch " + this.f23081a.getURL() + ". Failed with " + this.f23081a.getResponseCode() + "\n" + a(this.f23081a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f23081a.disconnect();
    }

    @Override // com.airbnb.lottie.network.LottieFetchResult
    public String n0() {
        return this.f23081a.getContentType();
    }

    @Override // com.airbnb.lottie.network.LottieFetchResult
    public InputStream q0() {
        return this.f23081a.getInputStream();
    }

    @Override // com.airbnb.lottie.network.LottieFetchResult
    public boolean v0() {
        if ((this.f23081a.getResponseCode() / 100) != 2) goto L11;
        return true;
    L11:
        return false;
    L12:
        return false;
    }
}

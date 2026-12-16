package com.bytedance.sdk.component.wc.qam;

import android.util.Log;
import com.bytedance.sdk.component.utils.nih;
import com.bytedance.sdk.component.wc.jdl;
import com.bytedance.sdk.component.wc.wc;
import com.facebook.GraphResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements com.bytedance.sdk.component.wc.sh<lej> {
    public qam() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    public lej<byte[]> nf(jdl r13) {
        InputStream r4 = null;
        Map<String, String> r5 = null;
        r5 = null;
        int r6 = 0;
        HttpURLConnection r7 = (HttpURLConnection) new URL(r13.qam()).openConnection();     // Catch: Throwable -> L33 IOException -> L35 MalformedURLException -> L37
        r7.setRequestMethod("GET");     // Catch: Throwable -> L33 IOException -> L35 MalformedURLException -> L37
        r7.setConnectTimeout(5000);     // Catch: Throwable -> L33 IOException -> L35 MalformedURLException -> L37
        r7.setReadTimeout(5000);     // Catch: Throwable -> L33 IOException -> L35 MalformedURLException -> L37
        r7.connect();     // Catch: Throwable -> L33 IOException -> L35 MalformedURLException -> L37
        InputStream r8 = r7.getInputStream();     // Catch: Throwable -> L33 IOException -> L35 MalformedURLException -> L37
    L54:
        byte[] r9 = new byte[1024];     // Catch: Throwable -> L25 IOException -> L27 MalformedURLException -> L30
        ?? r10 = new ByteArrayOutputStream();     // Catch: Throwable -> L25 IOException -> L27 MalformedURLException -> L30
    L50:
        int r11 = r8.read(r9);     // Catch: Throwable -> L9 IOException -> L11 MalformedURLException -> L13
        if (r11 == (-1)) goto L15;
        r10.write(r9, 0, r11);     // Catch: Throwable -> L9 IOException -> L11 MalformedURLException -> L13
        goto L50
    L15:
        r6 = 200;
        byte[] r12 = r10.toByteArray();     // Catch: Throwable -> L9 IOException -> L11 MalformedURLException -> L13
    L52:
    L22:
        e = e;
    L43:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoCWBF6w=", "f+srlBawfe+UXsd+gBilJk8=", "WO8hmQ==", 69);     // Catch: Throwable -> L9
        Log.w("InternalHttpClient", "MalformedURLException:" + e.getMessage());     // Catch: Throwable -> L9
        String r14 = e.getMessage();     // Catch: Throwable -> L9
        ?? r15 = r10;
    L41:
        nih.qam(r8);
        nih.qam(r15);
    L46:
        return new lej(r6, r12, r14, r5);
    L20:
        e = e;
    L40:
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoCWBF6w=", "f+srlBawfe+UXsd+gBilJk8=", "WO8hmQ==", 74);     // Catch: Throwable -> L9
        Log.w("InternalHttpClient", "IOException:" + e.getMessage());     // Catch: Throwable -> L9
        r14 = e.getMessage();     // Catch: Throwable -> L9
        r15 = r10;
        goto L41
    L17:
        if (r13.nf() == false) goto L24;
        r5 = qam(r7);     // Catch: Throwable -> L9 IOException -> L20 MalformedURLException -> L22
    L24:
        nih.qam(r8);
        nih.qam(r10);
        r14 = GraphResponse.SUCCESS_KEY;
    L13:
        e = e;
        r12 = null;
    L11:
        e = e;
        r12 = null;
        goto L40
    L30:
        e = e;
        r12 = null;
    L32:
        r10 = r12;
    L27:
        e = e;
        r12 = null;
    L29:
        r10 = r12;
    L25:
        th = th;
    L10:
        r4 = r8;
    L47:
        nih.qam(r4);
        nih.qam(0);
        throw th;
    L9:
        th = th;
    L37:
        e = e;
        r8 = null;
        r12 = null;
    L35:
        e = e;
        r8 = null;
        r12 = null;
    L33:
        th = th;
        goto L47
    }

    @Override // com.bytedance.sdk.component.wc.sh
    public /* synthetic */ wc qam(jdl r3) {
        return nf(r3);
    }

    private Map<String, String> qam(HttpURLConnection r6) {
        HashMap r3 = new HashMap();
        Map<String, List<String>> r7 = r6.getHeaderFields();
        Iterator<String> r4 = r7.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        String r5 = r4.next();
        List<String> r8 = r7.get(r5);
        if (r8 == null) goto L4;
        if (r8.size() <= 0) goto L4;
        r3.put(r5, r8.get(0));
        goto L4
    L10:
        return r3;
    }
}

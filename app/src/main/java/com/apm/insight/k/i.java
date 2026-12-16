package com.apm.insight.k;

import com.apm.insight.CustomRequestHeader;
import com.apm.insight.MonitorCrash;
import com.loopj.android.http.AsyncHttpClient;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpURLConnection f24131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f24134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f24135f;

    public i(String r4, String r5, boolean r6) throws IOException {
        this.f24132c = r5;
        this.f24133d = r6;
        String r7 = "AAA" + System.currentTimeMillis() + "AAA";
        this.f24130a = r7;
        HttpURLConnection r8 = (HttpURLConnection) new URL(r4).openConnection();
        this.f24131b = r8;
        r8.setUseCaches(false);
        this.f24131b.setDoOutput(true);
        this.f24131b.setDoInput(true);
        this.f24131b.setRequestMethod("POST");
        CustomRequestHeader r9 = MonitorCrash.mCustomRequestHeader;
        if (r9 == null) goto L5;
        r9.addRequestHeader(this.f24131b);
    L5:
        this.f24131b.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + r7);
        if (r6 == false) goto L9;
        this.f24131b.setRequestProperty("Content-Encoding", AsyncHttpClient.ENCODING_GZIP);
        this.f24135f = new k(this.f24131b.getOutputStream());
        return;
    L9:
        this.f24134e = new f(this.f24131b.getOutputStream());
    }

    public final void a(String r3, String r4) {
        b(r3, r4);
    }

    public final void b(String r3, String r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append("--");
        r5.append(this.f24130a);
        r5.append("\r\nContent-Disposition: form-data; name=\"");
        r5.append(r3);
        r5.append("\"\r\nContent-Type: text/plain; charset=");
        r5.append(this.f24132c);
        r5.append("\r\n\r\n");
        if (this.f24133d == false) goto L6;
        this.f24135f.write(r5.toString().getBytes());     // Catch: IOException -> L14
    L16:
        goto L7
    L6:
        this.f24134e.write(r5.toString().getBytes());     // Catch: IOException -> L14
    L7:
        byte[] r6 = r4.getBytes();
        if (this.f24133d == false) goto L12;
        this.f24135f.write(r6);     // Catch: IOException -> L15
        this.f24135f.write("\r\n".getBytes());     // Catch: IOException -> L15
    L19:
        return;
    L12:
        this.f24134e.write(r6);     // Catch: IOException -> L15
        this.f24134e.write("\r\n".getBytes());     // Catch: IOException -> L15
    }

    public final void a(String r3, File... r4) throws IOException {
        StringBuilder r5 = new StringBuilder();
        r5.append("--");
        r5.append(this.f24130a);
        r5.append("\r\nContent-Disposition: form-data; name=\"");
        r5.append(r3);
        r5.append("\"; filename=\"");
        r5.append(r3);
        r5.append("\"\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f24133d == false) goto L5;
        this.f24135f.write(r5.toString().getBytes());
    L7:
        if (this.f24133d == false) goto L9;
        com.apm.insight.l.f.a(this.f24135f, r4);
    L11:
        if (this.f24133d == false) goto L14;
        this.f24135f.write("\r\n".getBytes());
        return;
    L14:
        this.f24134e.write("\r\n".getBytes());
        this.f24134e.flush();
        return;
    L9:
        com.apm.insight.l.f.a(this.f24134e, r4);
        goto L11
    L5:
        this.f24134e.write(r5.toString().getBytes());
        goto L7
    }

    public final void a(String r4, File r5, Map<String, String> r6) throws IOException {
        String r3 = r5.getName();
        StringBuilder r7 = new StringBuilder();
        r7.append("--");
        r7.append(this.f24130a);
        r7.append("\r\nContent-Disposition: form-data; name=\"");
        r7.append(r4);
        r7.append("\"; filename=\"");
        r7.append(r3);
        r7.append("\"");
        Iterator<Map.Entry<String, String>> r8 = r6.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Map.Entry<String, String> r9 = r8.next();
        r7.append("; ");
        r7.append(r9.getKey());
        r7.append("=\"");
        r7.append(r9.getValue());
        r7.append("\"");
        goto L4
    L6:
        r7.append("\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f24133d == false) goto L9;
        this.f24135f.write(r7.toString().getBytes());
    L10:
        FileInputStream r10 = new FileInputStream(r5);
        byte[] r11 = new byte[8192];
    L11:
        int r12 = r10.read(r11);
        if (r12 == (-1)) goto L17;
        if (this.f24133d == true) goto L15;
        this.f24134e.write(r11, 0, r12);
        goto L11
    L15:
        this.f24135f.write(r11, 0, r12);
        goto L11
    L17:
        r10.close();
        if (this.f24133d == false) goto L21;
        this.f24135f.write("\r\n".getBytes());
        return;
    L21:
        this.f24134e.write("\r\n".getBytes());
        this.f24134e.flush();
        return;
    L9:
        this.f24134e.write(r7.toString().getBytes());
        goto L10
    }

    public final String a() throws IOException {
        ArrayList r3 = new ArrayList();
        byte[] r4 = ("\r\n--" + this.f24130a + "--\r\n").getBytes();
        if (this.f24133d == false) goto L5;
        this.f24135f.write(r4);
        this.f24135f.b();
        this.f24135f.a();
    L6:
        int r5 = this.f24131b.getResponseCode();
        if (r5 != 200) goto L19;
        BufferedReader r6 = new BufferedReader(new InputStreamReader(this.f24131b.getInputStream()));
    L9:
        String r7 = r6.readLine();
        if (r7 == null) goto L12;
        r3.add(r7);
        goto L9
    L12:
        r6.close();
        this.f24131b.disconnect();
        StringBuilder r8 = new StringBuilder();
        Iterator r9 = r3.iterator();
    L14:
        if (r9.hasNext() == false) goto L17;
        r8.append((String) r9.next());
        goto L14
    L17:
        return r8.toString();
    L19:
        throw new IOException("Server returned non-OK status: ".concat(String.valueOf(r5)));
    L5:
        this.f24134e.write(r4);
        this.f24134e.flush();
        this.f24134e.a();
        goto L6
    }
}

package com.bytedance.sdk.component.nf.qam.qam.qam;

import com.bytedance.sdk.component.nf.qam.qi;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class xi extends qi {
    InputStream lej;
    InputStream nf;
    HttpURLConnection qam;

    xi(HttpURLConnection r3) throws IOException {
        this.qam = r3;
        InputStream r4 = r3.getInputStream();
        this.lej = r4;
        this.nf = new no(r4, r3);
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.nf.close();     // Catch: Exception -> L4
        this.qam.disconnect();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "WOIihgY=", 63);
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi
    public com.bytedance.sdk.component.nf.qam.xi jdl() {
        if (this.qam.getContentType() != null) goto L5;
        return null;
    L5:
        return com.bytedance.sdk.component.nf.qam.xi.qam(this.qam.getContentType());
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi
    public InputStream lej() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi
    public String nf() {
        BufferedReader r3 = new BufferedReader(new InputStreamReader(this.nf));     // Catch: Exception -> L6
        StringBuffer r4 = new StringBuffer();     // Catch: Exception -> L6
    L3:
        String r5 = r3.readLine();     // Catch: Exception -> L6
        if (r5 == null) goto L8;
        r4.append(r5 + "\n");     // Catch: Exception -> L6
        goto L3
    L8:
        String r6 = r4.toString();     // Catch: Exception -> L6
        close();     // Catch: Exception -> L6
        return r6;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "SPo/nA27", 53);
        return "";
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi
    public long qam() {
        return this.qam.getContentLength();
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "WOEjgQayfeuFRNBJhA==", 35);
        return 0;
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi
    public byte[] sh() {
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X7bArho15RPxROCFLQ=", "des5pwaveciOWdJ/gxW5", "Wfc5kBA=", 86);
        return new byte[0];
    L4:
        if (this.lej == null) goto L6;
        byte[] r3 = new byte[1024];     // Catch: Exception -> L7
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: Exception -> L7
    L10:
        int r5 = this.nf.read(r3);     // Catch: Exception -> L7
        if (r5 == (-1)) goto L14;
        r4.write(r3, 0, r5);     // Catch: Exception -> L7
        goto L10
    L14:
        return r4.toByteArray();
    L6:
        return new byte[0];
    }

    @Override // com.bytedance.sdk.component.nf.qam.qi
    public String wc() {
        return this.qam.getContentEncoding();
    }

    xi(HttpURLConnection r3, InputStream r4) {
        this.qam = r3;
        this.lej = r4;
        this.nf = new no(r4, r3);
    }
}

package com.google.api.client.http;

import com.google.api.client.util.StreamingContent;
import com.loopj.android.http.AsyncHttpClient;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class GZipEncoding implements HttpEncoding {
    public GZipEncoding() {
    }

    @Override // com.google.api.client.http.HttpEncoding
    public void a(StreamingContent r3, final OutputStream r4) {
        GZIPOutputStream r5 = new GZIPOutputStream(new AnonymousClass1(this, r4));
        r3.writeTo(r5);
        r5.close();
    }

    @Override // com.google.api.client.http.HttpEncoding
    public String getName() {
        return AsyncHttpClient.ENCODING_GZIP;
    }
}

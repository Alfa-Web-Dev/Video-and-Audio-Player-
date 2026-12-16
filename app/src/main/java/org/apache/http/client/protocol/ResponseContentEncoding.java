package org.apache.http.client.protocol;

import com.loopj.android.http.AsyncHttpClient;
import java.io.IOException;
import java.util.Locale;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.client.entity.DeflateDecompressingEntity;
import org.apache.http.client.entity.GzipDecompressingEntity;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class ResponseContentEncoding implements HttpResponseInterceptor {
    public ResponseContentEncoding() {
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws HttpException, IOException {
        HttpEntity r5 = r3.getEntity();
        if (r5 == null) goto L24;
        Header r6 = r5.getContentEncoding();
        if (r6 == null) goto L25;
        HeaderElement[] r7 = r6.getElements();
        if (r7.length <= 0) goto L26;
        HeaderElement r8 = r7[0];
        String r9 = r8.getName().toLowerCase(Locale.US);
        if (AsyncHttpClient.ENCODING_GZIP.equals(r9) == false) goto L11;
    L22:
        r3.setEntity(new GzipDecompressingEntity(r3.getEntity()));
        return;
    L11:
        if ("x-gzip".equals(r9) == true) goto L22;
        if ("deflate".equals(r9) == false) goto L18;
        r3.setEntity(new DeflateDecompressingEntity(r3.getEntity()));
        return;
    L18:
        if ("identity".equals(r9) == false) goto L21;
        return;
    L21:
        throw new HttpException("Unsupported Content-Coding: " + r8.getName());
    L26:
        return;
    L25:
        return;
    }
}

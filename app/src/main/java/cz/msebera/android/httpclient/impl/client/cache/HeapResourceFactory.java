package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.cache.InputLimit;
import cz.msebera.android.httpclient.client.cache.Resource;
import cz.msebera.android.httpclient.client.cache.ResourceFactory;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class HeapResourceFactory implements ResourceFactory {
    public HeapResourceFactory() {
    }

    @Override // cz.msebera.android.httpclient.client.cache.ResourceFactory
    public Resource copy(String r3, Resource r4) throws IOException {
        if ((r4 instanceof HeapResource) == false) goto L5;
        byte[] r5 = ((HeapResource) r4).getByteArray();
    L7:
        return createResource(r5);
    L5:
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();
        IOUtils.copyAndClose(r4.getInputStream(), r6);
        r5 = r6.toByteArray();
        goto L7
    }

    Resource createResource(byte[] r3) {
        return new HeapResource(r3);
    }

    @Override // cz.msebera.android.httpclient.client.cache.ResourceFactory
    public Resource generate(String r6, InputStream r7, InputLimit r8) throws IOException {
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();
        byte[] r3 = new byte[2048];
        long r4 = 0;
    L3:
        int r5 = r7.read(r3);
        if (r5 == (-1)) goto L11;
        r9.write(r3, 0, r5);
        r4 = r4 + ((long) r5);
        if (r8 == null) goto L3;
        if (r4 <= r8.getValue()) goto L3;
        r8.reached();
    L11:
        return createResource(r9.toByteArray());
    }
}

package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.cache.InputLimit;
import cz.msebera.android.httpclient.client.cache.Resource;
import cz.msebera.android.httpclient.client.cache.ResourceFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class FileResourceFactory implements ResourceFactory {
    private final File cacheDir;
    private final BasicIdGenerator idgen;

    public FileResourceFactory(File r3) {
        this.cacheDir = r3;
        this.idgen = new BasicIdGenerator();
    }

    private File generateUniqueCacheFile(String r7) {
        StringBuilder r3 = new StringBuilder();
        this.idgen.generate(r3);
        r3.append('.');
        int r4 = Math.min(r7.length(), 100);
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L12;
        char r6 = r7.charAt(r5);
        if (Character.isLetterOrDigit(r6) == true) goto L9;
        if (r6 == '.') goto L9;
        r3.append('-');
    L10:
        r5 = r5 + 1;
    L9:
        r3.append(r6);
        goto L10
    L12:
        return new File(this.cacheDir, r3.toString());
    }

    @Override // cz.msebera.android.httpclient.client.cache.ResourceFactory
    public Resource copy(String r3, Resource r4) throws IOException {
        File r5 = generateUniqueCacheFile(r3);
        if ((r4 instanceof FileResource) == false) goto L5;
        IOUtils.copyFile(((FileResource) r4).getFile(), r5);
    L7:
        return new FileResource(r5);
    L5:
        FileOutputStream r6 = new FileOutputStream(r5);
        IOUtils.copyAndClose(r4.getInputStream(), r6);
        goto L7
    }

    @Override // cz.msebera.android.httpclient.client.cache.ResourceFactory
    public Resource generate(String r7, InputStream r8, InputLimit r9) throws IOException {
        File r10 = generateUniqueCacheFile(r7);
        FileOutputStream r3 = new FileOutputStream(r10);
        byte[] r4 = new byte[2048];     // Catch: Throwable -> L12
        long r5 = 0;
    L4:
        int r6 = r8.read(r4);     // Catch: Throwable -> L12
        if (r6 == (-1)) goto L14;
        r3.write(r4, 0, r6);     // Catch: Throwable -> L12
        r5 = r5 + ((long) r6);     // Catch: Throwable -> L12
        if (r9 == null) goto L4;
        if (r5 <= r9.getValue()) goto L4;
        r9.reached();     // Catch: Throwable -> L12
    L14:
        r3.close();
        return new FileResource(r10);
    L12:
        th = move-exception;
        r3.close();
        throw th;
    }
}

package com.mbridge.msdk.config.component.load.downloader.resource;

import com.mbridge.msdk.config.component.load.downloader.resource.stream.b;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f52252a;

    private a() {
    }

    public static a a() {
        if (f52252a != null) goto L16;
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f52252a != null) goto L11;
        f52252a = new a();     // Catch: Throwable -> L9
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L9
    L16:
        return f52252a;
    }

    public com.mbridge.msdk.config.component.load.downloader.resource.stream.a b(File r3) throws IOException {
        if (r3 == null) goto L9;
        if (r3.getParentFile().exists() == true) goto L6;
        r3.getParentFile().mkdirs();
    L6:
        r3.createNewFile();
        return new b(r3);
    L9:
        throw new IOException("file is null");
    }

    public long c(File r4) {
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(r4) == true) goto L8;
    L6:
        return 0;
    L8:
        return r4.length();
    }

    public void a(File r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.exists() == true) goto L7;
        return;
    L7:
        if (r6.isFile() == false) goto L10;
        r6.delete();
        return;
    L10:
        File[] r3 = r6.listFiles();
        if (r3 == null) goto L15;
        int r4 = r3.length;
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L15;
        a(new File(r3[r5].getAbsolutePath()));
        r5 = r5 + 1;
    L15:
        r6.delete();
    }

    public String a(String r4) {
        URL r3 = new URL(r4);     // Catch: Exception -> L4
        String r5 = r3.getProtocol() + "://" + r3.getHost() + r3.getPath();     // Catch: Exception -> L4
        MessageDigest r6 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Exception -> L4
        r6.update(r5.getBytes("UTF-8"));     // Catch: Exception -> L4
        return new BigInteger(1, r6.digest()).toString(16);
    L7:
        return r4;
    }
}

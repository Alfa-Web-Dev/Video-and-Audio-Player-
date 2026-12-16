package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f25716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25721g;

    public a() {
    }

    public static com.bykv.vk.openvk.preload.geckox.buffer.a a(File r3, long r4) throws IOException {
        com.bykv.vk.openvk.preload.geckox.buffer.a r5 = b(r3, r4);
        GeckoLogger.d("gecko-debug-tag", new Object[]{"buffer type:" + r5.getClass()});
        return r5;
    }

    private static com.bykv.vk.openvk.preload.geckox.buffer.a b(File r3, long r4) throws IOException {
        if (r4 > 0) goto L16;
        return new b(r3);
    L6:
        e = move-exception;
        throw new IOException("create FileBuffer failed! file:" + r3.getAbsolutePath() + " caused by:" + e.getMessage(), e);
    L16:
        return new c(r4, r3);
    L11:
        e = move-exception;
        throw new RuntimeException("create random access file failed! file:" + r3.getAbsolutePath() + " caused by:" + e.getMessage(), e);
    }
}

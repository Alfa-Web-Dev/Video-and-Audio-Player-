package com.bykv.vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.e.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class a implements ILoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f25645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f25646b;

    public a(Context r3, String r4, File r5) {
        this.f25646b = new AtomicBoolean(false);
        if (r3 == null) goto L14;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        if (r5 == null) goto L10;
        this.f25645a = new b(r3, r4, r5);
        return;
    L10:
        throw new RuntimeException("resRootDir == null");
    L12:
        throw new RuntimeException("access key empty");
    L14:
        throw new RuntimeException("context == null");
    }

    public final int a(String r3) throws Exception {
        if (this.f25646b.get() == true) goto L7;
        return this.f25645a.b(r3);
    L7:
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public boolean exist(String r3) throws Exception {
        if (this.f25646b.get() == true) goto L7;
        return this.f25645a.c(r3);
    L7:
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public Map<String, Long> getChannelVersion() {
        return this.f25645a.b();
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public InputStream getInputStream(String r3) throws Exception {
        if (this.f25646b.get() == true) goto L7;
        GeckoLogger.d("WebOffline-falcon", new Object[]{"GeckoResLoader ready to load, file:", r3});
        return this.f25645a.a(r3);
    L7:
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public String getResRootDir() {
        return this.f25645a.a();
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public void release() throws Exception {
        if (this.f25646b.getAndSet(true) == false) goto L5;
        return;
    L5:
        this.f25645a.c();
    }
}

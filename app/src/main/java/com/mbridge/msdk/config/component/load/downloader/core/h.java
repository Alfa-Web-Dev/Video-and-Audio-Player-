package com.mbridge.msdk.config.component.load.downloader.core;

import com.mbridge.msdk.foundation.download.core.IDownloadTask;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mbridge.msdk.config.component.load.downloader.c f52162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d f52164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.b f52165d;

    h(d<?> r3) {
        this.f52164c = r3;
        this.f52162a = r3.e();
        this.f52163b = r3.i();
    }

    @Override // java.lang.Runnable
    public void run() {
        q0.a(IDownloadTask.TAG, "开始下载任务");
        if (this.f52164c.j() == com.mbridge.msdk.config.component.load.downloader.e.f52233h) goto L5;
        this.f52164c.d(this.f52164c.d());
    L5:
        this.f52164c.a(com.mbridge.msdk.config.component.load.downloader.e.f52227b);
        this.f52165d = this.f52164c.d();
        q0.a(IDownloadTask.TAG, "filePath ： " + this.f52165d.e());
        com.mbridge.msdk.config.component.load.downloader.d r3 = g.a(this.f52164c, this.f52165d, l.c().b()).run();
        if (r3.c() == false) goto L10;
        this.f52164c.e(this.f52165d);
        return;
    L10:
        if (r3.a() == null) goto L14;
        this.f52164c.a(this.f52165d, r3.a());
        return;
    L14:
        if (r3.b() == false) goto L17;
        this.f52164c.b(this.f52165d);
        return;
    }
}

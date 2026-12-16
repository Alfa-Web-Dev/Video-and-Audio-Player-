package com.bykv.vk.openvk.preload.geckox.a.a;

import android.annotation.SuppressLint;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"CI_StaticFieldLeak"})
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f25672a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f25673b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a f25674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected File f25675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected List<String> f25676e;

    static {
        f25672a = new d();
        new f();
        f25673b = new e();
    }

    public b() {
    }

    public abstract void a();

    public void a(a r3, File r4, List<String> r5) {
        this.f25674c = r3;
        this.f25675d = r4;
        this.f25676e = r5;
    }
}

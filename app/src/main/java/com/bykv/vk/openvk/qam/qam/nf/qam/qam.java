package com.bykv.vk.openvk.qam.qam.nf.qam;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.qam.qam.nf.qam.qam.lej;
import com.bykv.vk.openvk.qam.qam.nf.qam.qam.nf;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends MediaDataSource {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25900e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final lej f25901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f25903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bykv.vk.openvk.qam.qam.qam.lej.lej f25904d;

    static {
        f25900e = new ConcurrentHashMap();
    }

    public qam(Context r3, com.bykv.vk.openvk.qam.qam.qam.lej.lej r4) {
        this.f25902b = -2147483648L;
        this.f25903c = r3;
        this.f25904d = r4;
        this.f25901a = new nf(r4);
    }

    public static qam a(Context r3, com.bykv.vk.openvk.qam.qam.qam.lej.lej r4) {
        qam r5 = new qam(r3, r4);
        f25900e.put(r4.xp(), r5);
        return r5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25904d.rmk();
        lej r3 = this.f25901a;
        if (r3 == null) goto L5;
        r3.nf();
    L5:
        f25900e.remove(this.f25904d.xp());
    }

    public com.bykv.vk.openvk.qam.qam.qam.lej.lej d() {
        return this.f25904d;
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        if (this.f25902b != (-2147483648L)) goto L13;
        if (this.f25903c != null) goto L7;
        return -1;
    L7:
        if (TextUtils.isEmpty(this.f25904d.rmk()) == true) goto L14;
        this.f25902b = this.f25901a.lej();
        goto L13
    L14:
        return -1;
    L13:
        return this.f25902b;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long r7, byte[] r9, int r10, int r11) {
        int r8 = this.f25901a.a(r7, r9, r10, r11);
        int r12 = r9.length;
        return r8;
    }
}

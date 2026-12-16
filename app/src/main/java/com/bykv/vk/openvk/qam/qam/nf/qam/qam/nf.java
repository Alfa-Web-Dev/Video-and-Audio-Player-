package com.bykv.vk.openvk.qam.qam.nf.qam.qam;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.bytedance.sdk.component.nf.qam.dvi;
import com.bytedance.sdk.component.nf.qam.oe;
import com.bytedance.sdk.component.utils.vpf;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements lej {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f25906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f25907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f25908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f25909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f25910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile long f25911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile int f25912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f25913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f25914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RandomAccessFile f25915k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.bykv.vk.openvk.qam.qam.qam.lej.lej f25916l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile long f25917m;

    public nf(com.bykv.vk.openvk.qam.qam.qam.lej.lej r6) {
        this.f25906b = -2147483648L;
        this.f25907c = new Object();
        this.f25910f = 0;
        this.f25911g = -1;
        this.f25912h = -100;
        boolean r3 = false;
        this.f25913i = false;
        this.f25914j = false;
        this.f25915k = null;
        this.f25916l = r6;
        String r4 = r6.jdl();     // Catch: Throwable -> L6
        String r5 = r6.xp();     // Catch: Throwable -> L6
        this.f25908d = com.bykv.vk.openvk.qam.qam.nf.sh.nf.b(r4, r5);     // Catch: Throwable -> L6
        this.f25909e = com.bykv.vk.openvk.qam.qam.nf.sh.nf.a(r4, r5);     // Catch: Throwable -> L6
        if (q() == false) goto L8;
        this.f25915k = new RandomAccessFile(this.f25909e, "r");     // Catch: Throwable -> L6
    L10:
        if (q() == true) goto L13;
        this.f25910f = this.f25908d.length();     // Catch: Throwable -> L6
        j();     // Catch: Throwable -> L6
    L13:
        if (com.bykv.vk.openvk.qam.qam.nf.qam.l() != 2) goto L15;
        r3 = true;
    L15:
        this.f25905a = r3;     // Catch: Throwable -> L6
        return;
    L8:
        this.f25915k = new RandomAccessFile(this.f25908d, "rw");     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "B+cjnBfi", 94);
        r6.rmk();
    }

    static /* synthetic */ void b(nf r3) {
        r3.s();
    }

    private long c() {
        if (q() == false) goto L7;
        return this.f25909e.length();
    L7:
        return this.f25908d.length();
    }

    static /* synthetic */ boolean d(nf r3) {
        return r3.f25913i;
    }

    static /* synthetic */ long e(nf r3) {
        return r3.f25906b;
    }

    static /* synthetic */ long f(nf r3) {
        return r3.f25910f;
    }

    static /* synthetic */ File g(nf r3) {
        return r3.f25908d;
    }

    static /* synthetic */ Object h(nf r3) {
        return r3.f25907c;
    }

    static /* synthetic */ long i(nf r3, long r4) {
        r3.f25906b = r4;
        return r4;
    }

    private void k(int r6, String r7) {
        this.f25914j = false;
        this.f25912h = r6;
        this.f25906b = this.f25911g;
        vpf.nf("CSJ_MediaDLPlay", new Object[]{"handleFailResponse: ", Integer.valueOf(r6), " ", r7});
        com.bykv.vk.openvk.qam.qam.qam.lej.lej r3 = this.f25916l;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.qam() == false) goto L16;
        JSONObject r4 = this.f25916l.lej();
        if (r4 == null) goto L17;
        r4.put("error_real_code", r6);     // Catch: Throwable -> L10
        r4.put("error_real_msg", r7);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "U+8jkQ+5T8aJRuVYnwGvJkjr", Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE);
        vpf.qam("CSJ_MediaDLPlay", "handleFailResponse: ", th);
        return;
    L17:
        return;
    }

    static /* synthetic */ void l(nf r3, int r4, String r5) {
        r3.k(r4, r5);
    }

    static /* synthetic */ boolean m(nf r3) {
        return r3.f25914j;
    }

    static /* synthetic */ boolean n(nf r3, boolean r4) {
        r3.f25914j = r4;
        return r4;
    }

    static /* synthetic */ RandomAccessFile o(nf r3) {
        return r3.f25915k;
    }

    static /* synthetic */ com.bykv.vk.openvk.qam.qam.qam.lej.lej p(nf r3) {
        return r3.f25916l;
    }

    private boolean q() {
        return this.f25909e.exists();
    }

    static /* synthetic */ long r(nf r3) {
        return r3.f25917m;
    }

    private void s() {
        Object r3 = this.f25907c;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (q() == false) goto L31;
        this.f25916l.rmk();     // Catch: Throwable -> L9
        this.f25916l.xp();     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L31:
    L16:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "WOEghQ+5fcI=", 333);     // Catch: Throwable -> L24
        th.getMessage();     // Catch: Throwable -> L24
    L22:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L9
    L12:
        if (this.f25908d.renameTo(this.f25909e) == false) goto L20;
        RandomAccessFile r4 = this.f25915k;     // Catch: Throwable -> L16
        if (r4 == null) goto L18;
        r4.close();     // Catch: Throwable -> L16
    L18:
        this.f25915k = new RandomAccessFile(this.f25909e, "rw");     // Catch: Throwable -> L16
        this.f25916l.xp();     // Catch: Throwable -> L16
        this.f25916l.rmk();     // Catch: Throwable -> L16
        goto L22
    L20:
        throw new IOException("Error renaming file " + this.f25908d + " to " + this.f25909e + " for completion!");     // Catch: Throwable -> L16
    }

    static /* synthetic */ boolean t(nf r3) {
        return r3.f25905a;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.qam.qam.lej
    public int a(long r8, byte[] r10, int r11, int r12) {
    L30:
        th = move-exception;
        if ((th instanceof IOException) == false) goto L47;
        throw th;
    L47:
        throw new IOException();
    L3:
        if (r8 != this.f25906b) goto L5;
        return -1;
    L5:
        int r3 = 0;
        int r4 = 0;
    L7:
        if (this.f25913i == true) goto L41;
        Object r5 = this.f25907c;     // Catch: Throwable -> L30
        monitor-enter(r5);     // Catch: Throwable -> L30
        if (r8 >= c()) goto L15;
        this.f25915k.seek(r8);     // Catch: Throwable -> L13
        r4 = this.f25915k.read(r10, r11, r12);     // Catch: Throwable -> L13
    L16:
        monitor-exit(r5);     // Catch: Throwable -> L13
        if (r4 > 0) goto L18;
        com.bykv.vk.openvk.qam.qam.qam.lej.lej r6 = this.f25916l;     // Catch: Throwable -> L30
        if (r6 == null) goto L35;
        if (r6.qam() == false) goto L35;
        if (this.f25912h == (-100)) goto L35;
        if (this.f25914j == false) goto L33;
        if (this.f25906b != this.f25911g) goto L35;
    L33:
        throw new IOException();     // Catch: Throwable -> L30
    L35:
        if (r3 < 20000) goto L7;
        throw new SocketTimeoutException();     // Catch: Throwable -> L30
    L18:
        return r4;
    L15:
        r3 = r3 + 33;     // Catch: Throwable -> L13
        this.f25917m = r8;     // Catch: Throwable -> L13
        this.f25907c.wait(33);     // Catch: Throwable -> L13
        this.f25917m = -1;     // Catch: Throwable -> L13
        goto L16
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L41:
        return -1;
    }

    public void j() {
        if (com.bykv.vk.openvk.qam.qam.qam.lej.a() == null) goto L5;
        dvi.qam r3 = com.bykv.vk.openvk.qam.qam.qam.lej.a().lej();
    L6:
        long r4 = this.f25916l.bb();
        TimeUnit r5 = TimeUnit.MILLISECONDS;
        r3.qam(r4, r5).nf(this.f25916l.vpf(), r5).lej(this.f25916l.jgs(), r5);
        dvi r6 = r3.qam();
        this.f25916l.xp();
        r6.qam(new oe.qam().qam(HlsMediaPlaylist.Interstitial.TIMELINE_OCCUPIES_RANGE, "bytes=" + this.f25910f + "-").nf(this.f25916l.rmk()).qam().qam("videoLoadWhenPlaying").qam(9).nf()).qam(new AnonymousClass1(this));
        return;
    L5:
        r3 = new dvi.qam("v_cache");
        goto L6
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.qam.qam.lej
    public long lej() {
        if (q() == false) goto L5;
        this.f25906b = this.f25909e.length();
    L26:
        return this.f25906b;
    L5:
        Object r3 = this.f25907c;
        monitor-enter(r3);
        int r4 = 0;
    L29:
    L19:
        th = move-exception;
        throw th;
    L9:
        if (this.f25906b != (-2147483648L)) goto L24;
        if (this.f25913i == true) goto L24;
        r4 = r4 + 15;
        this.f25907c.wait(5);     // Catch: Throwable -> L19 InterruptedException -> L21
    L15:
        if (r4 <= 20000) goto L29;
        monitor-exit(r3);     // Catch: Throwable -> L19
        return -1;
    L21:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "V+sjkhe0", 354);     // Catch: Throwable -> L19
        throw new IOException("total length InterruptException");     // Catch: Throwable -> L19
    L24:
        monitor-exit(r3);
        goto L26
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.qam.qam.lej
    public void nf() {
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5O1kmNAq89Se0o2wC9as+F", "duspnAKYZtCORthciCGsKULNLJYLuUDKkEY=", "WOIihgY=", 296);
    L15:
        this.f25913i = true;
        return;
    L3:
        if (this.f25913i == true) goto L7;
        this.f25915k.close();     // Catch: Throwable -> L5
    L7:
        File r3 = this.f25908d;     // Catch: Throwable -> L5
        if (r3 == null) goto L10;
        r3.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L5
    L10:
        File r4 = this.f25909e;     // Catch: Throwable -> L5
        if (r4 == null) goto L15;
        r4.setLastModified(System.currentTimeMillis());     // Catch: Throwable -> L5
        goto L15
    }
}

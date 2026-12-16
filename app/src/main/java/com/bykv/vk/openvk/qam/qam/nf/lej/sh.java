package com.bykv.vk.openvk.qam.qam.nf.lej;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.component.utils.jgs;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.component.utils.xb;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sh implements lej.jdl, lej.InterfaceC0031lej, lej.nf, lej.no, lej.qam, lej.sh, lej.wc, com.bykv.vk.openvk.qam.qam.qam.qam, xb.qam {
    private static final SparseIntArray qam = null;
    private boolean as;
    private long bb;
    private volatile int cd;
    private boolean dvi;
    private long ev;
    private long fa;
    private Surface fj;
    private volatile int fko;
    private boolean gml;
    private int gow;
    private com.bykv.vk.openvk.qam.qam.qam.lej.lej hvj;
    private long il;
    private SurfaceTexture jdl;
    private long jgs;
    private AtomicBoolean kk;
    private final List<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> lej;
    private boolean mug;
    private final boolean nf;
    private volatile lej nih;
    private int no;
    private boolean oe;
    private volatile boolean ouv;
    private int qgq;
    private long qi;
    private long qz;
    private xb rmk;
    private final qam sh;
    private ArrayList<Runnable> sks;
    private boolean sn;
    private CountDownLatch ssv;
    private String szh;
    private long vpf;
    private SurfaceHolder wc;
    private final Runnable wr;
    private boolean xb;
    private boolean xg;
    private boolean xi;
    private boolean xp;
    private volatile boolean yfq;

    class qam implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f25876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ sh f25878c;

        qam(sh r3) {
            this.f25878c = r3;
        }

        public void a(long r3) {
            this.f25876a = r3;
        }

        public void b(boolean r3) {
            this.f25877b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (sh.qam(this.f25878c) == null) goto L13;
        L7:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIdHk3n0lEvFSbgQsyM=", "Sfsj", 1524);
            th.toString();
            goto L13
        L5:
            if (this.f25877b == true) goto L9;
            long r3 = sh.qam(this.f25878c).nih();     // Catch: Throwable -> L7
            sh.sh(this.f25878c, Math.max(this.f25876a, r3));     // Catch: Throwable -> L7
        L9:
            sh.dvi(this.f25878c);     // Catch: Throwable -> L7
        L13:
            if (sh.qgq(this.f25878c) == null) goto L18;
            sh.qgq(this.f25878c).sendEmptyMessageDelayed(100, 0);
            return;
        }
    }

    static {
        qam = new SparseIntArray();
    }

    public sh() {
        this.nf = false;
        this.lej = new CopyOnWriteArrayList();
        this.sh = new qam(this);
        this.no = 0;
        this.qgq = 3;
        this.xi = false;
        this.nih = null;
        this.dvi = false;
        this.cd = 201;
        this.qi = -1;
        this.xp = false;
        this.qz = 0;
        this.bb = Long.MIN_VALUE;
        this.vpf = 0;
        this.jgs = 0;
        this.ev = 0;
        this.gow = 0;
        this.szh = "0";
        this.hvj = null;
        this.xg = false;
        this.ssv = new CountDownLatch(1);
        this.fko = 200;
        this.kk = new AtomicBoolean(false);
        this.fj = null;
        this.fa = 0;
        this.il = 0;
        this.sn = false;
        this.wr = new AnonymousClass1(this);
        r("SSMediaPlayerWrapper");
    }

    private void a() {
        k(new AnonymousClass14(this));
    }

    private void b() {
        xb r3 = this.rmk;
        if (r3 == null) goto L6;
        r3.post(new AnonymousClass10(this));
        return;
    }

    private void c() {
        ArrayList<Runnable> r3 = this.sks;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L10;
        this.sks.clear();
        return;
    }

    private void d() {
        xb r3 = this.rmk;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.getLooper() == null) goto L15;
        this.rmk.post(new AnonymousClass6(this));     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "VOAJkBCoe8iZ", 973);
        return;
    }

    static /* synthetic */ long dvi(sh r3) {
        return r3.qi;
    }

    private void e() {
        xb r3 = this.rmk;
        if (r3 == null) goto L6;
        r3.post(new AnonymousClass7(this));
        return;
    }

    private void f() {
        this.qz = 0;
        this.no = 0;
        this.vpf = 0;
        this.xp = false;
        this.bb = Long.MIN_VALUE;
    }

    private void g(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        r3.rmk();
        this.nih.qam(r3);
        r3.rmk();
    }

    private void h(int r8, int r9) {
        if (r8 != 701) goto L14;
        this.fa = SystemClock.elapsedRealtime();
        this.no++;
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r10 = this.lej.iterator();
    L6:
        if (r10.hasNext() == false) goto L12;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r11 = r10.next();
        if (r11 == null) goto L6;
        if (r11.get() == null) goto L6;
        r11.get().qam(this, Integer.MAX_VALUE, 0, 0);
        goto L6
    L12:
        return;
    L14:
        if (r8 != 702) goto L28;
        if (this.fa <= 0) goto L18;
        this.il += SystemClock.elapsedRealtime() - this.fa;
        this.fa = 0;
    L18:
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r12 = this.lej.iterator();
    L20:
        if (r12.hasNext() == false) goto L26;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r13 = r12.next();
        if (r13 == null) goto L20;
        if (r13.get() == null) goto L20;
        r13.get().qam(this, Integer.MAX_VALUE);
        goto L20
    L26:
        return;
    L28:
        if (this.sn == false) goto L34;
        if (r8 != 3) goto L34;
        u();
        w();
        nf(this.xg);
        return;
    L34:
        if (r8 != 805) goto L51;
        this.gml = true;
        return;
    }

    private void i(long r3) {
        this.sh.a(r3);
        if (this.xb == false) goto L7;
        k(this.sh);
        return;
    L7:
        if (m(this.hvj) == false) goto L10;
        k(this.sh);
        return;
    L10:
        q(this.sh);
    }

    private void j(com.bykv.vk.openvk.qam.qam.qam.lej.lej r6, File r7) {
        String r3 = com.bykv.vk.openvk.qam.qam.qam.no.qam.a(r7);     // Catch: Throwable -> L6
        if (r6.xp().equals(r3) == false) goto L8;
        p(r7);     // Catch: Throwable -> L6
        return;
    L8:
        JSONObject r4 = r6.lej();     // Catch: Throwable -> L6
        boolean r5 = r6.nf();     // Catch: Throwable -> L6
        if (r4 == null) goto L11;
        r4.put("file_hash", r6.xp());     // Catch: Throwable -> L6
        r4.put("file_real_hash", r3);     // Catch: Throwable -> L6
        r4.put("is_change_play_type", r5 ? 1 : 0);     // Catch: Throwable -> L6
        r4.put("error_real_code", 309);     // Catch: Throwable -> L6
        r4.put("error_real_msg", "md5_not_match");     // Catch: Throwable -> L6
    L11:
        if (r5 == false) goto L18;
        boolean r8 = r7.delete();     // Catch: Throwable -> L6
        if (r4 == null) goto L15;
        r4.put("delete_cache_file", r8 ? 1 : 0);     // Catch: Throwable -> L6
    L15:
        if (r8 == false) goto L18;
        g(r6);     // Catch: Throwable -> L6
        return;
    L18:
        p(r7);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "Tes/nAWlT86MT/5TmBSnOlL6NA==", 909);
    }

    static /* synthetic */ int jdl(sh r3) {
        return r3.fko;
    }

    private void k(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (qgq() == false) goto L7;
        return;
    L7:
        if (this.mug == true) goto L10;
        r3.run();
        return;
    L10:
        q(r3);
    }

    private void l(String r3) {
        FileInputStream r4 = new FileInputStream(r3);
        this.nih.i(r4.getFD());
        r4.close();
    }

    static /* synthetic */ long lej(sh r3, long r4) {
        r3.bb = r4;
        return r4;
    }

    private boolean m(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.no() == false) goto L9;
        return true;
    L9:
        return false;
    }

    private void n(long r9, long r11) {
        if (this.yfq == true) goto L5;
        w();
    L5:
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r3 = this.lej.iterator();
    L7:
        if (r3.hasNext() == false) goto L15;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r4 = r3.next();
        if (r4 != null) goto L11;
    L13:
        long r5 = r9;
        long r6 = r11;
    L14:
        r9 = r5;
        r11 = r6;
        goto L7
    L11:
        if (r4.get() == null) goto L13;
        r5 = r9;
        r6 = r11;
        r4.get().qam(this, r5, r6);
        goto L14
    }

    static /* synthetic */ long nf(sh r3) {
        return r3.bb;
    }

    static /* synthetic */ void nih(sh r3) {
        r3.b();
    }

    static /* synthetic */ int no(sh r3) {
        return r3.no;
    }

    private void o(com.bykv.vk.openvk.qam.qam.qam.lej.lej r3, File r4) {
        if (r3.qam() == false) goto L6;
        j(r3, r4);
        return;
    L6:
        p(r4);
    }

    private void p(File r5) {
        r5.getAbsolutePath();
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "S+IsjC+zasaMfN5ZiR4=", 875);
        return;
    L4:
        if (jgs.qam(com.bykv.vk.openvk.qam.qam.qam.lej.c()) == false) goto L9;
        this.nih.qam(r5.getAbsolutePath());     // Catch: Throwable -> L7
        return;
    L9:
        l(r5.getAbsolutePath());     // Catch: Throwable -> L7
    }

    private void q(Runnable r5) {
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "XuA8gAapbOaDXt5Sgg==", 1218);
        th.getMessage();
        return;
    L3:
        if (this.sks != null) goto L7;
        this.sks = new ArrayList();     // Catch: Throwable -> L5
    L7:
        this.sks.add(r5);     // Catch: Throwable -> L5
    }

    static /* synthetic */ int qam(sh r3, int r4) {
        r3.cd = r4;
        return r4;
    }

    static /* synthetic */ xb qgq(sh r3) {
        return r3.rmk;
    }

    private void r(String r3) {
        this.gow = 0;
        this.rmk = com.bytedance.sdk.component.xi.qam.qam.qam().qam(this, "csj_".concat(String.valueOf(r3)));
        this.sn = true;
        b();
    }

    private boolean s(int r3, int r4) {
        if (r3 != (-1010)) goto L5;
    L15:
        boolean r5 = true;
    L16:
        if (r4 != 1) goto L18;
    L22:
        return true;
    L18:
        if (r4 == 700) goto L22;
        if (r4 == 800) goto L22;
        return r5;
    L5:
        if (r3 == (-1007)) goto L15;
        if (r3 == (-1004)) goto L15;
        if (r3 == (-110)) goto L15;
        if (r3 == 100) goto L15;
        if (r3 == 200) goto L15;
        r5 = false;
        goto L16
    }

    static /* synthetic */ long sh(sh r3) {
        return r3.vpf;
    }

    private void t() {
        if (this.nih == null) goto L19;
        this.nih.mug();     // Catch: Throwable -> L7
    L9:
        this.nih.a(null);
        this.nih.j(null);
        this.nih.f(null);
        this.nih.h(null);
        this.nih.b(null);
        this.nih.e(null);
        this.nih.c(null);
        this.nih.oe();     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SeshkAKvbOqFTt5cvB2hMV78", 949);
        return;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SeshkAKvbOqFTt5cvB2hMV78", 937);
        goto L9
    }

    private void u() {
        ArrayList<Runnable> r3 = this.sks;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L10;
        x();
        return;
    }

    private void v() {
        SparseIntArray r3 = qam;
        int r4 = r3.get(this.gow);
        r3.put(this.gow, r4 + 1);
    }

    private void w() {
        this.yfq = true;
        this.xi = true;
        long r3 = SystemClock.elapsedRealtime() - this.ev;
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r4 = this.lej.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r5 = r4.next();
        if (r5 == null) goto L4;
        if (r5.get() == null) goto L4;
        r5.get().qam(this, r3);
        goto L4
    }

    static /* synthetic */ long wc(sh r3) {
        return r3.qz;
    }

    private void x() {
        if (this.oe == false) goto L5;
        return;
    L5:
        this.oe = true;
        Iterator r3 = new ArrayList(this.sks).iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        ((Runnable) r3.next()).run();
        goto L7
    L9:
        this.sks.clear();
        this.oe = false;
    }

    static /* synthetic */ List xi(sh r3) {
        return r3.lej;
    }

    public SurfaceHolder bb() {
        return this.wc;
    }

    public boolean cd() {
        return this.gml;
    }

    public boolean mug() {
        if (this.cd != 205) goto L6;
        return true;
    L6:
        return false;
    }

    public void oe() {
        if (qgq() == true) goto L27;
        this.mug = true;
        c();
        xb r3 = this.rmk;
        if (r3 != null) goto L23;
        return;
    L23:
        r3.removeCallbacksAndMessages(null);     // Catch: Throwable -> L12
        if (this.nih == null) goto L14;
        this.rmk.sendEmptyMessage(103);     // Catch: Throwable -> L12
    L14:
        d();
        return;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SeshkAKvbA==", 467);     // Catch: Throwable -> L19
        d();
        return;
    L19:
        th = move-exception;
        d();
        throw th;
    }

    public long qi() {
        if (this.xp == false) goto L9;
        long r3 = this.vpf;
        if (r3 <= 0) goto L9;
        return this.qz + r3;
    L9:
        return this.qz;
    }

    public long qz() {
        if (qgq() == false) goto L6;
        return 0;
    L6:
        if (this.cd != 206) goto L8;
    L14:
        return this.nih.nih();
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "XOs5thaue8KOXudSnxi0IVTg", 1376);
    L13:
        return 0;
    L8:
        if (this.cd != 207) goto L13;
        goto L13
    }

    public int rmk() {
        return this.no;
    }

    public SurfaceTexture vpf() {
        return this.jdl;
    }

    public long xp() {
        long r3 = this.jgs;
        if (r3 == 0) goto L6;
        return r3;
    L6:
        if (this.cd != 206) goto L8;
    L15:
        this.jgs = this.nih.dvi();     // Catch: Throwable -> L11
    L14:
        return this.jgs;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "XOs5owq4bMikX8VcmBivJg==", 1362);
        goto L14
    L8:
        if (this.cd != 207) goto L14;
        goto L15
    }

    static /* synthetic */ boolean lej(sh r3) {
        return r3.xp;
    }

    static /* synthetic */ long nf(sh r3, long r4) {
        r3.qz = r4;
        return r4;
    }

    static /* synthetic */ long qam(sh r3, long r4) {
        r3.vpf = r4;
        return r4;
    }

    static /* synthetic */ long sh(sh r3, long r4) {
        r3.qi = r4;
        return r4;
    }

    public void dvi() {
        if (qgq() == true) goto L34;
        xb r3 = this.rmk;
        if (r3 == null) goto L31;
        r3.removeMessages(100);
        this.ouv = true;
        if (this.sn == true) goto L21;
        if (this.as == false) goto L12;
    L16:
        xb r4 = this.rmk;
        if (r4 == null) goto L32;
        r4.sendEmptyMessage(101);
        return;
    L32:
        return;
    L12:
        if (m(this.hvj) == true) goto L16;
        q(new AnonymousClass12(this));
        return;
    L21:
        if (this.xi == false) goto L23;
    L27:
        xb r5 = this.rmk;
        if (r5 == null) goto L33;
        r5.sendEmptyMessage(101);
        return;
    L33:
        return;
    L23:
        if (m(this.hvj) == true) goto L27;
        q(new AnonymousClass13(this));
        return;
    L31:
        return;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public int jdl() {
        if (this.nih != null) goto L5;
        return 0;
    L5:
        if (qgq() == false) goto L7;
        return 0;
    L7:
        return this.nih.qi();
    }

    public void nih() {
        if (qgq() == false) goto L6;
        return;
    L6:
        if (this.rmk == null) goto L9;
        this.kk.set(true);
        this.rmk.post(new AnonymousClass11(this));
        return;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public boolean no() {
        if (this.cd != 207) goto L5;
    L6:
        xb r3 = this.rmk;
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.hasMessages(100) == true) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (this.ouv == true) goto L6;
        return false;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public boolean qgq() {
        return this.mug;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public boolean wc() {
        if (this.cd == 206) goto L9;
        xb r3 = this.rmk;
        if (r3 != null) goto L7;
        return false;
    L7:
        if (r3.hasMessages(100) == true) goto L9;
        return false;
    L9:
        if (this.ouv == true) goto L15;
        return true;
    L15:
        return false;
    }

    public void xi() {
        if (qgq() == false) goto L6;
        return;
    L6:
        if (this.nih != null) goto L8;
        return;
    L8:
        this.kk.set(true);
        if (this.cd == 206) goto L13;
        f();
        this.ouv = false;
        this.sh.b(true);
        i(0);
        xb r3 = this.rmk;
        if (r3 == null) goto L13;
        r3.removeCallbacks(this.wr);
        this.rmk.postDelayed(this.wr, this.fko);
    L13:
        this.ssv.countDown();
    }

    static /* synthetic */ boolean lej(sh r3, boolean r4) {
        r3.ouv = r4;
        return r4;
    }

    static /* synthetic */ boolean nf(sh r3, boolean r4) {
        r3.dvi = r4;
        return r4;
    }

    static /* synthetic */ lej qam(sh r3) {
        return r3.nih;
    }

    static /* synthetic */ boolean sh(sh r3, boolean r4) {
        r3.xg = r4;
        return r4;
    }

    static /* synthetic */ lej qam(sh r3, lej r4) {
        r3.nih = r4;
        return r4;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public boolean lej() {
        if (mug() == false) goto L5;
        return true;
    L5:
        if (wc() == false) goto L7;
        return true;
    L7:
        if (no() == true) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public boolean nf() {
        if (this.cd != 209) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public int sh() {
        if (this.nih != null) goto L5;
        return 0;
    L5:
        if (qgq() == false) goto L7;
        return 0;
    L7:
        return this.nih.cd();
    }

    static /* synthetic */ xb qam(sh r3, xb r4) {
        r3.rmk = r4;
        return r4;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.wc
    public void lej(lej r3) {
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r4 = this.lej.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r5 = r4.next();
        if (r5 == null) goto L4;
        if (r5.get() == null) goto L4;
        r5.get().qam(this, true);
        goto L4
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.sh
    public boolean nf(lej r5, int r6, int r7) {
        if (this.nih == r5) goto L6;
        return false;
    L6:
        if (r7 != (-1004)) goto L15;
        com.bykv.vk.openvk.qam.qam.qam.lej.qam r8 = new com.bykv.vk.openvk.qam.qam.qam.lej.qam(r6, r7);
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r3 = this.lej.iterator();
    L9:
        if (r3.hasNext() == false) goto L15;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r4 = r3.next();
        if (r4 == null) goto L9;
        if (r4.get() == null) goto L9;
        r4.get().qam(this, r8);
    L15:
        h(r6, r7);
        return false;
    }

    static /* synthetic */ String qam(sh r3, String r4) {
        r3.szh = r4;
        return r4;
    }

    static /* synthetic */ void qam(sh r3, int r4, int r5) {
        r3.h(r4, r5);
    }

    static /* synthetic */ void qam(sh r3, long r4, long r5) {
        r3.n(r4, r5);
    }

    static /* synthetic */ boolean qam(sh r3, boolean r4) {
        r3.xp = r4;
        return r4;
    }

    public void qam(final boolean r3) {
        if (qgq() == true) goto L14;
        this.xb = r3;
        if (this.nih == null) goto L9;
        this.nih.qam(r3);
        return;
    L9:
        xb r4 = this.rmk;
        if (r4 == null) goto L13;
        r4.post(new AnonymousClass9(this, r3));
        return;
    L13:
        return;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.jdl
    public void nf(lej r5) {
        if (qgq() == true) goto L32;
        this.cd = 205;
        com.bykv.vk.openvk.qam.qam.qam.lej.lej r6 = this.hvj;     // Catch: Throwable -> L12
        if (r6 == null) goto L15;
        float r7 = r6.qi();     // Catch: Throwable -> L12
        if (r7 <= 0.0f) goto L15;
        com.bykv.vk.openvk.qam.qam.qam.nf r3 = new com.bykv.vk.openvk.qam.qam.qam.nf();     // Catch: Throwable -> L12
        r3.b(r7);     // Catch: Throwable -> L12
        this.nih.d(r3);     // Catch: Throwable -> L12
    L15:
        if (this.rmk != null) goto L17;
    L20:
        qam.delete(this.gow);
        boolean r8 = this.sn;
        boolean r4 = this.as;
        if (r8 == true) goto L24;
        if (r4 == true) goto L24;
        w();
        this.as = true;
    L24:
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r9 = this.lej.iterator();
    L26:
        if (r9.hasNext() == false) goto L42;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r10 = r9.next();
        if (r10 == null) goto L26;
        if (r10.get() == null) goto L26;
        r10.get().nf(this);
        goto L26
    L42:
        return;
    L17:
        if (this.ouv == false) goto L19;
        e();
        goto L20
    L19:
        xb r11 = this.rmk;
        r11.sendMessage(r11.obtainMessage(100, -1, -1));
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "VOAdhwasaNWFTg==", 1147);
        goto L15
    }

    public void qam(boolean r3, long r4, boolean r6) {
        if (qgq() == false) goto L5;
        return;
    L5:
        b();
        this.xg = r6;
        this.kk.set(true);
        this.ouv = false;
        nf(r6);
        if (r3 == false) goto L8;
        this.qi = r4;
        a();
    L9:
        xb r5 = this.rmk;
        if (r5 == null) goto L12;
        r5.removeCallbacks(this.wr);
        this.rmk.postDelayed(this.wr, this.fko);
    L12:
        this.ssv.countDown();
        return;
    L8:
        i(r4);
        goto L9
    }

    public void qam(final long r3) {
        if (qgq() == false) goto L6;
        return;
    L6:
        if (this.cd != 207) goto L8;
    L13:
        k(new AnonymousClass2(this, r3));
        return;
    L8:
        if (this.cd == 206) goto L13;
        if (this.cd == 209) goto L13;
    }

    public void nf(final boolean r3) {
        if (qgq() == true) goto L10;
        xb r4 = this.rmk;
        if (r4 != null) goto L8;
        return;
    L8:
        r4.post(new AnonymousClass8(this, r3));
        return;
    }

    @Override // com.bykv.vk.openvk.qam.qam.qam.qam
    public boolean qam() {
        return this.xi;
    }

    public void nf(int r3) {
        this.qgq = r3;
    }

    public void qam(final SurfaceTexture r3) {
        if (qgq() == false) goto L5;
        return;
    L5:
        this.jdl = r3;
        qam(true);
        k(new AnonymousClass3(this, r3));
    }

    public void qam(final SurfaceHolder r3) {
        if (qgq() == false) goto L5;
        return;
    L5:
        this.wc = r3;
        qam(true);
        k(new AnonymousClass4(this, r3));
    }

    public void qam(final com.bykv.vk.openvk.qam.qam.qam.lej.lej r3) {
        if (qgq() == false) goto L5;
        return;
    L5:
        this.hvj = r3;
        if (r3 != null) goto L8;
    L14:
        k(new AnonymousClass5(this, r3));
        return;
    L8:
        if (this.sn == true) goto L10;
    L12:
        boolean r4 = false;
    L13:
        this.sn = r4;
        goto L14
    L10:
        if (r3.no() == true) goto L12;
        r4 = true;
        goto L13
    }

    @Override // com.bytedance.sdk.component.utils.xb.qam
    public void qam(Message r19) {
        int r3 = this.cd;
        int r4 = r19.what;
        if (this.nih != null) goto L5;
        return;
    L5:
        switch(r19.what) {
            case 100: goto L104;
            case 101: goto L84;
            case 102: goto L137;
            case 103: goto L151;
            case 104: goto L59;
            case 105: goto L45;
            case 106: goto L35;
            case 107: goto L15;
            case 108: goto L186;
            case 109: goto L186;
            case 110: goto L145;
            case 111: goto L141;
            default: goto L186;
        };
    L15:
        f();
        if (this.cd != 201) goto L18;
    L135:
        com.bykv.vk.openvk.qam.qam.qam.lej.lej r5 = (com.bykv.vk.openvk.qam.qam.qam.lej.lej) r19.obj;     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(r5.jdl()) == false) goto L25;
        r5.qam(com.bykv.vk.openvk.qam.qam.qam.lej.b());     // Catch: Throwable -> L22
    L25:
        if (r5.gow() == false) goto L27;
        this.nih.qam(r5.rmk());     // Catch: Throwable -> L22
        r5.rmk();     // Catch: Throwable -> L22
    L31:
        this.cd = 202;     // Catch: Throwable -> L22
        return;
    L27:
        File r6 = new File(r5.jdl(), r5.xp());     // Catch: Throwable -> L22
        if (r6.exists() == false) goto L30;
        o(r5, r6);     // Catch: Throwable -> L22
        goto L31
    L30:
        g(r5);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 779);
        return;
    L18:
        if (this.cd == 203) goto L135;
    L110:
        this.cd = 200;
        if (this.dvi == true) goto L184;
        com.bykv.vk.openvk.qam.qam.qam.lej.qam r7 = new com.bykv.vk.openvk.qam.qam.qam.lej.qam(308, r4);
        r7.d(r3 + "," + r4);
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r8 = this.lej.iterator();
    L114:
        if (r8.hasNext() == false) goto L120;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r9 = r8.next();
        if (r9 == null) goto L114;
        if (r9.get() == null) goto L114;
        r9.get().qam(this, r7);
        goto L114
    L120:
        this.dvi = true;
        return;
    L184:
        return;
    L137:
        this.nih.mug();     // Catch: Throwable -> L81
        this.cd = 201;     // Catch: Throwable -> L81
        return;
    L81:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 736);
        return;
    L141:
        this.fj = new Surface((SurfaceTexture) r19.obj);     // Catch: Throwable -> L9
        this.nih.g(this.fj);     // Catch: Throwable -> L9
        this.nih.nf(true);     // Catch: Throwable -> L9
        this.ssv.await(1, TimeUnit.SECONDS);     // Catch: Throwable -> L9
        u();     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 799);
        return;
    L145:
        this.nih.qam((SurfaceHolder) r19.obj);     // Catch: Throwable -> L13
        this.nih.nf(true);     // Catch: Throwable -> L13
        this.ssv.await(1, TimeUnit.SECONDS);     // Catch: Throwable -> L13
        u();     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 814);
        return;
    L151:
        t();     // Catch: Throwable -> L68
    L70:
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r10 = this.lej.iterator();
    L72:
        if (r10.hasNext() == false) goto L78;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r11 = r10.next();
        if (r11 == null) goto L72;
        if (r11.get() == null) goto L72;
        r11.get().lej(this);
        goto L72
    L78:
        this.cd = 203;
        return;
    L68:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 713);
        goto L70
    L186:
        return;
    L35:
        if (this.cd != 206) goto L37;
    L147:
        this.nih.qam(((Long) r19.obj).longValue(), this.qgq);     // Catch: Throwable -> L42
        return;
    L42:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 747);
        return;
    L37:
        if (this.cd == 207) goto L147;
        if (this.cd != 209) goto L110;
    L45:
        if (this.cd != 205) goto L47;
    L143:
        this.nih.no();     // Catch: Throwable -> L56
        this.cd = Sdk.SDKError.Reason.INVALID_BID_PAYLOAD_VALUE;     // Catch: Throwable -> L56
        return;
    L56:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 827);
        return;
    L47:
        if (this.cd == 206) goto L143;
        if (this.cd == 208) goto L143;
        if (this.cd == 207) goto L143;
        if (this.cd != 209) goto L110;
    L59:
        if (this.cd != 202) goto L61;
    L133:
        this.nih.xi();     // Catch: Throwable -> L64
        return;
    L64:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 700);
        return;
    L61:
        if (this.cd != 208) goto L110;
    L84:
        if (this.xp == false) goto L86;
        this.qz += this.vpf;
    L86:
        this.xp = false;
        this.vpf = 0;
        this.bb = Long.MIN_VALUE;
        if (this.cd != 206) goto L89;
    L149:
        this.nih.qgq();     // Catch: Throwable -> L101
        this.cd = 207;     // Catch: Throwable -> L101
        this.ouv = false;     // Catch: Throwable -> L101
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r12 = this.lej.iterator();     // Catch: Throwable -> L101
    L94:
        if (r12.hasNext() == false) goto L195;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r13 = r12.next();     // Catch: Throwable -> L101
        if (r13 == null) goto L94;
        if (r13.get() == null) goto L94;
        r13.get().sh(this);     // Catch: Throwable -> L101
        goto L94
    L195:
        return;
    L101:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 686);
        return;
    L89:
        if (this.cd == 207) goto L149;
        if (this.cd != 209) goto L110;
    L104:
        if (this.cd != 205) goto L106;
    L139:
        this.nih.wc();     // Catch: Throwable -> L125
        this.ev = SystemClock.elapsedRealtime();     // Catch: Throwable -> L125
        this.cd = 206;     // Catch: Throwable -> L125
        if (this.qi <= 0) goto L128;
        this.nih.qam(this.qi, this.qgq);     // Catch: Throwable -> L125
        this.qi = -1;     // Catch: Throwable -> L125
    L128:
        if (this.hvj == null) goto L185;
        nf(this.xg);     // Catch: Throwable -> L125
        return;
    L185:
        return;
    L125:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "U+8jkQ+5RNSH", 653);
        return;
    L106:
        if (this.cd == 207) goto L139;
        if (this.cd != 209) goto L110;
        goto L110
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.qam
    public void qam(lej r3, int r4) {
        if (this.nih != r3) goto L13;
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r5 = this.lej.iterator();
    L7:
        if (r5.hasNext() == false) goto L21;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r6 = r5.next();
        if (r6 == null) goto L7;
        if (r6.get() == null) goto L7;
        r6.get().nf(this, r4);
        goto L7
    L21:
        return;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.nf
    public void qam(lej r3) {
        this.cd = Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE;
        qam.delete(this.gow);
        xb r4 = this.rmk;
        if (r4 == null) goto L5;
        r4.removeCallbacks(this.wr);
    L5:
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r5 = this.lej.iterator();
    L7:
        if (r5.hasNext() == false) goto L13;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r6 = r5.next();
        if (r6 == null) goto L7;
        if (r6.get() == null) goto L7;
        r6.get().qam(this);
        goto L7
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.InterfaceC0031lej
    public boolean qam(lej r3, int r4, int r5) {
        v();
        this.cd = 200;
        xb r6 = this.rmk;
        if (r6 == null) goto L6;
        r6.removeCallbacks(this.wr);
    L6:
        if (s(r4, r5) == false) goto L9;
        d();
    L9:
        if (this.kk.get() == true) goto L11;
        return true;
    L11:
        this.kk.set(false);
        com.bykv.vk.openvk.qam.qam.qam.lej.qam r7 = new com.bykv.vk.openvk.qam.qam.qam.lej.qam(r4, r5);
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r8 = this.lej.iterator();
    L13:
        if (r8.hasNext() == false) goto L19;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r9 = r8.next();
        if (r9 == null) goto L13;
        if (r9.get() == null) goto L13;
        r9.get().qam(this, r7);
        goto L13
    L19:
        return true;
    }

    @Override // com.bykv.vk.openvk.qam.qam.nf.lej.lej.no
    public void qam(lej r3, int r4, int r5, int r6, int r7) {
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r8 = this.lej.iterator();
    L4:
        if (r8.hasNext() == false) goto L10;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r9 = r8.next();
        if (r9 == null) goto L4;
        if (r9.get() == null) goto L4;
        r9.get().qam(this, r4, r5);
        goto L4
    }

    public void qam(com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam r3) {
        if (r3 == null) goto L11;
        Iterator<WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam>> r4 = this.lej.iterator();
    L6:
        if (r4.hasNext() == false) goto L12;
        WeakReference<com.bykv.vk.openvk.qam.qam.qam.qam.InterfaceC0033qam> r5 = r4.next();
        if (r5 == null) goto L6;
        if (r5.get() != r3) goto L6;
        return;
    L12:
        this.lej.add(new WeakReference(r3));
        return;
    }

    public void qam(int r3) {
        if (qgq() == false) goto L5;
        return;
    L5:
        this.fko = r3;
    }

    public boolean qam(float r10) {
        float r4 = 0.0f;
        if (r10 > 0.0f) goto L29;
        return false;
    L29:
    L18:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SOs5pQ+9cPSQT9JZvhC0IVQ=", 1495);
        vpf.qam("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th);
        return false;
    L6:
        if (this.nih != null) goto L9;
        return false;
    L9:
        if (lej() == true) goto L27;
        return false;
    L27:
        PlaybackParams r5 = this.nih.jdl();     // Catch: Throwable -> L13
    L16:
        if (r5 == null) goto L21;
        r4 = r5.getSpeed();     // Catch: Throwable -> L18
    L21:
        if (r4 == r10) goto L31;
        com.bykv.vk.openvk.qam.qam.qam.nf r6 = new com.bykv.vk.openvk.qam.qam.qam.nf();     // Catch: Throwable -> L18
        r6.b(r10);     // Catch: Throwable -> L18
        this.nih.d(r6);     // Catch: Throwable -> L18
        return true;
    L31:
        return true;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "aN0AkAe1aPeMS85YniayKUv+KIc=", "SOs5pQ+9cPSQT9JZvhC0IVQ=", 1482);     // Catch: Throwable -> L18
        vpf.lej("CSJ_VIDEO_MEDIA", "getPlaybackParams error:" + th.getMessage());     // Catch: Throwable -> L18
        r5 = null;
        goto L16
    }
}

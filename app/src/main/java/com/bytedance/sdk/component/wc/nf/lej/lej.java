package com.bytedance.sdk.component.wc.nf.lej;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.wc.bb;
import com.bytedance.sdk.component.wc.cd;
import com.bytedance.sdk.component.wc.dvi;
import com.bytedance.sdk.component.wc.jgs;
import com.bytedance.sdk.component.wc.nih;
import com.bytedance.sdk.component.wc.qgq;
import com.bytedance.sdk.component.wc.rmk;
import com.bytedance.sdk.component.wc.xi;
import com.tiktok.util.UrlConst;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements xi {
    private com.bytedance.sdk.component.wc.nf as;
    private boolean bb;
    private boolean cd;
    private int dvi;
    private wc ev;
    private int gow;
    private cd hvj;
    private rmk jdl;
    private int jgs;
    private String lej;
    private volatile boolean mug;
    private String nf;
    private qgq nih;
    private Bitmap.Config no;
    private WeakReference<ImageView> oe;
    Future<?> qam;
    private int qgq;
    private boolean qi;
    private final Handler qz;
    private bb rmk;
    private String sh;
    private int sks;
    private ExecutorService szh;
    private com.bytedance.sdk.component.wc.no vpf;
    private ImageView.ScaleType wc;
    private boolean xb;
    private byte[] xg;
    private int xi;
    private int xp;

    public static class nf implements nih {
        private int bb;
        private String cd;
        private bb dvi;
        private cd ev;
        private ImageView.ScaleType jdl;
        private boolean jgs;
        private String lej;
        private boolean mug;
        private ImageView nf;
        private int nih;
        private int no;
        private boolean oe;
        private rmk qam;
        private int qgq;
        private com.bytedance.sdk.component.wc.nf qi;
        private int qz;
        private wc rmk;
        private String sh;
        private ExecutorService vpf;
        private Bitmap.Config wc;
        private int xi;
        private qgq xp;

        public nf(wc r3) {
            this.xi = 1;
            this.nih = 5;
            this.rmk = r3;
        }

        static /* synthetic */ boolean bb(nf r3) {
            return r3.jgs;
        }

        static /* synthetic */ wc cd(nf r3) {
            return r3.rmk;
        }

        static /* synthetic */ String dvi(nf r3) {
            return r3.lej;
        }

        static /* synthetic */ String ev(nf r3) {
            return r3.cd;
        }

        static /* synthetic */ Bitmap.Config jdl(nf r3) {
            return r3.wc;
        }

        static /* synthetic */ com.bytedance.sdk.component.wc.nf jgs(nf r3) {
            return r3.qi;
        }

        static /* synthetic */ ImageView lej(nf r3) {
            return r3.nf;
        }

        static /* synthetic */ boolean mug(nf r3) {
            return r3.mug;
        }

        static /* synthetic */ rmk nf(nf r3) {
            return r3.qam;
        }

        static /* synthetic */ bb nih(nf r3) {
            return r3.dvi;
        }

        static /* synthetic */ int no(nf r3) {
            return r3.qgq;
        }

        static /* synthetic */ boolean oe(nf r3) {
            return r3.oe;
        }

        static /* synthetic */ String qam(nf r3) {
            return r3.sh;
        }

        static /* synthetic */ int qgq(nf r3) {
            return r3.xi;
        }

        static /* synthetic */ qgq qi(nf r3) {
            return r3.xp;
        }

        static /* synthetic */ ExecutorService qz(nf r3) {
            return r3.vpf;
        }

        static /* synthetic */ int rmk(nf r3) {
            return r3.bb;
        }

        static /* synthetic */ ImageView.ScaleType sh(nf r3) {
            return r3.jdl;
        }

        static /* synthetic */ cd vpf(nf r3) {
            return r3.ev;
        }

        static /* synthetic */ int wc(nf r3) {
            return r3.no;
        }

        static /* synthetic */ int xi(nf r3) {
            return r3.nih;
        }

        static /* synthetic */ int xp(nf r3) {
            return r3.qz;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih jdl(int r3) {
            this.bb = r3;
            return this;
        }

        public nih lej(String r3) {
            this.sh = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih nf(int r3) {
            this.qgq = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(String r3) {
            this.lej = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih sh(int r3) {
            this.qz = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih lej(int r3) {
            this.xi = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih nf(String r3) {
            this.cd = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(ImageView.ScaleType r3) {
            this.jdl = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(Bitmap.Config r3) {
            this.wc = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(int r3) {
            this.no = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(bb r3) {
            this.dvi = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(boolean r3) {
            this.mug = r3;
            return this;
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public xi qam(rmk r3, int r4) {
            this.nih = r4;
            return qam(r3);
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public xi qam(rmk r3) {
            this.qam = r3;
            return lej.lej(new lej(this, null));
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public xi qam(ImageView r3) {
            this.nf = r3;
            return lej.lej(new lej(this, null));
        }

        @Override // com.bytedance.sdk.component.wc.nih
        public nih qam(qgq r3) {
            this.xp = r3;
            return this;
        }
    }

    private class qam implements rmk {
        private rmk nf;
        final /* synthetic */ lej qam;

        public qam(lej r3, rmk r4) {
            this.qam = r3;
            this.nf = r4;
        }

        static /* synthetic */ rmk qam(qam r3) {
            return r3.nf;
        }

        @Override // com.bytedance.sdk.component.wc.rmk
        public void qam(final dvi r6) {
            final ImageView r3 = (ImageView) lej.sh(this.qam).get();
            if (r3 != null) goto L5;
        L32:
        L22:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a+8qvA69bsKyT8ZIiQK0bHLjLJIGkGbGhE/FcYUCtC1V6z+iEb1514VY", "VOAegAC/bNST", 620);
        L25:
            if (lej.qgq(this.qam) != 5) goto L28;
            lej.wc(this.qam).postAtFrontOfQueue(new AnonymousClass3(this, r6));
            return;
        L28:
            rmk r4 = this.nf;
            if (r4 == null) goto L34;
            r4.qam(r6);
            return;
        L34:
            return;
        L15:
            if (lej.no(this.qam) == null) goto L25;
            if ((r6.nf() instanceof Bitmap) == false) goto L25;
            Bitmap r5 = lej.no(this.qam).qam((Bitmap) r6.nf());     // Catch: Throwable -> L22
            if (r5 == null) goto L25;
            r6.qam(r5);     // Catch: Throwable -> L22
            goto L25
        L5:
            if (lej.jdl(this.qam) == 3) goto L32;
            if (qam(r3) == false) goto L32;
            Object r7 = r6.nf();
            if ((r7 instanceof Bitmap) == false) goto L12;
            final Bitmap r8 = (Bitmap) r6.nf();
            lej.wc(this.qam).post(new AnonymousClass1(this, r3, r8));
            goto L32
        L12:
            if ((r7 instanceof Drawable) == false) goto L32;
            final Drawable r9 = (Drawable) r6.nf();
            lej.wc(this.qam).post(new AnonymousClass2(this, r9, r3));
            goto L32
        }

        private boolean qam(ImageView r3) {
            if (r3 == null) goto L10;
            Object r4 = r3.getTag(1094453505);
            if (r4 == null) goto L10;
            if (r4.equals(lej.xi(this.qam)) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.bytedance.sdk.component.wc.rmk
        public void qam(final int r3, final String r4, final Throwable r5) {
            if (lej.qgq(this.qam) != 5) goto L6;
            lej.wc(this.qam).post(new AnonymousClass4(this, r3, r4, r5));
            return;
        L6:
            rmk r6 = this.nf;
            if (r6 == null) goto L10;
            r6.qam(r3, r4, r5);
            return;
        }
    }

    /* synthetic */ lej(nf r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ int jdl(lej r3) {
        return r3.dvi;
    }

    static /* synthetic */ xi lej(lej r3) {
        return r3.vpf();
    }

    static /* synthetic */ boolean nf(lej r3) {
        return r3.mug;
    }

    static /* synthetic */ qgq no(lej r3) {
        return r3.nih;
    }

    static /* synthetic */ bb qam(lej r3) {
        return r3.rmk;
    }

    static /* synthetic */ int qgq(lej r3) {
        return r3.xp;
    }

    static /* synthetic */ WeakReference sh(lej r3) {
        return r3.oe;
    }

    private xi vpf() {
        ExecutorService r3 = null;
        if (this.ev != null) goto L10;
        rmk r4 = this.jdl;     // Catch: Exception -> L8
        if (r4 == null) goto L33;
        r4.qam(1005, "not init !", null);     // Catch: Exception -> L8
        return this;
    L33:
        return this;
    L10:
        String r5 = qam();     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r5) == false) goto L14;
        this.jdl.qam(2000, "url is empty", null);     // Catch: Exception -> L8
        return this;
    L14:
        jgs r6 = this.ev.no();     // Catch: Exception -> L8
        if (r5.startsWith("http://") == true) goto L21;
        if (r5.startsWith(UrlConst.HTTPS) == true) goto L21;
        if (r6 == null) goto L21;
        r6.qam(1006, "url is not validate ".concat(r5));     // Catch: Exception -> L8
    L21:
        if (this.szh != null) goto L23;
        r3 = this.ev.wc();     // Catch: Exception -> L8
    L23:
        Runnable r7 = new AnonymousClass1(this);     // Catch: Exception -> L8
        if (this.xb == false) goto L27;
        r7.run();     // Catch: Exception -> L8
        return this;
    L27:
        ExecutorService r8 = this.szh;     // Catch: Exception -> L8
        if (r8 == null) goto L31;
        this.qam = r8.submit(r7);     // Catch: Exception -> L8
        return this;
    L31:
        if (r3 == null) goto L33;
        this.qam = r3.submit(r7);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a+8qvA69bsKyT8ZIiQK0", "Ses8gAavfQ==", 391);
        Log.e("ImageRequest", e.getMessage());
        return this;
    }

    static /* synthetic */ Handler wc(lej r3) {
        return r3.qz;
    }

    static /* synthetic */ String xi(lej r3) {
        return r3.lej;
    }

    public String bb() {
        return qgq() + dvi();
    }

    public com.bytedance.sdk.component.wc.no cd() {
        return this.vpf;
    }

    public int dvi() {
        return this.dvi;
    }

    public byte[] mug() {
        return this.xg;
    }

    public Bitmap.Config nih() {
        return this.no;
    }

    public boolean oe() {
        return this.bb;
    }

    public int qi() {
        return this.jgs;
    }

    public cd qz() {
        return this.hvj;
    }

    public wc rmk() {
        return this.ev;
    }

    public com.bytedance.sdk.component.wc.nf xp() {
        return this.as;
    }

    private lej(nf r3) {
        this.qz = new Handler(Looper.getMainLooper());
        this.bb = true;
        this.xg = null;
        this.nf = nf.qam(r3);
        this.jdl = new qam(this, nf.nf(r3));
        this.oe = new WeakReference(nf.lej(r3));
        this.wc = nf.sh(r3);
        this.no = nf.jdl(r3);
        this.qgq = nf.wc(r3);
        this.xi = nf.no(r3);
        this.dvi = nf.qgq(r3);
        this.xp = nf.xi(r3);
        this.rmk = nf.nih(r3);
        this.as = qam(r3);
        if (TextUtils.isEmpty(nf.dvi(r3)) == true) goto L5;
        nf(nf.dvi(r3));
        qam(nf.dvi(r3));
    L5:
        this.cd = nf.oe(r3);
        this.qi = nf.mug(r3);
        this.ev = nf.cd(r3);
        this.nih = nf.qi(r3);
        this.gow = nf.rmk(r3);
        this.sks = nf.xp(r3);
        this.szh = nf.qz(r3);
        this.xb = nf.bb(r3);
        this.hvj = nf.vpf(r3);
    }

    private com.bytedance.sdk.component.wc.nf qam(nf r3) {
        if (nf.jgs(r3) == null) goto L7;
        return nf.jgs(r3);
    L7:
        if (TextUtils.isEmpty(nf.ev(r3)) == true) goto L11;
        return com.bytedance.sdk.component.wc.nf.lej.qam.nf.qam(new File(nf.ev(r3)));
    L11:
        return com.bytedance.sdk.component.wc.nf.lej.qam.nf.xi();
    }

    public int jdl() {
        return this.gow;
    }

    @Override // com.bytedance.sdk.component.wc.xi
    public int lej() {
        return this.xi;
    }

    public void nf(String r3) {
        WeakReference<ImageView> r4 = this.oe;
        if (r4 != null) goto L5;
    L7:
        this.lej = r3;
        return;
    L5:
        if (r4.get() == null) goto L7;
        this.oe.get().setTag(1094453505, r3);
        goto L7
    }

    public String no() {
        return this.sh;
    }

    public String qgq() {
        return this.lej;
    }

    public int sh() {
        return this.sks;
    }

    public rmk wc() {
        return this.jdl;
    }

    public ImageView.ScaleType xi() {
        return this.wc;
    }

    @Override // com.bytedance.sdk.component.wc.xi
    public int nf() {
        return this.qgq;
    }

    @Override // com.bytedance.sdk.component.wc.xi
    public String qam() {
        return this.nf;
    }

    public void qam(String r3) {
        this.sh = r3;
    }

    public void qam(boolean r3) {
        this.bb = r3;
    }

    public void qam(byte[] r3) {
        this.xg = r3;
    }

    public void qam(int r3) {
        this.jgs = r3;
    }
}

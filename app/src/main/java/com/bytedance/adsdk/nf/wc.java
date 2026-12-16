package com.bytedance.adsdk.nf;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class wc extends ImageView {
    private static final dvi<Throwable> nf = null;
    private static final String qam = "wc";
    private int as;
    private Handler bb;
    private final Set<Object> cd;
    private boolean dvi;
    private int ev;
    private int gow;
    private final Runnable hvj;
    private dvi<Throwable> jdl;
    private com.bytedance.adsdk.nf.lej.lej.lej jgs;
    private final dvi<no> lej;
    private final Set<sh> mug;
    private boolean nih;
    private final xi no;
    private boolean oe;
    private String qgq;
    private mug<no> qi;
    private int qz;
    private no rmk;
    private final dvi<Throwable> sh;
    private int sks;
    private qam ssv;
    private String szh;
    private long vpf;
    private int wc;
    private JSONArray xb;
    private nf xg;
    private int xi;
    private final Handler xp;

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.wc$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[ImageView.ScaleType.values().length];
            qam = r3;
            r3[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            qam[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            qam[ImageView.ScaleType.CENTER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            qam[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    private static class jdl implements dvi<Throwable> {
        private final WeakReference<wc> qam;

        jdl(wc r3) {
            this.qam = new WeakReference(r3);
        }

        @Override // com.bytedance.adsdk.nf.dvi
        public /* bridge */ /* synthetic */ void qam(Throwable r3) {
            qam2(r3);
        }

        /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
        public void qam2(Throwable r3) {
            wc r4 = this.qam.get();
            if (r4 != null) goto L6;
            return;
        L6:
            if (wc.qam(r4) == 0) goto L9;
            r4.setImageResource(wc.qam(r4));
        L9:
            if (wc.nf(r4) != null) goto L11;
            dvi r5 = wc.no();
        L12:
            r5.qam(r3);
            return;
        L11:
            r5 = wc.nf(r4);
            goto L12
        }
    }

    private static class lej extends View.BaseSavedState {
        public static final Parcelable.Creator<lej> CREATOR = null;
        String jdl;
        float lej;
        int nf;
        int no;
        String qam;
        boolean sh;
        int wc;

        static {
            CREATOR = new AnonymousClass1();
        }

        /* synthetic */ lej(Parcel r3, AnonymousClass1 r4) {
            this(r3);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeString(this.qam);
            r3.writeFloat(this.lej);
            r3.writeInt(this.sh ? 1 : 0);
            r3.writeString(this.jdl);
            r3.writeInt(this.wc);
            r3.writeInt(this.no);
        }

        lej(Parcelable r3) {
            super(r3);
        }

        private lej(Parcel r3) {
            super(r3);
            this.qam = r3.readString();
            this.lej = r3.readFloat();
            boolean r4 = true;
            if (r3.readInt() == 1) goto L6;
            r4 = false;
        L6:
            this.sh = r4;
            this.jdl = r3.readString();
            this.wc = r3.readInt();
            this.no = r3.readInt();
        }
    }

    public interface nf {
    }

    public interface qam {
    }

    private static final enum sh extends Enum<sh> {
        public static final sh jdl = null;
        public static final sh lej = null;
        public static final sh nf = null;
        private static final /* synthetic */ sh[] no = null;
        public static final sh qam = null;
        public static final sh sh = null;
        public static final sh wc = null;

        static {
            sh r3 = new sh("SET_ANIMATION", 0);
            qam = r3;
            sh r4 = new sh("SET_PROGRESS", 1);
            nf = r4;
            sh r5 = new sh("SET_REPEAT_MODE", 2);
            lej = r5;
            sh r6 = new sh("SET_REPEAT_COUNT", 3);
            sh = r6;
            sh r7 = new sh("SET_IMAGE_ASSETS", 4);
            jdl = r7;
            sh r8 = new sh("PLAY_OPTION", 5);
            wc = r8;
            no = new sh[]{r3, r4, r5, r6, r7, r8};
        }

        private sh(String r3, int r4) {
            super(r3, r4);
        }

        public static sh valueOf(String r3) {
            return (sh) Enum.valueOf(sh.class, r3);
        }

        public static sh[] values() {
            return (sh[]) no.clone();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.wc$wc, reason: collision with other inner class name */
    private static class C0037wc implements dvi<no> {
        private final WeakReference<wc> qam;

        C0037wc(wc r3) {
            this.qam = new WeakReference(r3);
        }

        @Override // com.bytedance.adsdk.nf.dvi
        public /* bridge */ /* synthetic */ void qam(no r3) {
            qam2(r3);
        }

        /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
        public void qam2(no r3) {
            wc r4 = this.qam.get();
            if (r4 != null) goto L5;
            return;
        L5:
            r4.setComposition(r3);
        }
    }

    static {
        nf = new AnonymousClass1();
    }

    public wc(Context r3) {
        super(r3);
        this.lej = new C0037wc(this);
        this.sh = new jdl(this);
        this.wc = 0;
        this.no = new xi();
        this.nih = false;
        this.dvi = false;
        this.oe = true;
        this.mug = new HashSet();
        this.cd = new HashSet();
        this.xp = new Handler(Looper.getMainLooper());
        this.qz = 0;
        this.vpf = 0;
        this.hvj = new AnonymousClass2(this);
        qgq();
    }

    static /* synthetic */ JSONArray as(wc r3) {
        return r3.xb;
    }

    static /* synthetic */ com.bytedance.adsdk.nf.lej.lej.lej bb(wc r3) {
        return r3.jgs;
    }

    static /* synthetic */ boolean cd(wc r3) {
        return r3.oe;
    }

    static /* synthetic */ String dvi(wc r3) {
        return r3.getPlayDelayedELExpressTimeS();
    }

    static /* synthetic */ String ev(wc r3) {
        return r3.szh;
    }

    private no.qam getGlobalConfig() {
        xi r3 = this.no;
        if (r3 == null) goto L8;
        no r4 = r3.szh();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.dvi();
    L8:
        return null;
    }

    private no.nf getGlobalEvent() {
        xi r3 = this.no;
        if (r3 == null) goto L8;
        no r4 = r3.szh();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.nih();
    L8:
        return null;
    }

    private String getPlayDelayedELExpressTimeS() {
        xi r3 = this.no;
        if (r3 == null) goto L8;
        no r4 = r3.szh();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.xi();
    L8:
        return null;
    }

    static /* synthetic */ int jdl(wc r3) {
        int r4 = r3.qz;
        r3.qz = r4 + 1;
        return r4;
    }

    static /* synthetic */ int jgs(wc r3) {
        return r3.gow;
    }

    static /* synthetic */ void lej(wc r3) {
        r3.cd();
    }

    static /* synthetic */ Handler mug(wc r3) {
        return r3.bb;
    }

    static /* synthetic */ dvi nf(wc r3) {
        return r3.jdl;
    }

    static /* synthetic */ long nih(wc r3) {
        return r3.vpf;
    }

    static /* synthetic */ int no(wc r3) {
        return r3.qz;
    }

    static /* synthetic */ xi oe(wc r3) {
        return r3.no;
    }

    static /* synthetic */ int qam(wc r3) {
        return r3.wc;
    }

    static /* synthetic */ qam qgq(wc r3) {
        return r3.ssv;
    }

    static /* synthetic */ void qi(wc r3) {
        r3.qi();
    }

    static /* synthetic */ int qz(wc r3) {
        int r4 = r3.ev;
        r3.ev = r4 - 1;
        return r4;
    }

    static /* synthetic */ int rmk(wc r3) {
        return r3.ev;
    }

    private void setCompositionTask(mug<no> r3) {
        this.mug.add(sh.qam);
        xp();
        mug();
        this.qi = r3.qam(this.lej).lej(this.sh);
    }

    static /* synthetic */ void sh(wc r3) {
        r3.dvi();
    }

    static /* synthetic */ int vpf(wc r3) {
        return r3.sks;
    }

    static /* synthetic */ no.qam wc(wc r3) {
        return r3.getGlobalConfig();
    }

    static /* synthetic */ nf xi(wc r3) {
        return r3.xg;
    }

    static /* synthetic */ int xp(wc r3) {
        return r3.as;
    }

    public boolean getClipToCompositionBounds() {
        return this.no.lej();
    }

    public no getComposition() {
        return this.rmk;
    }

    public long getDuration() {
        no r3 = this.rmk;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return (long) r3.jdl();
    }

    public int getFrame() {
        return this.no.bb();
    }

    public String getImageAssetsFolder() {
        return this.no.sh();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.no.jdl();
    }

    public float getMaxFrame() {
        return this.no.qi();
    }

    public float getMinFrame() {
        return this.no.cd();
    }

    public qz getPerformanceTracker() {
        return this.no.qgq();
    }

    public float getProgress() {
        return this.no.xg();
    }

    public bb getRenderMode() {
        return this.no.wc();
    }

    public int getRepeatCount() {
        return this.no.jgs();
    }

    public int getRepeatMode() {
        return this.no.vpf();
    }

    public float getSpeed() {
        return this.no.rmk();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable r3 = getDrawable();
        if ((r3 instanceof xi) == true) goto L5;
        return;
    L5:
        if (((xi) r3).wc() != bb.lej) goto L9;
        this.no.invalidateSelf();
        return;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r3) {
        Drawable r4 = getDrawable();
        xi r5 = this.no;
        if (r4 != r5) goto L6;
        super.invalidateDrawable(r5);
        return;
    L6:
        super.invalidateDrawable(r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() == false) goto L5;
        return;
    L5:
        if (this.dvi == false) goto L9;
        this.no.dvi();
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rmk();
        Handler r3 = this.bb;
        if (r3 == null) goto L5;
        r3.removeCallbacksAndMessages(null);
    L5:
        lej();
        nf();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof lej) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        lej r4 = (lej) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        this.qgq = r4.qam;
        Set<sh> r5 = this.mug;
        sh r6 = sh.qam;
        if (r5.contains(r6) == false) goto L9;
    L11:
        this.xi = r4.nf;
        if (this.mug.contains(r6) == true) goto L17;
        int r7 = this.xi;
        if (r7 == 0) goto L17;
        setAnimation(r7);
    L17:
        if (this.mug.contains(sh.nf) == true) goto L20;
        qam(r4.lej, false);
    L20:
        if (this.mug.contains(sh.wc) == true) goto L25;
        if (r4.sh == false) goto L25;
        qam();
    L25:
        if (this.mug.contains(sh.jdl) == true) goto L28;
        setImageAssetsFolder(r4.jdl);
    L28:
        if (this.mug.contains(sh.lej) == true) goto L31;
        setRepeatMode(r4.wc);
    L31:
        if (this.mug.contains(sh.sh) == true) goto L34;
        setRepeatCount(r4.no);
        return;
    L34:
        return;
    L9:
        if (TextUtils.isEmpty(this.qgq) == true) goto L11;
        setAnimation(this.qgq);
        goto L11
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        lej r3 = new lej(super.onSaveInstanceState());
        r3.qam = this.qgq;
        r3.nf = this.xi;
        r3.lej = this.no.xg();
        r3.sh = this.no.as();
        r3.jdl = this.no.sh();
        r3.wc = this.no.vpf();
        r3.no = this.no.jgs();
        return r3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        com.bytedance.adsdk.nf.lej.lej.qam r3 = qam(r6);
        if (r3 == null) goto L36;
        String r4 = r3.xi();
        if ((r3 instanceof com.bytedance.adsdk.nf.lej.lej.nf) == true) goto L7;
        if (r4 != null) goto L15;
    L17:
        nih r5 = qam(r3.jdl());
        if (r5 != null) goto L20;
    L29:
        if (r4 == null) goto L34;
        if (r4.startsWith("CSJNTP") == false) goto L34;
        return false;
    L34:
        return super.onTouchEvent(r6);
    L20:
        if (r6.getAction() != 1) goto L29;
        qam(r4, r5.jdl(), r5.no());
        int[][] r7 = r5.wc();
        if (r7 == null) goto L25;
        qam(r7);
        goto L29
    L25:
        if (getGlobalEvent() == null) goto L29;
        int[][] r8 = getGlobalEvent().nf;
        if (r8 == null) goto L29;
        qam(r8);
        goto L29
    L15:
        if (r4.startsWith("CSJCLOSE") == false) goto L17;
        rmk();
        goto L17
    L7:
        if (getGlobalConfig() == null) goto L12;
        if (getGlobalConfig().qam != 1) goto L12;
        return false;
    L12:
        return super.onTouchEvent(r6);
    L36:
        if (getGlobalConfig() == null) goto L41;
        if (getGlobalConfig().qam != 1) goto L41;
        return false;
    L41:
        return super.onTouchEvent(r6);
    }

    public void setAnimation(int r3) {
        this.xi = r3;
        this.qgq = null;
        setCompositionTask(qam(r3));
    }

    public void setAnimationFromJson(String r3) {
        qam(r3, null);
    }

    public void setAnimationFromUrl(String r3) {
        if (this.oe == false) goto L5;
        mug<no> r4 = qgq.qam(getContext(), r3);
    L6:
        setCompositionTask(r4);
        return;
    L5:
        r4 = qgq.qam(getContext(), r3, null);
        goto L6
    }

    public void setApplyingOpacityToLayersEnabled(boolean r3) {
        this.no.jdl(r3);
    }

    public void setCacheComposition(boolean r3) {
        this.oe = r3;
    }

    public void setClipToCompositionBounds(boolean r3) {
        this.no.qam(r3);
    }

    public void setComposition(no r4) {
        if (com.bytedance.adsdk.nf.jdl.qam == false) goto L5;
        Log.v(qam, "Set Composition \n".concat(String.valueOf(r4)));
    L5:
        this.no.setCallback(this);
        this.rmk = r4;
        this.nih = true;
        boolean r5 = this.no.qam(r4, getContext().getApplicationContext());
        this.nih = false;
        if (getDrawable() != this.no) goto L9;
        if (r5 == true) goto L9;
        return;
    L9:
        if (r5 == true) goto L11;
        qz();
    L11:
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        Iterator<Object> r6 = this.cd.iterator();
    L13:
        if (r6.hasNext() == false) goto L17;
        r6.next();
        goto L13
    }

    public void setDefaultFontFileExtension(String r3) {
        this.no.no(r3);
    }

    public void setFailureListener(dvi<Throwable> r3) {
        this.jdl = r3;
    }

    public void setFallbackResource(int r3) {
        this.wc = r3;
    }

    public void setFontAssetDelegate(com.bytedance.adsdk.nf.lej r3) {
        this.no.qam(r3);
    }

    public void setFontMap(Map<String, Typeface> r3) {
        this.no.qam(r3);
    }

    public void setFrame(int r3) {
        this.no.lej(r3);
    }

    public void setIgnoreDisabledSystemAnimations(boolean r3) {
        this.no.no(r3);
    }

    public void setImageAssetDelegate(com.bytedance.adsdk.nf.sh r3) {
        this.no.qam(r3);
    }

    public void setImageAssetsFolder(String r3) {
        this.no.qam(r3);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r3) {
        mug();
        super.setImageBitmap(r3);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r3) {
        mug();
        super.setImageDrawable(r3);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r3) {
        mug();
        super.setImageResource(r3);
    }

    public void setLottieAnimListener(qam r3) {
        this.ssv = r3;
    }

    public void setLottieClicklistener(nf r3) {
        this.xg = r3;
    }

    public void setMaintainOriginalImageBounds(boolean r3) {
        this.no.nf(r3);
    }

    public void setMaxFrame(int r3) {
        this.no.nf(r3);
    }

    public void setMaxProgress(float r3) {
        this.no.nf(r3);
    }

    public void setMinAndMaxFrame(String r3) {
        this.no.sh(r3);
    }

    public void setMinFrame(int r3) {
        this.no.qam(r3);
    }

    public void setMinProgress(float r3) {
        this.no.qam(r3);
    }

    public void setOutlineMasksAndMattes(boolean r3) {
        this.no.sh(r3);
    }

    public void setPerformanceTrackingEnabled(boolean r3) {
        this.no.lej(r3);
    }

    public void setProgress(float r3) {
        qam(r3, true);
    }

    public void setRenderMode(bb r3) {
        this.no.qam(r3);
    }

    public void setRepeatCount(int r3) {
        this.mug.add(sh.sh);
        this.no.jdl(r3);
    }

    public void setRepeatMode(int r3) {
        this.mug.add(sh.lej);
        this.no.sh(r3);
    }

    public void setSafeMode(boolean r3) {
        this.no.wc(r3);
    }

    public void setSpeed(float r3) {
        this.no.lej(r3);
    }

    public void setTextDelegate(vpf r3) {
        this.no.qam(r3);
    }

    public void setUseCompositionFrameRate(boolean r3) {
        this.no.qgq(r3);
    }

    public void setView(View r3) {
        this.no.qam(r3);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable r3) {
        if (this.nih == true) goto L10;
        xi r4 = this.no;
        if (r3 != r4) goto L10;
        if (r4.ev() == false) goto L10;
        wc();
    L16:
        super.unscheduleDrawable(r3);
        return;
    L10:
        if (this.nih == true) goto L16;
        if ((r3 instanceof xi) == false) goto L16;
        xi r5 = (xi) r3;
        if (r5.ev() == false) goto L16;
        r5.hvj();
        goto L16
    }

    private void cd() {
        if (this.rmk == null) goto L36;
        xi r3 = this.no;
        if (r3 == null) goto L37;
        vpf r4 = r3.sks();
        no.lej r5 = this.rmk.qgq();
        if (r5 == null) goto L38;
        if (r4 == null) goto L39;
        final int r6 = r5.qam;
        if (r6 >= 0) goto L13;
        Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(r6)));
        return;
    L13:
        int[] r7 = r5.jdl;
        final int r8 = -1;
        if (r7 != null) goto L16;
    L18:
        int r9 = -1;
        int r10 = -1;
    L19:
        String r11 = r4.qam(r5.lej);
        String r12 = r4.qam(r5.sh);
        final int r13 = Integer.parseInt(r11);     // Catch: NumberFormatException -> L23
        r8 = Integer.parseInt(r12);     // Catch: NumberFormatException -> L31
    L24:
        Log.i("TMe", "--==--- prepare timer, startS: " + r13 + ", lenS: " + r8);
        if (TextUtils.isEmpty(r5.nf) == true) goto L29;
        Log.i("TMe", "--==--- timer, id:" + r5.nf);
        com.bytedance.adsdk.nf.lej.lej.lej r14 = lej(r5.nf);
        if (r14 == null) goto L40;
        Log.i("TMe", "--==--- timer success");
        this.szh = r5.wc;
        this.xb = r5.no;
        this.jgs = r14;
        this.ev = r13;
        this.as = r13 - r8;
        this.sks = r10;
        this.gow = r9;
        StringBuilder r15 = new StringBuilder();
        r15.append(this.ev);
        r14.qam(r15.toString());
        qam(new AnonymousClass11(this, r6, r13, r8));
        return;
    L40:
        return;
    L29:
        Log.i("TMe", "--==--- timer fail, id is invalid: " + r5.nf);
        return;
    L23:
        r13 = -1;
        goto L24
    L16:
        if (r7.length < 2) goto L18;
        r10 = r7[0];
        r9 = r7[1];
        goto L19
    L39:
        return;
    L38:
        return;
    L37:
        return;
    }

    private void dvi() {
        final no.qam r3 = getGlobalConfig();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.jdl > 0) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r3.wc) == true) goto L9;
    L10:
        int r4 = r3.jdl;
        if (r4 <= getMaxFrame()) goto L13;
        r4 = (int) getMaxFrame();
    L13:
        final float r5 = r4 / getMaxFrame();
        qam(new AnonymousClass6(this, r5, r3));
        return;
    L9:
        if (r3.no != null) goto L10;
    }

    private void lej(Matrix r3, float r4, float r5, float r6, float r7) {
        r3.postTranslate((r4 - r6) / 2.0f, (r5 - r7) / 2.0f);
    }

    private void mug() {
        mug<no> r3 = this.qi;
        if (r3 == null) goto L6;
        r3.nf(this.lej);
        this.qi.sh(this.sh);
        return;
    }

    private void nf(RectF r8, RectF r9) {
        float r3 = getWidth();
        float r4 = getHeight();
        float r5 = this.no.getBounds().width();
        float r6 = this.no.getBounds().height();
        if (r3 != 0.0f) goto L5;
        return;
    L5:
        if (r4 != 0.0f) goto L7;
        return;
    L7:
        if (r5 != 0.0f) goto L9;
        return;
    L9:
        if (r6 == 0.0f) goto L29;
        Matrix r7 = new Matrix();
        int r10 = AnonymousClass3.qam[getScaleType().ordinal()];
        if (r10 != 1) goto L14;
        qam(r7, r3, r4, r5, r6);
    L24:
        r7.mapRect(r8, r9);
        return;
    L14:
        if (r10 != 2) goto L16;
        nf(r7, r3, r4, r5, r6);
        goto L24
    L16:
        if (r10 != 3) goto L18;
        lej(r7, r3, r4, r5, r6);
        goto L24
    L18:
        if (r10 != 4) goto L24;
        sh(r7, r3, r4, r5, r6);
        goto L24
    }

    private void nih() {
        qam(new AnonymousClass5(this));
    }

    static /* synthetic */ dvi no() {
        return nf;
    }

    private void oe() {
        qam(new AnonymousClass7(this));
    }

    static /* synthetic */ Handler qam(wc r3, Handler r4) {
        r3.bb = r4;
        return r4;
    }

    private void qgq() {
        boolean r3 = false;
        setSaveEnabled(false);
        this.oe = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        qam(0.0f, false);
        qam(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        xi r4 = this.no;
        if (com.bytedance.adsdk.nf.wc.wc.qam(getContext()) == 0.0f) goto L5;
        r3 = true;
    L5:
        r4.qam(Boolean.valueOf(r3));
        xi();
        nih();
        oe();
    }

    private void qi() {
        this.xp.postDelayed(this.hvj, 1000);
    }

    private void qz() {
        boolean r3 = sh();
        setImageDrawable(null);
        setImageDrawable(this.no);
        if (r3 == false) goto L6;
        this.no.mug();
        return;
    }

    private void rmk() {
        this.xp.removeCallbacksAndMessages(null);
    }

    private void sh(Matrix r5, float r6, float r7, float r8, float r9) {
        if (r8 >= r6) goto L14;
        if (r9 >= r7) goto L14;
        if ((r8 / r9) < (r6 / r7)) goto L11;
        float r10 = r6 / r8;
        r5.preScale(r10, r10);
        r5.postTranslate(0.0f, (r7 - (r9 * r10)) / 2.0f);
        return;
    L11:
        float r11 = r7 / r9;
        r5.preScale(r11, r11);
        r5.postTranslate((r6 - (r8 * r11)) / 2.0f, 0.0f);
        return;
    L14:
        if ((r8 / r9) < (r6 / r7)) goto L17;
        float r12 = r6 / r8;
        r5.preScale(r12, r12);
        r5.postTranslate(0.0f, (r7 - (r9 * r12)) / 2.0f);
        return;
    L17:
        float r13 = r7 / r9;
        r5.preScale(r13, r13);
        r5.postTranslate((r6 - (r8 * r13)) / 2.0f, 0.0f);
    }

    private void xi() {
        qam(new AnonymousClass4(this));
    }

    private void xp() {
        this.rmk = null;
        this.no.nih();
    }

    public void jdl() {
        this.mug.add(sh.wc);
        this.no.xb();
    }

    public void setMaxFrame(String r3) {
        this.no.lej(r3);
    }

    public void setMinFrame(String r3) {
        this.no.nf(r3);
    }

    public void wc() {
        this.dvi = false;
        this.no.hvj();
    }

    private com.bytedance.adsdk.nf.lej.lej.lej lej(String r3) {
        xi r4 = this.no;
        if (r4 != null) goto L5;
        return null;
    L5:
        com.bytedance.adsdk.nf.lej.lej.nf r5 = r4.nf();
        if (r5 != null) goto L9;
        return null;
    L9:
        return qam(r5, r3);
    }

    static /* synthetic */ void qam(wc r3, long r4) {
        r3.qam(r4);
    }

    private void qam(long r4) {
        no.qam r3 = getGlobalConfig();
        if (this.ssv == null) goto L12;
        HashMap r5 = new HashMap();
        r5.put(TypedValues.TransitionType.S_DURATION, Long.valueOf(r4));
        if (r3 == null) goto L13;
        Map<String, Object> r6 = r3.nf;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.isEmpty() == true) goto L15;
        r5.putAll(r3.nf);
        return;
    L15:
        return;
    L13:
        return;
    }

    public void setAnimation(String r3) {
        this.qgq = r3;
        this.xi = 0;
        setCompositionTask(nf(r3));
    }

    public void lej() {
        this.no.qz();
    }

    private nih qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        xi r4 = this.no;
        if (r4 == null) goto L13;
        no r5 = r4.szh();
        if (r5 == null) goto L13;
        Map<String, nih> r6 = r5.rmk();
        if (r6 == null) goto L13;
        return r6.get(r3);
    L13:
        return null;
    }

    public boolean sh() {
        return this.no.ev();
    }

    private void nf(Matrix r4, float r5, float r6, float r7, float r8) {
        if (r7 >= r5) goto L10;
        if (r8 >= r6) goto L10;
        r4.postTranslate((r5 - r7) / 2.0f, (r6 - r8) / 2.0f);
        return;
    L10:
        if ((r7 / r8) < (r5 / r6)) goto L13;
        float r9 = r5 / r7;
        r4.preScale(r9, r9);
        r4.postTranslate(0.0f, (r6 - (r8 * r9)) / 2.0f);
        return;
    L13:
        float r10 = r6 / r8;
        r4.preScale(r10, r10);
        r4.postTranslate((r5 - (r7 * r10)) / 2.0f, 0.0f);
    }

    private void qam(int[][] r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length != 0) goto L13;
        return;
    L13:
        int[] r6 = r5[0];     // Catch: Throwable -> L12
        int r3 = r6[0];     // Catch: Throwable -> L12
        final int r7 = r6[1];     // Catch: Throwable -> L12
        if (r3 < 0) goto L16;
        if (r7 < 0) goto L17;
        Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(r3)));     // Catch: Throwable -> L12
        rmk();     // Catch: Throwable -> L12
        qam();     // Catch: Throwable -> L12
        setFrame(r3);     // Catch: Throwable -> L12
        qam(new AnonymousClass8(this, r7));     // Catch: Throwable -> L12
        return;
    L17:
        return;
    L16:
        return;
    }

    private mug<no> nf(final String r3) {
        if (isInEditMode() == false) goto L7;
        return new mug(new AnonymousClass10(this, r3), true);
    L7:
        if (this.oe == false) goto L11;
        return qgq.nf(getContext(), r3);
    L11:
        return qgq.nf(getContext(), r3, null);
    }

    public void nf(ValueAnimator.AnimatorUpdateListener r3) {
        this.no.nf(r3);
    }

    private void qam(String r3, String r4, JSONArray r5) {
        no.nf r6 = getGlobalEvent();
        if (r6 == null) goto L17;
        if (r3 == null) goto L17;
        if (TextUtils.isEmpty(r4) == true) goto L8;
    L10:
        if (r5 == null) goto L14;
        if (r5.length() > 0) goto L17;
    L14:
        if (r3.contains("CSJLELNO") == true) goto L17;
        r5 = r6.lej;
        goto L17
    L8:
        if (r3.contains("CSJNO") == true) goto L10;
        r4 = r6.qam;
    L17:
        if (TextUtils.isEmpty(r4) == false) goto L21;
        if (r5 == null) goto L22;
        r5.length();
        return;
    L22:
        return;
    }

    public void nf() {
        this.no.xp();
    }

    public void nf(Animator.AnimatorListener r3) {
        this.no.nf(r3);
    }

    private com.bytedance.adsdk.nf.lej.lej.qam qam(MotionEvent r3) {
        xi r4 = this.no;
        if (r4 != null) goto L5;
        return null;
    L5:
        com.bytedance.adsdk.nf.lej.lej.nf r5 = r4.nf();
        if (r5 != null) goto L9;
        return null;
    L9:
        return qam(r5, r3);
    }

    private com.bytedance.adsdk.nf.lej.lej.qam qam(com.bytedance.adsdk.nf.lej.lej.nf r6, MotionEvent r7) {
        Iterator<com.bytedance.adsdk.nf.lej.lej.qam> r8 = r6.oe().iterator();
    L4:
        if (r8.hasNext() == false) goto L33;
        com.bytedance.adsdk.nf.lej.lej.qam r3 = r8.next();
        if ((r3 instanceof com.bytedance.adsdk.nf.lej.lej.nf) == true) goto L8;
        if (r3.qgq() == false) goto L4;
        if (r3.wc() <= 0.0f) goto L4;
        RectF r4 = new RectF();
        xi r5 = this.no;
        if (r5 != null) goto L25;
    L29:
        RectF r9 = new RectF();
        r3.qam(r9, r3.sh(), true);
        nf(r4, r9);
    L31:
        if (qam(r7, r4) == false) goto L4;
        return r3;
    L25:
        if (r5.no() == false) goto L29;
        r3.qam(r4, r3.sh(), true);
        RectF r10 = this.no.ssv();
        if (r10 == null) goto L31;
        qam(r4, r10);
        goto L31
    L8:
        if (r3.qgq() == false) goto L4;
        if (r3.wc() <= 0.0f) goto L4;
        RectF r11 = new RectF();
        r3.qam(r11, r3.sh(), true);
        if (r11.width() < 3.0f) goto L4;
        if (r11.height() < 3.0f) goto L4;
        com.bytedance.adsdk.nf.lej.lej.qam r12 = qam((com.bytedance.adsdk.nf.lej.lej.nf) r3, r7);
        if (r12 == null) goto L4;
        return r12;
    L33:
        return null;
    }

    private boolean qam(MotionEvent r4, RectF r5) {
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        float r3 = r4.getX();
        float r6 = r4.getY();
        if (r3 < r5.left) goto L16;
        if (r3 > r5.right) goto L16;
        if (r6 < r5.top) goto L16;
        if (r6 > r5.bottom) goto L16;
        return true;
    L16:
        return false;
    }

    private void qam(RectF r8, RectF r9) {
        float r3 = getWidth();
        float r4 = getHeight();
        float r5 = r9.width();
        float r6 = r9.height();
        if (r3 != 0.0f) goto L5;
        return;
    L5:
        if (r4 != 0.0f) goto L7;
        return;
    L7:
        if (r5 != 0.0f) goto L9;
        return;
    L9:
        if (r6 == 0.0f) goto L29;
        Matrix r7 = new Matrix();
        int r10 = AnonymousClass3.qam[getScaleType().ordinal()];
        if (r10 != 1) goto L14;
        qam(r7, r3, r4, r5, r6);
    L24:
        r7.mapRect(r8);
        return;
    L14:
        if (r10 != 2) goto L16;
        nf(r7, r3, r4, r5, r6);
        goto L24
    L16:
        if (r10 != 3) goto L18;
        lej(r7, r3, r4, r5, r6);
        goto L24
    L18:
        if (r10 != 4) goto L24;
        sh(r7, r3, r4, r5, r6);
        goto L24
    }

    private void qam(Matrix r4, float r5, float r6, float r7, float r8) {
        if ((r7 / r8) < (r5 / r6)) goto L6;
        float r9 = r6 / r8;
        r4.preScale(r9, r9);
        r4.postTranslate(-(((r7 * r9) - r5) / 2.0f), 0.0f);
        return;
    L6:
        float r10 = r5 / r7;
        r4.preScale(r10, r10);
        r4.postTranslate(0.0f, -(((r8 * r10) - r6) / 2.0f));
    }

    public void qam(boolean r3, Context r4) {
        this.no.qam(r3, r4);
    }

    private mug<no> qam(final int r3) {
        if (isInEditMode() == false) goto L7;
        return new mug(new AnonymousClass9(this, r3), true);
    L7:
        if (this.oe == false) goto L11;
        return qgq.qam(getContext(), r3);
    L11:
        return qgq.qam(getContext(), r3, null);
    }

    public void qam(String r3, String r4) {
        qam(new ByteArrayInputStream(r3.getBytes()), r4);
    }

    public void qam(InputStream r3, String r4) {
        setCompositionTask(qgq.qam(r3, r4));
    }

    private com.bytedance.adsdk.nf.lej.lej.lej qam(com.bytedance.adsdk.nf.lej.lej.nf r3, String r4) {
        Iterator<com.bytedance.adsdk.nf.lej.lej.qam> r5 = r3.oe().iterator();
    L4:
        if (r5.hasNext() == false) goto L16;
        com.bytedance.adsdk.nf.lej.lej.qam r6 = r5.next();
        if ((r6 instanceof com.bytedance.adsdk.nf.lej.lej.nf) == true) goto L7;
        if (TextUtils.equals(r4, r6.xi()) == false) goto L4;
        if ((r6 instanceof com.bytedance.adsdk.nf.lej.lej.lej) == false) goto L4;
        return (com.bytedance.adsdk.nf.lej.lej.lej) r6;
    L7:
        com.bytedance.adsdk.nf.lej.lej.lej r7 = qam((com.bytedance.adsdk.nf.lej.lej.nf) r6, r4);
        if (r7 == null) goto L4;
        return r7;
    L16:
        return null;
    }

    public void qam() {
        if (this.vpf != 0) goto L5;
        this.vpf = SystemClock.elapsedRealtime();
    L5:
        this.mug.add(sh.wc);
        this.no.dvi();
    }

    public void qam(ValueAnimator.AnimatorUpdateListener r3) {
        this.no.qam(r3);
    }

    public void qam(Animator.AnimatorListener r3) {
        this.no.qam(r3);
    }

    public void qam(boolean r3) {
        xi r4 = this.no;
        if (r3 == false) goto L5;
        int r5 = -1;
    L6:
        r4.jdl(r5);
        return;
    L5:
        r5 = 0;
        goto L6
    }

    public Bitmap qam(String r3, Bitmap r4) {
        return this.no.qam(r3, r4);
    }

    private void qam(float r3, boolean r4) {
        if (r4 == false) goto L4;
        this.mug.add(sh.nf);
    L4:
        this.no.sh(r3);
    }
}

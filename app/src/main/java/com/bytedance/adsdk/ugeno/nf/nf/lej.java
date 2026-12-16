package com.bytedance.adsdk.ugeno.nf.nf;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes2.dex */
public final class lej {
    private final View.OnAttachStateChangeListener cd;
    private final View.OnLayoutChangeListener dvi;
    private View jdl;
    private jdl lej;
    private final ViewTreeObserver.OnWindowFocusChangeListener mug;
    private nf nf;
    private final Rect nih;
    private boolean no;
    private final ViewTreeObserver.OnScrollChangedListener oe;
    private final Context qam;
    private boolean qgq;
    private Application qi;
    private final Application.ActivityLifecycleCallbacks rmk;
    private com.bytedance.adsdk.ugeno.nf.nf.qam sh;
    private boolean wc;
    private boolean xi;

    private static abstract class qam implements Application.ActivityLifecycleCallbacks {
        private qam() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r3, Bundle r4) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r3) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity r3) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r3) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity r3) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity r3) {
        }

        /* synthetic */ qam(AnonymousClass1 r3) {
            this();
        }
    }

    public lej(Context r3) {
        this.qgq = true;
        this.nih = new Rect();
        this.dvi = new AnonymousClass1(this);
        this.oe = new AnonymousClass2(this);
        this.mug = new AnonymousClass3(this);
        this.cd = new AnonymousClass4(this);
        this.rmk = new AnonymousClass5(this);
        if (r3 == null) goto L5;
        Context r4 = r3.getApplicationContext();
    L6:
        this.qam = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }

    private void cd() {
        com.bytedance.adsdk.ugeno.nf.nf.qam r3 = this.sh;
        if (r3 == null) goto L5;
        r3.nf();
    L5:
        jdl r4 = this.lej;
        if (r4 == null) goto L8;
        r4.wc();
        this.lej = null;
    L8:
        this.sh = null;
    }

    private void dvi() {
        View r3 = this.jdl;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.xi == false) goto L10;
        r3.removeOnLayoutChangeListener(this.dvi);
        this.jdl.removeOnAttachStateChangeListener(this.cd);
        this.xi = false;
        return;
    }

    static /* synthetic */ Activity jdl(lej r3) {
        return r3.rmk();
    }

    static /* synthetic */ void lej(lej r3) {
        r3.jdl();
    }

    private void mug() {
        if (this.jdl != null) goto L5;
        return;
    L5:
        if (this.sh != null) goto L7;
        return;
    L7:
        if (qi() == false) goto L12;
        this.jdl.getOverlay().remove(this.sh);
        return;
    }

    static /* synthetic */ void nf(lej r3) {
        r3.qgq();
    }

    private void nih() {
        View r3 = this.jdl;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.xi == true) goto L10;
        r3.addOnLayoutChangeListener(this.dvi);
        this.jdl.addOnAttachStateChangeListener(this.cd);
        this.xi = true;
        return;
    }

    private boolean no() {
        if (this.wc == false) goto L31;
        View r3 = this.jdl;
        if (r3 == null) goto L31;
        if (this.qgq == false) goto L31;
        if (r3.getVisibility() == 0) goto L13;
        return false;
    L13:
        if (this.jdl.getWindowVisibility() == 0) goto L16;
        return false;
    L16:
        if (this.jdl.getWidth() <= 0) goto L31;
        if (this.jdl.getHeight() <= 0) goto L31;
        if (this.jdl.getAlpha() > 0.0f) goto L24;
        return false;
    L24:
        if (this.jdl.getGlobalVisibleRect(this.nih) == true) goto L27;
        return false;
    L27:
        if (this.nih.width() <= 1) goto L31;
        if (this.nih.height() <= 1) goto L31;
        return true;
    L31:
        return false;
    }

    private void oe() {
        if (this.jdl != null) goto L5;
        return;
    L5:
        if (this.nf != null) goto L7;
        return;
    L7:
        if (qi() == false) goto L20;
        xi();
        if (this.sh != null) goto L12;
        this.sh = new com.bytedance.adsdk.ugeno.nf.nf.qam(this.lej);
    L12:
        int r3 = this.jdl.getWidth();
        int r4 = this.jdl.getHeight();
        if (r3 <= 0) goto L16;
        if (r4 <= 0) goto L16;
        this.sh.setBounds(0, 0, r3, r4);
    L16:
        this.jdl.getOverlay().add(this.sh);
        return;
    }

    static /* synthetic */ com.bytedance.adsdk.ugeno.nf.nf.qam qam(lej r3) {
        return r3.sh;
    }

    private void qgq() {
        qam(no());
    }

    private static boolean qi() {
        return true;
    }

    private void qz() {
        Application r3 = this.qi;
        if (r3 == null) goto L6;
        r3.unregisterActivityLifecycleCallbacks(this.rmk);
        this.qi = null;
        return;
    }

    private Activity rmk() {
        View r3 = this.jdl;
        if (r3 != null) goto L7;
        return null;
    L7:
        return qam(r3.getContext());
    }

    static /* synthetic */ void sh(lej r3) {
        r3.wc();
    }

    private void wc() {
        View r3 = this.jdl;
        if (r3 != null) goto L7;
        this.wc = false;
        this.no = false;
        qz();
        this.xi = false;
        return;
    L7:
        if (this.wc == false) goto L16;
        this.wc = false;
        ViewTreeObserver r4 = r3.getViewTreeObserver();
        if (r4 != null) goto L11;
    L15:
        qam(false);
        mug();
        goto L16
    L11:
        if (r4.isAlive() == false) goto L15;
        r4.removeOnScrollChangedListener(this.oe);
        ViewTreeObserver.OnWindowFocusChangeListener r5 = this.mug;
        if (r5 == null) goto L15;
        r4.removeOnWindowFocusChangeListener(r5);
    L16:
        dvi();
        qz();
    }

    private void xi() {
        nf r3 = this.nf;
        if (r3 != null) goto L6;
        return;
    L6:
        if (this.lej != null) goto L8;
        this.lej = new jdl(r3);
    L8:
        View r4 = this.jdl;
        if (r4 == null) goto L12;
        this.lej.qam(r4.getWidth(), this.jdl.getHeight());
        return;
    }

    private void xp() {
        if (this.qi != null) goto L13;
        Activity r3 = rmk();
        if (r3 == null) goto L14;
        Application r4 = r3.getApplication();
        if (r4 != null) goto L11;
        return;
    L11:
        this.qi = r4;
        r4.registerActivityLifecycleCallbacks(this.rmk);
        return;
    L14:
        return;
    }

    private void jdl() {
        if (this.wc == false) goto L5;
        return;
    L5:
        if (this.jdl != null) goto L7;
        return;
    L7:
        if (this.nf != null) goto L9;
        return;
    L9:
        if (qi() == false) goto L23;
        nih();
        this.wc = true;
        oe();
        ViewTreeObserver r3 = this.jdl.getViewTreeObserver();
        if (r3 != null) goto L14;
    L18:
        xp();
        qgq();
        return;
    L14:
        if (r3.isAlive() == false) goto L18;
        r3.addOnScrollChangedListener(this.oe);
        ViewTreeObserver.OnWindowFocusChangeListener r4 = this.mug;
        if (r4 == null) goto L18;
        r3.addOnWindowFocusChangeListener(r4);
        goto L18
    }

    static /* synthetic */ boolean qam(lej r3, boolean r4) {
        r3.qgq = r4;
        return r4;
    }

    public void lej() {
        jdl();
    }

    public void nf() {
        wc();
        this.jdl = null;
        cd();
    }

    public void sh() {
        wc();
    }

    public void qam(String r3) {
        nf r4 = nf.qam(this.qam, r3);
        if (r4 == null) goto L22;
        if (r4.lej() == false) goto L22;
        if (this.nf == r4) goto L28;
        mug();
        cd();
        this.nf = r4;
        if (this.wc == true) goto L13;
        return;
    L13:
        if (this.jdl == null) goto L26;
        oe();
        boolean r5 = this.no;
        boolean r6 = false;
        this.no = false;
        if (r5 == false) goto L17;
    L18:
        r6 = true;
    L19:
        qam(r6);
        return;
    L17:
        if (no() == false) goto L19;
    L26:
        return;
    L28:
        return;
    L22:
        if (this.nf == null) goto L27;
        mug();
        cd();
        this.nf = null;
        return;
    }

    public boolean qam() {
        if (this.nf == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void qam(View r3) {
        if (this.jdl == r3) goto L19;
        nf();
        this.jdl = r3;
        if (r3 != null) goto L8;
        return;
    L8:
        if (this.nf != null) goto L10;
        return;
    L10:
        if (qi() == false) goto L20;
        nih();
        if (this.jdl.getWindowToken() == null) goto L18;
        jdl();
        return;
    L18:
        return;
    L20:
        return;
    }

    private void qam(boolean r3) {
        if (this.no == r3) goto L23;
        this.no = r3;
        if (r3 == false) goto L14;
        xi();
        jdl r4 = this.lej;
        if (r4 == null) goto L10;
        r4.sh();
    L10:
        com.bytedance.adsdk.ugeno.nf.nf.qam r5 = this.sh;
        if (r5 == null) goto L21;
        r5.qam();
        return;
    L21:
        return;
    L14:
        com.bytedance.adsdk.ugeno.nf.nf.qam r6 = this.sh;
        if (r6 == null) goto L17;
        r6.nf();
    L17:
        jdl r7 = this.lej;
        if (r7 == null) goto L22;
        r7.jdl();
        return;
    L22:
        return;
    }

    private static Activity qam(Context r3) {
    L3:
        if ((r3 instanceof ContextWrapper) == false) goto L11;
        if ((r3 instanceof Activity) == true) goto L7;
        Context r4 = ((ContextWrapper) r3).getBaseContext();
        if (r4 == r3) goto L16;
        r3 = r4;
        goto L3
    L16:
        return null;
    L7:
        return (Activity) r3;
    L11:
        return null;
    }
}

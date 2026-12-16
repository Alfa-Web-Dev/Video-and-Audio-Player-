package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ouv;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sh implements ouv {
    public View lej;
    com.bytedance.sdk.component.adexpress.dynamic.sh.qam nf;
    public List<ObjectAnimator> qam;
    private Set<ScheduledFuture<?>> sh;

    public class qam implements Runnable {
        final /* synthetic */ sh lej;
        ScheduledFuture<?> nf;
        ObjectAnimator qam;

        qam(sh r3, ObjectAnimator r4) {
            this.lej = r3;
            this.qam = r4;
        }

        public void qam(ScheduledFuture<?> r3) {
            this.nf = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej() == null) goto L8;
            com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().lej().post(new AnonymousClass1(this));
            if (this.nf == null) goto L9;
            sh.qam(this.lej).remove(this.nf);
            return;
        L9:
            return;
        }
    }

    public sh(View r3, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r4) {
        this.lej = r3;
        this.nf = r4;
        this.sh = new HashSet();
        this.qam = qam();
    }

    static /* synthetic */ Set qam(sh r3) {
        return r3.sh;
    }

    public void lej() {
        List<ObjectAnimator> r3 = this.qam;
        if (r3 == null) goto L11;
        Iterator<ObjectAnimator> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L17;
        final ObjectAnimator r5 = r4.next();
        r5.start();
        if (this.nf.xp() <= 0.0d) goto L7;
        r5.addListener(new AnonymousClass1(this, r5));
        goto L7
    L17:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ouv
    public void nf() {
        List<ObjectAnimator> r3 = this.qam;
        if (r3 == null) goto L13;
        Iterator<ObjectAnimator> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        ObjectAnimator r5 = r4.next();
        r5.cancel();
        r5.removeAllUpdateListeners();
        goto L7
    L9:
        Iterator<ScheduledFuture<?>> r6 = this.sh.iterator();
    L11:
        if (r6.hasNext() == false) goto L16;
        r6.next().cancel(true);
        goto L11
    L16:
        return;
    }

    abstract List<ObjectAnimator> qam();

    ObjectAnimator qam(final ObjectAnimator r5) {
        r5.setStartDelay((long) (this.nf.cd() * 1000.0d));
        if (this.nf.qi() <= 0) goto L5;
        r5.setRepeatCount(this.nf.qi() - 1);
    L7:
        if ("normal".equals(this.nf.rmk()) == true) goto L16;
        if ("alternate".equals(this.nf.rmk()) == false) goto L11;
    L14:
        r5.setRepeatMode(2);
        goto L16
    L11:
        if ("alternate-reverse".equals(this.nf.rmk()) == true) goto L14;
        r5.setRepeatMode(1);
    L16:
        if ("ease-in-out".equals(this.nf.mug()) == false) goto L19;
        r5.setInterpolator(new AccelerateDecelerateInterpolator());
    L25:
        r5.addUpdateListener(new AnonymousClass2(this, r5));
        return r5;
    L19:
        if ("ease-in".equals(this.nf.rmk()) == false) goto L22;
        r5.setInterpolator(new AccelerateInterpolator());
        goto L25
    L22:
        if ("ease-out".equals(this.nf.rmk()) == false) goto L24;
        r5.setInterpolator(new DecelerateInterpolator());
        goto L25
    L24:
        r5.setInterpolator(new LinearInterpolator());
        goto L25
    L5:
        r5.setRepeatCount(-1);
        goto L7
    }
}

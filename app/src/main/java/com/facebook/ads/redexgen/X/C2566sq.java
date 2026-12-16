package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.TimeInterpolator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.sq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2566sq extends Animator {
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC2555sf A01;
    public final /* synthetic */ C2568ss A02;

    public C2566sq(C2568ss r3, int r4, InterfaceC2555sf r5) {
        this.A02 = r3;
        this.A00 = r4;
        this.A01 = r5;
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener r3) {
    }

    @Override // android.animation.Animator
    public final void cancel() {
    }

    @Override // android.animation.Animator
    public final void end() {
    }

    @Override // android.animation.Animator
    public final long getDuration() {
        return this.A00;
    }

    @Override // android.animation.Animator
    public final long getStartDelay() {
        return 0;
    }

    @Override // android.animation.Animator
    public final boolean isRunning() {
        return C2568ss.A0M(this.A02);
    }

    @Override // android.animation.Animator
    public final Animator setDuration(long r3) {
        return null;
    }

    @Override // android.animation.Animator
    public final void setInterpolator(TimeInterpolator r3) {
    }

    @Override // android.animation.Animator
    public final void setStartDelay(long r3) {
    }

    @Override // android.animation.Animator
    public final void setTarget(Object r4) {
        this.A01.ALR(r4, getDuration());
    }

    @Override // android.animation.Animator
    public final void start() {
    }
}

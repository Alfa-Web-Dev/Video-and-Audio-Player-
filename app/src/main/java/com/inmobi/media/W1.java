package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class W1 extends Dk {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N1 f47627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N1 f47628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N1 f47629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public N1 f47630k;

    public W1(InMobiAudio.a r3) {
        Intrinsics.h(r3, "callbacks");
        this.f46448c = r3;
    }

    public static final void a(W1 r3, AdMetaInfo r4) {
        PublisherCallbacks r5 = r3.f46448c;
        if (r5 == null) goto L6;
        r5.onAdFetchSuccessful(r4);
        return;
    }

    public static final void b(W1 r3, AdMetaInfo r4) {
        PublisherCallbacks r5 = r3.f46448c;
        if (r5 == null) goto L6;
        r5.onAdLoadSucceeded(r4);
        return;
    }

    @Override // com.inmobi.media.Dk, com.inmobi.media.AbstractC2926g1
    public final void c(final AdMetaInfo r6) {
        Intrinsics.h(r6, "info");
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.c(r4, "onAdLoadSucceeded " + this);
    L5:
        super.c(r6);
        this.f46446a = 0;
        C3108n9 r5 = this.f46451f;
        if (r5 == null) goto L8;
        String r7 = X1.f47686a;
        Intrinsics.g(r7, "access$getTAG$p(...)");
        r5.d(r7, "AdManager state - CREATED");
    L8:
        C3108n9 r8 = this.f46451f;
        if (r8 == null) goto L11;
        String r9 = X1.f47686a;
        Intrinsics.g(r9, "access$getTAG$p(...)");
        r8.a(r9, "Ad load successful, providing callback");
    L11:
        this.f46449d.post(new i0.i5(this, r6));
    }

    @Override // com.inmobi.media.Dk
    public final AbstractC3050l1 f() {
        if (m() == false) goto L7;
        return this.f47629j;
    L7:
        return this.f47630k;
    }

    @Override // com.inmobi.media.Dk
    public final void g() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "submitAdLoadCalled " + this);
    L5:
        N1 r5 = this.f47630k;
        if (r5 == null) goto L9;
        r5.O();
        return;
    }

    public final void h() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "clear " + this);
    L5:
        p();
        N1 r5 = this.f47627h;
        if (r5 == null) goto L8;
        r5.d();
    L8:
        this.f47627h = null;
        N1 r6 = this.f47628i;
        if (r6 == null) goto L11;
        r6.d();
    L11:
        this.f47628i = null;
        this.f47629j = null;
        this.f47630k = null;
        this.f46447b = null;
    }

    public final void i() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "pause " + this);
    L5:
        N1 r5 = this.f47629j;
        if (r5 == null) goto L9;
        r5.W();
        return;
    }

    public final void j() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.c(r4, "registerLifeCycleCallbacks " + this);
    L5:
        N1 r5 = this.f47627h;
        if (r5 == null) goto L8;
        r5.Y();
    L8:
        N1 r6 = this.f47628i;
        if (r6 == null) goto L12;
        r6.Y();
        return;
    }

    public final void k() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "loadIntoView " + this);
    L5:
        N1 r5 = this.f47630k;
        if (r5 == null) goto L15;
        if (a("InMobi", String.valueOf(r5.f48627l.f49412a)) == false) goto L16;
        this.f46446a = 8;
        C3108n9 r6 = this.f46451f;
        if (r6 == null) goto L12;
        String r7 = X1.f47686a;
        Intrinsics.g(r7, "access$getTAG$p(...)");
        r6.d(r7, "AdManager state - LOADING_INTO_VIEW");
    L12:
        r5.Z();
        return;
    L16:
        return;
    L15:
        throw new IllegalStateException("Please make an ad request first in order to start loading the ad.");
    }

    public final void l() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "resume " + this);
    L5:
        N1 r5 = this.f47629j;
        if (r5 == null) goto L9;
        r5.X();
        return;
    }

    public final boolean m() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.c(r4, "shouldUseForegroundUnit " + this);
    L5:
        N1 r5 = this.f47629j;
        if (r5 == null) goto L8;
        Byte r6 = Byte.valueOf(r5.f48617b);
    L9:
        C3108n9 r7 = this.f46451f;
        if (r7 == null) goto L12;
        String r8 = X1.f47686a;
        Intrinsics.g(r8, "access$getTAG$p(...)");
        r7.d(r8, "State - " + r6);
    L12:
        if (r6 != null) goto L14;
    L16:
        if (r6 != null) goto L18;
    L20:
        if (r6 != null) goto L22;
        return false;
    L22:
        if (r6.byteValue() != 6) goto L29;
        return true;
    L29:
        return false;
    L18:
        if (r6.byteValue() != 7) goto L20;
        return true;
    L14:
        if (r6.byteValue() != 4) goto L16;
        return true;
    L8:
        r6 = null;
        goto L9
    }

    public final void n() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "submitAdShowCalled " + this);
    L5:
        N1 r5 = this.f47630k;
        if (r5 == null) goto L9;
        r5.Q();
        return;
    }

    public final void o() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "swapAdUnits " + this);
    L5:
        N1 r5 = this.f47629j;
        if (Intrinsics.c(r5, this.f47627h) == false) goto L10;
        this.f47629j = this.f47628i;
        this.f47630k = this.f47627h;
        return;
    L10:
        if (Intrinsics.c(r5, this.f47628i) == true) goto L14;
        if (r5 == null) goto L14;
        return;
    L14:
        this.f47629j = this.f47627h;
        this.f47630k = this.f47628i;
    }

    public final void p() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.c(r4, "unregisterLifecycleCallbacks " + this);
    L5:
        N1 r5 = this.f47627h;
        if (r5 == null) goto L8;
        r5.b0();
    L8:
        N1 r6 = this.f47628i;
        if (r6 == null) goto L12;
        r6.b0();
        return;
    }

    public final boolean a(long r9) {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L6;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.c(r4, "checkForRefreshRate " + this);
    L6:
        if (this.f47630k != null) goto L8;
        return false;
    L8:
        C2979i4 r5 = Y3.f47724a;
        Intrinsics.h(AdConfig.class, "clazz");
        int r6 = ((AdConfig) Y3.f47724a.a(AdConfig.class)).getAudio().getMinRefreshInterval();
        if ((SystemClock.elapsedRealtime() - r9) >= (r6 * 1000)) goto L21;
        a(2175);
        b(this.f47630k, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST).setCustomMessage("Ad cannot be refreshed before " + r6 + " seconds"));
        String r10 = X1.f47686a;
        Intrinsics.g(r10, "access$getTAG$p(...)");
        N1 r7 = this.f47630k;
        C3298v0 r8 = null;
        if (r7 == null) goto L13;
        C3298v0 r11 = r7.f48627l;
    L14:
        Kb.a((byte) 1, r10, "Ad cannot be refreshed before " + r6 + " seconds (AdPlacement Id = " + r11 + ")");
        C3108n9 r12 = this.f46451f;
        if (r12 == null) goto L20;
        Intrinsics.g(r10, "access$getTAG$p(...)");
        N1 r13 = this.f47630k;
        if (r13 == null) goto L19;
        r8 = r13.f48627l;
    L19:
        r12.b(r10, "Ad cannot be refreshed before " + r6 + " seconds (AdPlacement Id = " + r8 + ")");
    L20:
        return false;
    L13:
        r11 = null;
        goto L14
    L21:
        return true;
    }

    public final void b(String r6) {
        Intrinsics.h(r6, "adSize");
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "load 1 " + this);
    L5:
        N1 r5 = this.f47630k;
        if (r5 != null) goto L8;
        return;
    L8:
        if (a("InMobi", String.valueOf(r5.f48627l.f49412a), this.f46448c) == true) goto L10;
        return;
    L10:
        if (r5.d((byte) 1) == false) goto L18;
        this.f46446a = 1;
        C3108n9 r7 = this.f46451f;
        if (r7 == null) goto L14;
        String r8 = X1.f47686a;
        Intrinsics.g(r8, "access$getTAG$p(...)");
        r7.d(r8, "AdManager state - LOADING");
    L14:
        this.f46450e = null;
        r5.c(r6);
        r5.b(false);
        return;
    }

    @Override // com.inmobi.media.Dk, com.inmobi.media.AbstractC2926g1
    public final void b(final AdMetaInfo r6) {
        Intrinsics.h(r6, "info");
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.c(r4, "onAdFetchSuccess " + this);
    L5:
        N1 r5 = this.f47630k;
        if (r5 == null) goto L8;
        com.inmobi.media.ads.network.common.model.Ad r7 = r5.b(0);
    L9:
        if (r7 != null) goto L15;
        C3108n9 r8 = this.f46451f;
        if (r8 == null) goto L13;
        String r9 = X1.f47686a;
        Intrinsics.g(r9, "access$getTAG$p(...)");
        r8.b(r9, "adObject is null, fetch failed");
    L13:
        a(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return;
    L15:
        C3108n9 r10 = this.f46451f;
        if (r10 == null) goto L18;
        String r11 = X1.f47686a;
        Intrinsics.g(r11, "access$getTAG$p(...)");
        r10.a(r11, "Ad fetch successful, calling loadIntoView()");
    L18:
        super.b(r6);
        this.f46449d.post(new i0.j5(this, r6));
        return;
    L8:
        r7 = null;
        goto L9
    }

    public final void a(RelativeLayout r6) {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "displayAd " + this);
    L5:
        N1 r5 = this.f47629j;
        if (r5 == null) goto L31;
        GestureDetectorOnGestureListenerC2840ci r7 = r5.i();
        if (r7 == null) goto L33;
        Fn r8 = r7.getViewableAd();
        N1 r9 = this.f47629j;
        if (r9 == null) goto L17;
        C3298v0 r10 = r9.f48627l;
        if (r10 == null) goto L17;
        if (r10.f49421j != true) goto L17;
        r7.k();
    L17:
        ViewParent r11 = r7.getParent();
        if ((r11 instanceof ViewGroup) == false) goto L20;
        ViewGroup r12 = (ViewGroup) r11;
    L21:
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, -1);
        View r14 = r8.c();
        r8.a(null);
        N1 r15 = this.f47630k;
        if (r15 == null) goto L24;
        r15.W();
    L24:
        if (r12 != null) goto L26;
        r6.addView(r14, r13);
    L27:
        N1 r16 = this.f47630k;
        if (r16 == null) goto L32;
        r16.d();
        return;
    L32:
        return;
    L26:
        r12.removeAllViews();
        r12.addView(r14, r13);
        goto L27
    L20:
        r12 = null;
        goto L21
    L33:
        return;
    }

    @Override // com.inmobi.media.AbstractC2926g1
    public final void b() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "onAdShowFailed " + this);
    L5:
        this.f46449d.post(new i0.g5(this));
    }

    public final void b(RelativeLayout r11) {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "showAudioAd");
    L5:
        N1 r5 = this.f47629j;
        if (r5 != null) goto L8;
    L16:
        N1 r6 = this.f47630k;
        if (r6 == null) goto L70;
        C3108n9 r7 = r6.f48624i;
        if (r7 == null) goto L22;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r7.c("l1", "canProceedToShow");
    L22:
        if (r6.z() == false) goto L28;
        Intrinsics.g("l1", "<get-TAG>(...)");
        Kb.a((byte) 1, "l1", "Ad Show has failed because current ad is expired. Please call load() again.");
        C3108n9 r12 = r6.f48624i;
        if (r12 == null) goto L26;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r12.b("l1", "ad is expired");
    L26:
        r6.c0();
        return;
    L28:
        byte r8 = r6.f48617b;
        if (r8 != 1) goto L31;
    L61:
        Kb.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
        C3108n9 r13 = r6.f48624i;
        if (r13 == null) goto L64;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r13.b("l1", "ad is not ready");
    L64:
        C3108n9 r14 = r6.f48624i;
        if (r14 == null) goto L67;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r14.a("l1", "callback - onShowFailure");
    L67:
        r6.e(2152);
        return;
    L31:
        if (r8 == 2) goto L61;
        if (r8 != 3) goto L43;
        Kb.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
        r6.e(0);
        C3108n9 r15 = r6.f48624i;
        if (r15 == null) goto L38;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r15.a("l1", "callback - onShowFailure");
    L38:
        C3108n9 r16 = r6.f48624i;
        if (r16 == null) goto L71;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r16.b("l1", "ad is failed");
        return;
    L71:
        return;
    L43:
        if (r8 != 8) goto L51;
        Kb.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
        r6.e(0);
        C3108n9 r17 = r6.f48624i;
        if (r17 == null) goto L47;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r17.a("l1", "callback - onShowFailure");
    L47:
        C3108n9 r18 = r6.f48624i;
        if (r18 == null) goto L72;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r18.b("l1", "ad is unloaded");
        return;
    L72:
        return;
    L51:
        if (r8 != 0) goto L59;
        Kb.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
        r6.e(0);
        C3108n9 r19 = r6.f48624i;
        if (r19 == null) goto L55;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r19.a("l1", "callback - onShowFailure");
    L55:
        C3108n9 r110 = r6.f48624i;
        if (r110 == null) goto L73;
        Intrinsics.g("l1", "<get-TAG>(...)");
        r110.b("l1", "show called before load");
        return;
    L73:
        return;
    L59:
        o();
        a(r11);
        return;
    L70:
        return;
    L8:
        if (r5.f48617b != 7) goto L16;
        String r111 = X1.f47686a;
        Intrinsics.g(r111, "access$getTAG$p(...)");
        Kb.a((byte) 1, r111, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
        C3108n9 r9 = this.f46451f;
        if (r9 == null) goto L12;
        Intrinsics.g(r111, "access$getTAG$p(...)");
        r9.b(r111, "ad is active");
    L12:
        N1 r112 = this.f47630k;
        if (r112 == null) goto L69;
        r112.e(15);
        return;
    }

    @Override // com.inmobi.media.Dk, com.inmobi.media.AbstractC2926g1
    public final void a() {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "onAdDismissed " + this);
    L5:
        this.f46446a = 0;
        C3108n9 r5 = this.f46451f;
        if (r5 == null) goto L8;
        String r6 = X1.f47686a;
        Intrinsics.g(r6, "access$getTAG$p(...)");
        r5.d(r6, "AdManager state - CREATED");
    L8:
        C3108n9 r7 = this.f46451f;
        if (r7 == null) goto L11;
        r7.a();
    L11:
        super.a();
    }

    @Override // com.inmobi.media.Dk, com.inmobi.media.AbstractC2926g1
    public final void a(AdMetaInfo r4) {
        Intrinsics.h(r4, "info");
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r5 = X1.f47686a;
        Intrinsics.g(r5, "access$getTAG$p(...)");
        r3.a(r5, "onAdDisplayed");
    L5:
        super.a(r4);
        AbstractC3050l1 r6 = f();
        if (r6 == null) goto L9;
        r6.R();
        return;
    }

    @Override // com.inmobi.media.Dk, com.inmobi.media.AbstractC2926g1
    public final void a(AbstractC3050l1 r3, InMobiAdRequestStatus r4) {
        Intrinsics.h(r4, "status");
        C3108n9 r5 = this.f46451f;
        if (r5 == null) goto L5;
        String r6 = X1.f47686a;
        Intrinsics.g(r6, "access$getTAG$p(...)");
        r5.b(r6, "onAdLoadFailed");
    L5:
        C3108n9 r7 = this.f46451f;
        if (r7 == null) goto L9;
        r7.a();
        return;
    }

    public static final void a(W1 r3) {
        C3108n9 r4 = r3.f46451f;
        if (r4 == null) goto L5;
        String r5 = X1.f47686a;
        Intrinsics.g(r5, "access$getTAG$p(...)");
        r4.a(r5, "callback - onAdDisplayFailed");
    L5:
        PublisherCallbacks r6 = r3.f46448c;
        if (r6 == null) goto L8;
        r6.onAdDisplayFailed();
    L8:
        C3108n9 r7 = r3.f46451f;
        if (r7 == null) goto L12;
        r7.a();
        return;
    }

    public final void a(final InMobiAudio r6) {
        Intrinsics.h(r6, "audio");
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L21;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.a(r4, "show called");
    L21:
    L9:
        e = move-exception;
        N1 r5 = this.f47630k;
        if (r5 == null) goto L16;
        r5.e(26);
    L16:
        String r7 = X1.f47686a;
        Intrinsics.g(r7, "access$getTAG$p(...)");
        Kb.a((byte) 1, r7, "Unable to show ad; SDK encountered an unexpected error");
        C3108n9 r8 = this.f46451f;
        if (r8 == null) goto L19;
        Intrinsics.g(r7, "access$getTAG$p(...)");
        r8.b(r7, "Show failed with unexpected error: " + e.getMessage());
    L19:
        Lazy r9 = P9.f47230a;
        AbstractC2984i9.a(e);
        return;
    L6:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L11;
        b(r6);     // Catch: Exception -> L9
        return;
    L11:
        this.f46449d.post(new i0.h5(this, r6));     // Catch: Exception -> L9
    }

    public final void b(short r4) {
        C3108n9 r5 = this.f46451f;
        if (r5 == null) goto L5;
        String r3 = X1.f47686a;
        Intrinsics.g(r3, "access$getTAG$p(...)");
        r5.b(r3, "submitAdLoadFailed " + this);
    L5:
        N1 r6 = this.f47630k;
        if (r6 == null) goto L9;
        r6.c(15);
        return;
    }

    @Override // com.inmobi.media.Dk
    public final void a(short r5) {
        C3108n9 r3 = this.f46451f;
        if (r3 == null) goto L5;
        String r4 = X1.f47686a;
        Intrinsics.g(r4, "access$getTAG$p(...)");
        r3.b(r4, "submitAdLoadDroppedAtSDK " + this);
    L5:
        N1 r6 = this.f47630k;
        if (r6 == null) goto L9;
        r6.b(r5);
        return;
    }

    public final void a(Context r21, Jg r22, String r23) {
        Intrinsics.h(r21, "context");
        Intrinsics.h(r22, "pubSettings");
        Intrinsics.h(r23, "adSize");
        String r6 = X1.f47686a;
        Intrinsics.g(r6, "access$getTAG$p(...)");
        Intrinsics.h("audio", "mAdType");
        String r8 = UUID.randomUUID().toString();
        Intrinsics.g(r8, "toString(...)");
        Intrinsics.h(r21, "context");
        if ((r21 instanceof Activity) == false) goto L5;
        String r4 = "activity";
    L6:
        Intrinsics.h(r4, "m10Context");
        long r10 = r22.f46844a;
        String r15 = r22.f46845b;
        Map r9 = r22.f46846c;
        Intrinsics.h(r23, "adSize");
        boolean r5 = r22.f46847d;
        String r14 = r22.f46850g;
        String r12 = r22.f46848e;
        if (r10 == Long.MIN_VALUE) goto L38;
        if (r9 == null) goto L14;
        String r11 = (String) r9.get("tp");
        if (r11 == null) goto L14;
    L15:
        C3298v0 r16 = new C3298v0(r10, r11, "audio", r14);
        r16.f49415d = r15;
        r16.f49414c = r9;
        Intrinsics.h(r23, "<set-?>");
        r16.f49419h = r23;
        Intrinsics.h(r4, "<set-?>");
        r16.f49420i = r4;
        r16.f49418g = r8;
        r16.f49421j = r5;
        r16.f49422k = r12;
        N1 r3 = this.f47627h;
        if (r3 != null) goto L18;
    L23:
        this.f47627h = new N1(r21, r16, this);
        this.f47628i = new N1(r21, r16, this);
        this.f47630k = this.f47627h;
    L24:
        String r7 = r22.f46850g;
        if (r7 == null) goto L39;
        C3108n9 r13 = this.f46451f;
        if (r13 == null) goto L29;
        r13.a();
    L29:
        C3108n9 r17 = Jh.a("audio", r7);
        this.f46451f = r17;
        if (r17 == null) goto L32;
        Intrinsics.g(r6, "access$getTAG$p(...)");
        r17.a(r6, "adding audioAdUnit1 to reference tracker");
    L32:
        N1 r18 = this.f47627h;
        Intrinsics.e(r18);
        Jh.a(r18, this.f46451f);
        C3108n9 r19 = this.f46451f;
        if (r19 == null) goto L35;
        Intrinsics.g(r6, "access$getTAG$p(...)");
        r19.a(r6, "adding audioAdUnit2 to reference tracker");
    L35:
        N1 r20 = this.f47628i;
        Intrinsics.e(r20);
        Jh.a(r20, this.f46451f);
        return;
    L39:
        return;
    L18:
        if (this.f47628i == null) goto L23;
        r3.a(r21, r16, this);
        N1 r24 = this.f47628i;
        if (r24 == null) goto L24;
        r24.a(r21, r16, this);
    L14:
        r11 = "";
        goto L15
    L38:
        throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
    L5:
        r4 = "others";
        goto L6
    }

    public static final void a(W1 r3, RelativeLayout r4) {
        r3.b(r4);
    }
}

package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.wc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3335wc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureDetectorOnGestureListenerC2840ci f49538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3083m9 f49539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2962hc f49540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2782ac f49541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2782ac f49542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2782ac f49543f;

    public C3335wc(GestureDetectorOnGestureListenerC2840ci r3, InterfaceC3083m9 r4) {
        this.f49538a = r3;
        this.f49539b = r4;
    }

    public static final boolean a(View r3, MotionEvent r4) {
        return true;
    }

    public static boolean b() {
        Context r3 = Ji.f46860a;
        if (r3 != null) goto L5;
        return false;
    L5:
        Object r4 = r3.getSystemService("audio");
        if ((r4 instanceof AudioManager) == false) goto L8;
        AudioManager r5 = (AudioManager) r4;
    L9:
        if (r5 != null) goto L11;
    L14:
        return false;
    L11:
        if (r5.isWiredHeadsetOn() == false) goto L14;
        return true;
    L8:
        r5 = null;
        goto L9
    }

    public final void a(String r5, Activity r6) {
        Intrinsics.h(r5, "url");
        Intrinsics.h(r6, "activity");
        InterfaceC3083m9 r3 = this.f49539b;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("MraidMediaProcessor", "doPlayMedia");
    L5:
        C2962hc r4 = new C2962hc(r6, this.f49539b);
        this.f49540c = r4;
        r4.setPlaybackData(r5);
        ViewGroup r7 = (ViewGroup) r6.findViewById(R.id.content);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -1);
        r8.addRule(13);
        C2962hc r9 = this.f49540c;
        if (r9 == null) goto L8;
        r9.setLayoutParams(r8);
    L8:
        C2987ic r10 = new C2987ic(r6);
        r10.setOnTouchListener(new i0.ec());
        r10.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        r10.addView(this.f49540c);
        InterfaceC3083m9 r11 = this.f49539b;
        if (r11 == null) goto L11;
        ((C3108n9) r11).a("MraidMediaProcessor", "adding media view on top");
    L11:
        r7.addView(r10, new ViewGroup.LayoutParams(-1, -1));
        C2962hc r12 = this.f49540c;
        if (r12 == null) goto L14;
        r12.setViewContainer(r10);
    L14:
        C2962hc r13 = this.f49540c;
        if (r13 == null) goto L17;
        r13.requestFocus();
    L17:
        C2962hc r14 = this.f49540c;
        if (r14 == null) goto L20;
        r14.setOnKeyListener(new i0.fc(this));
    L20:
        C2962hc r15 = this.f49540c;
        if (r15 == null) goto L23;
        r15.setListener(new C3310vc(this));
    L23:
        C2962hc r16 = this.f49540c;
        if (r16 == null) goto L27;
        r16.a();
        return;
    }

    public final void b(String r4, boolean r5) {
        InterfaceC3083m9 r3 = this.f49539b;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("MraidMediaProcessor", "fireHeadphonePluggedEvent");
    L5:
        GestureDetectorOnGestureListenerC2840ci r6 = this.f49538a;
        if (r6 == null) goto L9;
        r6.a(r4, "fireHeadphonePluggedEvent(" + r5 + ");");
        return;
    }

    public static final boolean a(C3335wc r3, View r4, int r5, KeyEvent r6) {
        if (4 == r5) goto L5;
        return false;
    L5:
        if (r6.getAction() != 0) goto L14;
        C2962hc r7 = r3.f49540c;
        if (r7 == null) goto L13;
        r7.b();
        return true;
    L13:
        return true;
    L14:
        return false;
    }

    public final int a() {
        InterfaceC3083m9 r3 = this.f49539b;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("MraidMediaProcessor", "deviceVolume");
    L5:
        Context r4 = Ji.f46860a;
        if (r4 != null) goto L8;
        return -1;
    L8:
        GestureDetectorOnGestureListenerC2840ci r5 = this.f49538a;
        if (r5 == null) goto L13;
        AdConfig.RenderingConfig r6 = r5.getRenderingConfig();
        if (r6 == null) goto L13;
        boolean r7 = r6.getEnablePubMuteControl();
    L14:
        if (r7 == true) goto L16;
    L18:
        Object r8 = r4.getSystemService("audio");
        if ((r8 instanceof AudioManager) == false) goto L21;
        AudioManager r9 = (AudioManager) r8;
    L22:
        if (r9 != null) goto L24;
        return -1;
    L24:
        return r9.getStreamVolume(3);
    L21:
        r9 = null;
        goto L22
    L16:
        if (Ji.f46865f == false) goto L18;
        return 0;
    L13:
        r7 = false;
        goto L14
    }

    public final void a(String r4, boolean r5) {
        InterfaceC3083m9 r3 = this.f49539b;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
    L5:
        GestureDetectorOnGestureListenerC2840ci r6 = this.f49538a;
        if (r6 == null) goto L9;
        r6.a(r4, "fireDeviceMuteChangeEvent(" + r5 + ");");
        return;
    }

    public final void a(String r4, int r5) {
        InterfaceC3083m9 r3 = this.f49539b;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("MraidMediaProcessor", "fireDeviceVolumeChangeEvent");
    L5:
        GestureDetectorOnGestureListenerC2840ci r6 = this.f49538a;
        if (r6 == null) goto L9;
        r6.a(r4, "fireDeviceVolumeChangeEvent(" + r5 + ");");
        return;
    }
}

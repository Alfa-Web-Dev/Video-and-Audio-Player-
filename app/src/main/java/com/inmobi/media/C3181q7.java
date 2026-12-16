package com.inmobi.media;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: renamed from: com.inmobi.media.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3181q7 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C3106n7 f49052k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f49053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC3083m9 f49058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J8 f49059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T7 f49060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f49061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3131o7 f49062j;

    static {
        f49052k = new C3106n7();
    }

    public C3181q7(byte r3, String r4, int r5, int r6, int r7, InterfaceC3083m9 r8) {
        this.f49053a = r3;
        this.f49054b = r4;
        this.f49055c = r5;
        this.f49056d = r6;
        this.f49057e = r7;
        this.f49058f = r8;
        this.f49061i = new LinkedHashMap();
        this.f49062j = new C3131o7(this);
    }

    public final void a(View r5) {
        Intrinsics.h(r5, "view");
        InterfaceC3083m9 r3 = this.f49058f;
        if (r3 == null) goto L6;
        ((C3108n9) r3).c("HtmlAdTracker", "stopTrackingForImpression");
    L6:
        if (Intrinsics.c(this.f49054b, "video") == false) goto L8;
        return;
    L8:
        if (Intrinsics.c(this.f49054b, "audio") == true) goto L25;
        J8 r4 = this.f49059g;
        if (r4 == null) goto L23;
        Intrinsics.h(r5, "view");
        r4.f46813a.remove(r5);
        r4.f46814b.remove(r5);
        r4.f46815c.a(r5);
        if (r4.f46813a.isEmpty() == false) goto L24;
        InterfaceC3083m9 r6 = this.f49058f;
        if (r6 == null) goto L17;
        ((C3108n9) r6).a("HtmlAdTracker", "Impression tracker is free, removing it");
    L17:
        J8 r7 = this.f49059g;
        if (r7 == null) goto L20;
        r7.f46813a.clear();
        r7.f46814b.clear();
        r7.f46815c.a();
        r7.f46817e.removeMessages(0);
        r7.f46815c.b();
    L20:
        this.f49059g = null;
        return;
    L24:
        return;
    L23:
        return;
    }

    public final void b(View r4) {
        Intrinsics.h(r4, "view");
        InterfaceC3083m9 r3 = this.f49058f;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("HtmlAdTracker", "stopTrackingForVisibility");
    L5:
        T7 r5 = this.f49060h;
        if (r5 == null) goto L16;
        r5.a(r4);
        if (r5.f47441a.isEmpty() == false) goto L16;
        InterfaceC3083m9 r6 = this.f49058f;
        if (r6 == null) goto L12;
        ((C3108n9) r6).a("HtmlAdTracker", "Visibility tracker is free, removing it");
    L12:
        T7 r7 = this.f49060h;
        if (r7 == null) goto L15;
        r7.b();
    L15:
        this.f49060h = null;
    L16:
        this.f49061i.remove(r4);
    }

    public final void a(View r7, View r8, Ln r9, AdConfig.ViewabilityConfig r10, boolean r11) {
        Intrinsics.h(r7, "view");
        Intrinsics.h(r8, BidResponsed.KEY_TOKEN);
        Intrinsics.h(r9, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.h(r10, "config");
        InterfaceC3083m9 r3 = this.f49058f;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("HtmlAdTracker", "startTrackingForVisibility");
    L5:
        T7 r4 = this.f49060h;
        if (r4 != null) goto L11;
        if (r11 == false) goto L9;
        r4 = new S3(r10, this.f49058f);
    L10:
        this.f49060h = r4;
        goto L11
    L9:
        r4 = new T7(r10, (byte) 1, this.f49058f);
    L11:
        C3156p7 r5 = new C3156p7(this);
        InterfaceC3083m9 r6 = r4.f47444d;
        if (r6 == null) goto L14;
        ((C3108n9) r6).c("VisibilityTracker", "setVisibilityTrackerListener logger");
    L14:
        r4.f47448h = r5;
        this.f49061i.put(r7, r9);
        if (r11 == false) goto L17;
        int r12 = r10.getCompanionVisibilityMinPercentageViewed();
    L18:
        Intrinsics.h(r7, "view");
        r4.a(r7, r7, r8, r12);
        return;
    L17:
        r12 = this.f49057e;
        goto L18
    }

    public final void a() {
        InterfaceC3083m9 r3 = this.f49058f;
        if (r3 == null) goto L5;
        ((C3108n9) r3).c("HtmlAdTracker", "onActivityStarted");
    L5:
        J8 r4 = this.f49059g;
        if (r4 == null) goto L16;
        Intrinsics.g(r4.f46816d, AbstractID3v1Tag.TAG);
        Iterator r5 = r4.f46813a.entrySet().iterator();
    L9:
        if (r5.hasNext() == false) goto L12;
        Map.Entry r6 = (Map.Entry) r5.next();
        View r7 = (View) r6.getKey();
        H8 r8 = (H8) r6.getValue();
        T7 r9 = r4.f46815c;
        View r10 = r8.f46697a;
        int r11 = r8.f46698b;
        r9.getClass();
        Intrinsics.h(r7, "view");
        r9.a(r7, r7, r10, r11);
        goto L9
    L12:
        if (r4.f46817e.hasMessages(0) == true) goto L15;
        r4.f46817e.postDelayed(r4.f46818f, r4.f46819g);
    L15:
        r4.f46815c.e();
    L16:
        T7 r12 = this.f49060h;
        if (r12 == null) goto L21;
        r12.e();
        return;
    }

    public final J8 a(byte r6, AdConfig.ViewabilityConfig r7) {
        J8 r3 = this.f49059g;
        if (r3 != null) goto L12;
        InterfaceC3083m9 r4 = this.f49058f;
        if (r4 == null) goto L7;
        ((C3108n9) r4).c("HtmlAdTracker", "creating Visibility Tracker for " + r6);
    L7:
        T7 r5 = new T7(r7, r6, this.f49058f);
        InterfaceC3083m9 r8 = this.f49058f;
        if (r8 == null) goto L10;
        ((C3108n9) r8).c("HtmlAdTracker", "creating Impression Tracker for " + r6);
    L10:
        J8 r9 = new J8(r7, r5, this.f49062j);
        this.f49059g = r9;
        return r9;
    L12:
        return r3;
    }
}

package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes5.dex */
public final class I8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f46759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f46760c;

    public I8(J8 r3) {
        Intrinsics.h(r3, "impressionTracker");
        this.f46758a = I8.class.getSimpleName();
        this.f46759b = new ArrayList();
        this.f46760c = new WeakReference(r3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intrinsics.g(this.f46758a, AbstractID3v1Tag.TAG);
        J8 r3 = (J8) this.f46760c.get();
        if (r3 == null) goto L33;
        Iterator r4 = r3.f46814b.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        Map.Entry r5 = (Map.Entry) r4.next();
        View r6 = (View) r5.getKey();
        H8 r7 = (H8) r5.getValue();
        Intrinsics.g(this.f46758a, AbstractID3v1Tag.TAG);
        Objects.toString(r7);
        long r8 = r7.f46700d;
        if ((SystemClock.uptimeMillis() - r8) < r7.f46699c) goto L6;
        Intrinsics.g(this.f46758a, AbstractID3v1Tag.TAG);
        C3131o7 r9 = r3.f46820h;
        r9.getClass();
        if ((r6 instanceof GestureDetectorOnGestureListenerC2840ci) == false) goto L15;
        InterfaceC3083m9 r10 = r9.f48869a.f49058f;
        if (r10 == null) goto L14;
        ((C3108n9) r10).a("HtmlAdTracker", "fireImpression");
    L14:
        ((GestureDetectorOnGestureListenerC2840ci) r6).u();
    L15:
        this.f46759b.add(r6);
        goto L6
    L16:
        Iterator r11 = this.f46759b.iterator();
    L18:
        if (r11.hasNext() == false) goto L20;
        r3.a((View) r11.next());
        goto L18
    L20:
        this.f46759b.clear();
        if (r3.f46814b.isEmpty() == false) goto L23;
        return;
    L23:
        if (r3.f46817e.hasMessages(0) == true) goto L35;
        r3.f46817e.postDelayed(r3.f46818f, r3.f46819g);
        return;
    L35:
        return;
    }
}

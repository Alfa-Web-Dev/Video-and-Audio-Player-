package com.airbnb.lottie;

import androidx.collection.ArraySet;
import com.airbnb.lottie.utils.MeanCalculator;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class PerformanceTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f22516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f22517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Comparator f22518d;

    public interface FrameListener {
        void a(float r3);
    }

    public PerformanceTracker() {
        this.f22515a = false;
        this.f22516b = new ArraySet();
        this.f22517c = new HashMap();
        this.f22518d = new AnonymousClass1(this);
    }

    public void a(String r3, float r4) {
        if (this.f22515a == false) goto L16;
        MeanCalculator r5 = (MeanCalculator) this.f22517c.get(r3);
        if (r5 != null) goto L8;
        r5 = new MeanCalculator();
        this.f22517c.put(r3, r5);
    L8:
        r5.a(r4);
        if (r3.equals("__container") == false) goto L14;
        Iterator r6 = this.f22516b.iterator();
    L12:
        if (r6.hasNext() == false) goto L17;
        ((FrameListener) r6.next()).a(r4);
        goto L12
    L17:
        return;
    L14:
        return;
    }

    void b(boolean r3) {
        this.f22515a = r3;
    }
}

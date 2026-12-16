package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LottieComposition {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PerformanceTracker f22414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet f22415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f22416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f22417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f22418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f22419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f22420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private SparseArrayCompat f22421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LongSparseArray f22422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f22423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f22424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f22425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f22426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f22427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22428o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22429p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22430q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22431r;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieComposition$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Deprecated
    public static class Factory {

        private static final class ListenerAdapter implements LottieListener<LottieComposition>, Cancellable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final OnCompositionLoadedListener f22432a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f22433b;

            public void a(LottieComposition r3) {
                if (this.f22433b == false) goto L5;
                return;
            L5:
                this.f22432a.a(r3);
            }

            @Override // com.airbnb.lottie.LottieListener
            public /* bridge */ /* synthetic */ void onResult(Object r3) {
                a((LottieComposition) r3);
            }
        }
    }

    public LottieComposition() {
        this.f22414a = new PerformanceTracker();
        this.f22415b = new HashSet();
        this.f22429p = 0;
    }

    public void a(String r3) {
        Logger.c(r3);
        this.f22415b.add(r3);
    }

    public Rect b() {
        return this.f22424k;
    }

    public SparseArrayCompat c() {
        return this.f22421h;
    }

    public float d() {
        return (long) ((e() / this.f22427n) * 1000.0f);
    }

    public float e() {
        return this.f22426m - this.f22425l;
    }

    public float f() {
        return this.f22426m;
    }

    public Map g() {
        return this.f22419f;
    }

    public float h(float r3) {
        return MiscUtils.i(this.f22425l, this.f22426m, r3);
    }

    public float i() {
        return this.f22427n;
    }

    public Map j() {
        float r3 = Utils.e();
        if (r3 == this.f22418e) goto L8;
        Iterator r4 = this.f22417d.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r5 = (Map.Entry) r4.next();
        this.f22417d.put((String) r5.getKey(), ((LottieImageAsset) r5.getValue()).a(this.f22418e / r3));
    L8:
        this.f22418e = r3;
        return this.f22417d;
    }

    public List k() {
        return this.f22423j;
    }

    public Marker l(String r5) {
        int r3 = this.f22420g.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        Marker r6 = (Marker) this.f22420g.get(r4);
        if (r6.a(r5) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r6;
    L8:
        return null;
    }

    public int m() {
        return this.f22429p;
    }

    public PerformanceTracker n() {
        return this.f22414a;
    }

    public List o(String r3) {
        return (List) this.f22416c.get(r3);
    }

    public float p() {
        return this.f22425l;
    }

    public boolean q() {
        return this.f22428o;
    }

    public void r(int r3) {
        this.f22429p += r3;
    }

    public void s(Rect r3, float r4, float r5, float r6, List r7, LongSparseArray r8, Map r9, Map r10, float r11, SparseArrayCompat r12, Map r13, List r14, int r15, int r16) {
        this.f22424k = r3;
        this.f22425l = r4;
        this.f22426m = r5;
        this.f22427n = r6;
        this.f22423j = r7;
        this.f22422i = r8;
        this.f22416c = r9;
        this.f22417d = r10;
        this.f22418e = r11;
        this.f22421h = r12;
        this.f22419f = r13;
        this.f22420g = r14;
        this.f22430q = r15;
        this.f22431r = r16;
    }

    public Layer t(long r3) {
        return (Layer) this.f22422i.get(r3);
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder("LottieComposition:\n");
        Iterator r4 = this.f22423j.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r3.append(((Layer) r4.next()).z("\t"));
        goto L4
    L7:
        return r3.toString();
    }

    public void u(boolean r3) {
        this.f22428o = r3;
    }

    public void v(boolean r3) {
        this.f22414a.b(r3);
    }
}

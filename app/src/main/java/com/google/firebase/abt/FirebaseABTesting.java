package com.google.firebase.abt;

import android.content.Context;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseABTesting {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f41738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f41739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f41740c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface OriginService {
    }

    public FirebaseABTesting(Context r3, Provider r4, String r5) {
        this.f41738a = r4;
        this.f41739b = r5;
        this.f41740c = null;
    }

    private void a(AnalyticsConnector.ConditionalUserProperty r3) {
        ((AnalyticsConnector) this.f41738a.get()).f(r3);
    }

    private void b(List r5) {
        ArrayDeque r3 = new ArrayDeque(f());
        int r4 = i();
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        AbtExperimentInfo r7 = (AbtExperimentInfo) r6.next();
    L7:
        if (r3.size() < r4) goto L9;
        k(((AnalyticsConnector.ConditionalUserProperty) r3.pollFirst()).f41757b);
        goto L7
    L9:
        AnalyticsConnector.ConditionalUserProperty r8 = r7.f(this.f41739b);
        a(r8);
        r3.offer(r8);
        goto L4
    }

    private static List c(List r3) {
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(AbtExperimentInfo.b((Map) r5.next()));
        goto L4
    L6:
        return r4;
    }

    private boolean d(List r4, AbtExperimentInfo r5) {
        String r3 = r5.c();
        String r6 = r5.e();
        Iterator r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        AbtExperimentInfo r8 = (AbtExperimentInfo) r7.next();
        if (r8.c().equals(r3) == false) goto L4;
        if (r8.e().equals(r6) == false) goto L4;
        return true;
    L11:
        return false;
    }

    private List f() {
        return ((AnalyticsConnector) this.f41738a.get()).d(this.f41739b, "");
    }

    private ArrayList g(List r4, List r5) {
        ArrayList r3 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        AbtExperimentInfo r7 = (AbtExperimentInfo) r6.next();
        if (d(r5, r7) == true) goto L4;
        r3.add(r7);
        goto L4
    L8:
        return r3;
    }

    private ArrayList h(List r4, List r5) {
        ArrayList r3 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        AbtExperimentInfo r7 = (AbtExperimentInfo) r6.next();
        if (d(r5, r7) == true) goto L4;
        r3.add(r7.f(this.f41739b));
        goto L4
    L8:
        return r3;
    }

    private int i() {
        if (this.f41740c != null) goto L6;
        this.f41740c = Integer.valueOf(((AnalyticsConnector) this.f41738a.get()).c(this.f41739b));
    L6:
        return this.f41740c.intValue();
    }

    private void k(String r3) {
        ((AnalyticsConnector) this.f41738a.get()).clearConditionalUserProperty(r3, null, null);
    }

    private void l(Collection r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        k(((AnalyticsConnector.ConditionalUserProperty) r4.next()).f41757b);
        goto L4
    }

    private void n(List r3) {
        if (r3.isEmpty() == false) goto L6;
        j();
        return;
    L6:
        List r4 = e();
        l(h(r4, r3));
        b(g(r3, r4));
    }

    private void o() {
        if (this.f41738a.get() == null) goto L6;
        return;
    L6:
        throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    }

    public List e() {
        o();
        List r3 = f();
        ArrayList r4 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.add(AbtExperimentInfo.a((AnalyticsConnector.ConditionalUserProperty) r5.next()));
        goto L4
    L6:
        return r4;
    }

    public void j() {
        o();
        l(f());
    }

    public void m(List r3) {
        o();
        if (r3 == null) goto L7;
        n(c(r3));
        return;
    L7:
        throw new IllegalArgumentException("The replacementExperiments list is null.");
    }
}

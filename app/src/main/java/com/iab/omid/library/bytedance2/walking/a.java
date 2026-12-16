package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f45579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0197a> f45580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f45581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f45582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f45583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f45584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f45585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f45586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45587i;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.a$a, reason: collision with other inner class name */
    public static class C0197a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f45588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f45589b;

        public C0197a(e r3, String r4) {
            this.f45589b = new ArrayList();
            this.f45588a = r3;
            a(r4);
        }

        public e a() {
            return this.f45588a;
        }

        public ArrayList<String> b() {
            return this.f45589b;
        }

        public void a(String r3) {
            this.f45589b.add(r3);
        }
    }

    public a() {
        this.f45579a = new HashMap();
        this.f45580b = new HashMap();
        this.f45581c = new HashMap();
        this.f45582d = new HashSet();
        this.f45583e = new HashSet();
        this.f45584f = new HashSet();
        this.f45585g = new HashMap();
        this.f45586h = new WeakHashMap();
    }

    private Boolean b(View r3) {
        if (r3.hasWindowFocus() == false) goto L7;
        this.f45586h.remove(r3);
        return Boolean.FALSE;
    L7:
        if (this.f45586h.containsKey(r3) == true) goto L9;
        Map<View, Boolean> r4 = this.f45586h;
        Boolean r5 = Boolean.FALSE;
        r4.put(r3, r5);
        return r5;
    L9:
        return this.f45586h.get(r3);
    }

    public View a(String r3) {
        return this.f45581c.get(r3);
    }

    public C0197a c(View r3) {
        C0197a r4 = this.f45580b.get(r3);
        if (r4 == null) goto L5;
        this.f45580b.remove(r3);
    L5:
        return r4;
    }

    public String d(View r3) {
        if (this.f45579a.size() != 0) goto L6;
        return null;
    L6:
        String r4 = this.f45579a.get(r3);
        if (r4 == null) goto L9;
        this.f45579a.remove(r3);
    L9:
        return r4;
    }

    public c e(View r3) {
        if (this.f45582d.contains(r3) == false) goto L7;
        return c.f45601a;
    L7:
        if (this.f45587i == false) goto L11;
        return c.f45602b;
    L11:
        return c.f45603c;
    }

    public boolean f(View r3) {
        if (this.f45586h.containsKey(r3) == false) goto L6;
        this.f45586h.put(r3, Boolean.TRUE);
        return false;
    L6:
        return true;
    }

    private String a(View r4) {
        if (r4.isAttachedToWindow() == true) goto L7;
        return "notAttached";
    L7:
        if (b(r4).booleanValue() == false) goto L10;
        return "noWindowFocus";
    L10:
        HashSet r3 = new HashSet();
    L12:
        if (r4 == null) goto L20;
        String r5 = h.a(r4);
        if (r5 != null) goto L15;
        r3.add(r4);
        Object r6 = r4.getParent();
        if ((r6 instanceof View) == true) goto L18;
        r4 = null;
        goto L12
    L18:
        r4 = (View) r6;
        goto L12
    L15:
        return r5;
    L20:
        this.f45582d.addAll(r3);
        return null;
    }

    public String b(String r3) {
        return this.f45585g.get(r3);
    }

    public HashSet<String> c() {
        return this.f45583e;
    }

    public void d() {
        this.f45587i = true;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c r3 = com.iab.omid.library.bytedance2.internal.c.c();
        if (r3 == null) goto L18;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r4 = r3.a().iterator();
    L6:
        if (r4.hasNext() == false) goto L32;
        com.iab.omid.library.bytedance2.adsession.a r5 = r4.next();
        View r6 = r5.c();
        if (r5.f() == false) goto L6;
        String r7 = r5.getAdSessionId();
        if (r6 != null) goto L11;
        this.f45584f.add(r7);
        this.f45585g.put(r7, "noAdView");
        goto L6
    L11:
        String r8 = a(r6);
        if (r8 == null) goto L13;
        if (r8 == "noWindowFocus") goto L6;
        this.f45584f.add(r7);
        this.f45581c.put(r7, r6);
        this.f45585g.put(r7, r8);
        goto L6
    L13:
        this.f45583e.add(r7);
        this.f45579a.put(r6, r7);
        a(r5);
        goto L6
    L32:
        return;
    }

    public void a() {
        this.f45579a.clear();
        this.f45580b.clear();
        this.f45581c.clear();
        this.f45582d.clear();
        this.f45583e.clear();
        this.f45584f.clear();
        this.f45585g.clear();
        this.f45587i = false;
    }

    public HashSet<String> b() {
        return this.f45584f;
    }

    private void a(com.iab.omid.library.bytedance2.adsession.a r3) {
        Iterator<e> r4 = r3.d().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        a(r4.next(), r3);
        goto L4
    }

    private void a(e r4, com.iab.omid.library.bytedance2.adsession.a r5) {
        View r3 = r4.c().get();
        if (r3 != null) goto L5;
        return;
    L5:
        C0197a r6 = this.f45580b.get(r3);
        if (r6 == null) goto L9;
        r6.a(r5.getAdSessionId());
        return;
    L9:
        this.f45580b.put(r3, new C0197a(r4, r5.getAdSessionId()));
    }
}

package com.iab.omid.library.inmobi.walking;

import android.view.View;
import com.iab.omid.library.inmobi.internal.e;
import com.iab.omid.library.inmobi.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f45720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0202a> f45721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f45722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f45723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f45724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f45725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f45726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f45727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f45728i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45729j;

    /* JADX INFO: renamed from: com.iab.omid.library.inmobi.walking.a$a, reason: collision with other inner class name */
    public static class C0202a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f45730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f45731b;

        public C0202a(e r3, String r4) {
            this.f45731b = new ArrayList();
            this.f45730a = r3;
            a(r4);
        }

        public e a() {
            return this.f45730a;
        }

        public ArrayList<String> b() {
            return this.f45731b;
        }

        public void a(String r3) {
            this.f45731b.add(r3);
        }
    }

    public a() {
        this.f45720a = new HashMap();
        this.f45721b = new HashMap();
        this.f45722c = new HashMap();
        this.f45723d = new HashSet();
        this.f45724e = new HashSet();
        this.f45725f = new HashSet();
        this.f45726g = new HashMap();
        this.f45727h = new HashSet();
        this.f45728i = new WeakHashMap();
    }

    public View a(String r3) {
        return this.f45722c.get(r3);
    }

    public C0202a b(View r3) {
        C0202a r4 = this.f45721b.get(r3);
        if (r4 == null) goto L5;
        this.f45721b.remove(r3);
    L5:
        return r4;
    }

    public String c(View r3) {
        if (this.f45720a.size() != 0) goto L6;
        return null;
    L6:
        String r4 = this.f45720a.get(r3);
        if (r4 == null) goto L9;
        this.f45720a.remove(r3);
    L9:
        return r4;
    }

    public c d(View r3) {
        if (this.f45723d.contains(r3) == false) goto L7;
        return c.f45743a;
    L7:
        if (this.f45729j == false) goto L11;
        return c.f45744b;
    L11:
        return c.f45745c;
    }

    public void e() {
        com.iab.omid.library.inmobi.internal.c r3 = com.iab.omid.library.inmobi.internal.c.c();
        if (r3 == null) goto L21;
        Iterator<com.iab.omid.library.inmobi.adsession.a> r4 = r3.a().iterator();
    L6:
        if (r4.hasNext() == false) goto L35;
        com.iab.omid.library.inmobi.adsession.a r5 = r4.next();
        View r6 = r5.e();
        if (r5.h() == false) goto L6;
        String r7 = r5.c();
        if (r6 != null) goto L11;
        this.f45725f.add(r7);
        this.f45726g.put(r7, "noAdView");
        goto L6
    L11:
        boolean r8 = h.e(r6);
        if (r8 == false) goto L14;
        this.f45727h.add(r7);
    L14:
        String r9 = a(r6, r8);
        if (r9 == null) goto L16;
        if (r9 == "noWindowFocus") goto L6;
        this.f45725f.add(r7);
        this.f45722c.put(r7, r6);
        this.f45726g.put(r7, r9);
        goto L6
    L16:
        this.f45724e.add(r7);
        this.f45720a.put(r6, r7);
        a(r5);
        goto L6
    L35:
        return;
    }

    private Boolean a(View r3) {
        if (r3.hasWindowFocus() == false) goto L7;
        this.f45728i.remove(r3);
        return Boolean.FALSE;
    L7:
        if (this.f45728i.containsKey(r3) == true) goto L9;
        Map<View, Boolean> r4 = this.f45728i;
        Boolean r5 = Boolean.FALSE;
        r4.put(r3, r5);
        return r5;
    L9:
        return this.f45728i.get(r3);
    }

    public String b(String r3) {
        return this.f45726g.get(r3);
    }

    public HashSet<String> c() {
        return this.f45724e;
    }

    public void d() {
        this.f45729j = true;
    }

    public boolean e(View r3) {
        if (this.f45728i.containsKey(r3) == false) goto L6;
        this.f45728i.put(r3, Boolean.TRUE);
        return false;
    L6:
        return true;
    }

    private String a(View r3, boolean r4) {
        if (r3.isAttachedToWindow() == true) goto L7;
        return "notAttached";
    L7:
        if (a(r3).booleanValue() == false) goto L11;
        if (r4 == true) goto L11;
        return "noWindowFocus";
    L11:
        HashSet r5 = new HashSet();
    L13:
        if (r3 == null) goto L21;
        String r6 = h.a(r3);
        if (r6 != null) goto L16;
        r5.add(r3);
        Object r7 = r3.getParent();
        if ((r7 instanceof View) == true) goto L19;
        r3 = null;
        goto L13
    L19:
        r3 = (View) r7;
        goto L13
    L16:
        return r6;
    L21:
        this.f45723d.addAll(r5);
        return null;
    }

    public HashSet<String> b() {
        return this.f45725f;
    }

    public boolean c(String r3) {
        return this.f45727h.contains(r3);
    }

    public void a() {
        this.f45720a.clear();
        this.f45721b.clear();
        this.f45722c.clear();
        this.f45723d.clear();
        this.f45724e.clear();
        this.f45725f.clear();
        this.f45726g.clear();
        this.f45729j = false;
        this.f45727h.clear();
    }

    private void a(com.iab.omid.library.inmobi.adsession.a r3) {
        Iterator<e> r4 = r3.f().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        a(r4.next(), r3);
        goto L4
    }

    private void a(e r4, com.iab.omid.library.inmobi.adsession.a r5) {
        View r3 = r4.c().get();
        if (r3 != null) goto L5;
        return;
    L5:
        C0202a r6 = this.f45721b.get(r3);
        if (r6 == null) goto L9;
        r6.a(r5.c());
        return;
    L9:
        this.f45721b.put(r3, new C0202a(r4, r5.c()));
    }
}

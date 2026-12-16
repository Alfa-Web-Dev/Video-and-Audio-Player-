package com.iab.omid.library.vungle.walking;

import android.view.View;
import com.iab.omid.library.vungle.internal.e;
import com.iab.omid.library.vungle.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f46153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0217a> f46154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f46155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f46156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f46157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f46158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f46159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f46160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f46161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f46162j;

    /* JADX INFO: renamed from: com.iab.omid.library.vungle.walking.a$a, reason: collision with other inner class name */
    public static class C0217a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f46163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f46164b;

        public C0217a(e r3, String r4) {
            this.f46164b = new ArrayList();
            this.f46163a = r3;
            a(r4);
        }

        public e a() {
            return this.f46163a;
        }

        public ArrayList<String> b() {
            return this.f46164b;
        }

        public void a(String r3) {
            this.f46164b.add(r3);
        }
    }

    public a() {
        this.f46153a = new HashMap();
        this.f46154b = new HashMap();
        this.f46155c = new HashMap();
        this.f46156d = new HashSet();
        this.f46157e = new HashSet();
        this.f46158f = new HashSet();
        this.f46159g = new HashMap();
        this.f46160h = new HashSet();
        this.f46161i = new WeakHashMap();
    }

    public View a(String r3) {
        return this.f46155c.get(r3);
    }

    public C0217a b(View r3) {
        C0217a r4 = this.f46154b.get(r3);
        if (r4 == null) goto L5;
        this.f46154b.remove(r3);
    L5:
        return r4;
    }

    public String c(View r3) {
        if (this.f46153a.size() != 0) goto L6;
        return null;
    L6:
        String r4 = this.f46153a.get(r3);
        if (r4 == null) goto L9;
        this.f46153a.remove(r3);
    L9:
        return r4;
    }

    public c d(View r3) {
        if (this.f46156d.contains(r3) == false) goto L7;
        return c.f46176a;
    L7:
        if (this.f46162j == false) goto L11;
        return c.f46177b;
    L11:
        return c.f46178c;
    }

    public void e() {
        com.iab.omid.library.vungle.internal.c r3 = com.iab.omid.library.vungle.internal.c.c();
        if (r3 == null) goto L21;
        Iterator<com.iab.omid.library.vungle.adsession.a> r4 = r3.a().iterator();
    L6:
        if (r4.hasNext() == false) goto L35;
        com.iab.omid.library.vungle.adsession.a r5 = r4.next();
        View r6 = r5.e();
        if (r5.h() == false) goto L6;
        String r7 = r5.c();
        if (r6 != null) goto L11;
        this.f46158f.add(r7);
        this.f46159g.put(r7, "noAdView");
        goto L6
    L11:
        boolean r8 = h.e(r6);
        if (r8 == false) goto L14;
        this.f46160h.add(r7);
    L14:
        String r9 = a(r6, r8);
        if (r9 == null) goto L16;
        if (r9 == "noWindowFocus") goto L6;
        this.f46158f.add(r7);
        this.f46155c.put(r7, r6);
        this.f46159g.put(r7, r9);
        goto L6
    L16:
        this.f46157e.add(r7);
        this.f46153a.put(r6, r7);
        a(r5);
        goto L6
    L35:
        return;
    }

    private Boolean a(View r3) {
        if (r3.hasWindowFocus() == false) goto L7;
        this.f46161i.remove(r3);
        return Boolean.FALSE;
    L7:
        if (this.f46161i.containsKey(r3) == true) goto L9;
        Map<View, Boolean> r4 = this.f46161i;
        Boolean r5 = Boolean.FALSE;
        r4.put(r3, r5);
        return r5;
    L9:
        return this.f46161i.get(r3);
    }

    public String b(String r3) {
        return this.f46159g.get(r3);
    }

    public HashSet<String> c() {
        return this.f46157e;
    }

    public void d() {
        this.f46162j = true;
    }

    public boolean e(View r3) {
        if (this.f46161i.containsKey(r3) == false) goto L6;
        this.f46161i.put(r3, Boolean.TRUE);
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
        this.f46156d.addAll(r5);
        return null;
    }

    public HashSet<String> b() {
        return this.f46158f;
    }

    public boolean c(String r3) {
        return this.f46160h.contains(r3);
    }

    public void a() {
        this.f46153a.clear();
        this.f46154b.clear();
        this.f46155c.clear();
        this.f46156d.clear();
        this.f46157e.clear();
        this.f46158f.clear();
        this.f46159g.clear();
        this.f46162j = false;
        this.f46160h.clear();
    }

    private void a(com.iab.omid.library.vungle.adsession.a r3) {
        Iterator<e> r4 = r3.f().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        a(r4.next(), r3);
        goto L4
    }

    private void a(e r4, com.iab.omid.library.vungle.adsession.a r5) {
        View r3 = r4.c().get();
        if (r3 != null) goto L5;
        return;
    L5:
        C0217a r6 = this.f46154b.get(r3);
        if (r6 == null) goto L9;
        r6.a(r5.c());
        return;
    L9:
        this.f46154b.put(r3, new C0217a(r4, r5.c()));
    }
}

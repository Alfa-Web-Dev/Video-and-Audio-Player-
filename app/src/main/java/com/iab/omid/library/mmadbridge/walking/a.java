package com.iab.omid.library.mmadbridge.walking;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.internal.e;
import com.iab.omid.library.mmadbridge.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f45855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0206a> f45856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f45857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f45858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f45859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f45860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f45861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashSet<String> f45862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<View, Boolean> f45863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f45864j;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.walking.a$a, reason: collision with other inner class name */
    public static class C0206a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f45865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f45866b;

        public C0206a(e r3, String r4) {
            this.f45866b = new ArrayList();
            this.f45865a = r3;
            a(r4);
        }

        public e a() {
            return this.f45865a;
        }

        public ArrayList<String> b() {
            return this.f45866b;
        }

        public void a(String r3) {
            this.f45866b.add(r3);
        }
    }

    public a() {
        this.f45855a = new HashMap();
        this.f45856b = new HashMap();
        this.f45857c = new HashMap();
        this.f45858d = new HashSet();
        this.f45859e = new HashSet();
        this.f45860f = new HashSet();
        this.f45861g = new HashMap();
        this.f45862h = new HashSet();
        this.f45863i = new WeakHashMap();
    }

    public View a(String r3) {
        return this.f45857c.get(r3);
    }

    public C0206a b(View r3) {
        C0206a r4 = this.f45856b.get(r3);
        if (r4 == null) goto L5;
        this.f45856b.remove(r3);
    L5:
        return r4;
    }

    public String c(View r3) {
        if (this.f45855a.size() != 0) goto L6;
        return null;
    L6:
        String r4 = this.f45855a.get(r3);
        if (r4 == null) goto L9;
        this.f45855a.remove(r3);
    L9:
        return r4;
    }

    public c d(View r3) {
        if (this.f45858d.contains(r3) == false) goto L7;
        return c.f45878a;
    L7:
        if (this.f45864j == false) goto L11;
        return c.f45879b;
    L11:
        return c.f45880c;
    }

    public void e() {
        com.iab.omid.library.mmadbridge.internal.c r3 = com.iab.omid.library.mmadbridge.internal.c.c();
        if (r3 == null) goto L21;
        Iterator<com.iab.omid.library.mmadbridge.adsession.a> r4 = r3.a().iterator();
    L6:
        if (r4.hasNext() == false) goto L35;
        com.iab.omid.library.mmadbridge.adsession.a r5 = r4.next();
        View r6 = r5.c();
        if (r5.f() == false) goto L6;
        String r7 = r5.getAdSessionId();
        if (r6 != null) goto L11;
        this.f45860f.add(r7);
        this.f45861g.put(r7, "noAdView");
        goto L6
    L11:
        boolean r8 = h.e(r6);
        if (r8 == false) goto L14;
        this.f45862h.add(r7);
    L14:
        String r9 = a(r6, r8);
        if (r9 == null) goto L16;
        if (r9 == "noWindowFocus") goto L6;
        this.f45860f.add(r7);
        this.f45857c.put(r7, r6);
        this.f45861g.put(r7, r9);
        goto L6
    L16:
        this.f45859e.add(r7);
        this.f45855a.put(r6, r7);
        a(r5);
        goto L6
    L35:
        return;
    }

    private Boolean a(View r3) {
        if (r3.hasWindowFocus() == false) goto L7;
        this.f45863i.remove(r3);
        return Boolean.FALSE;
    L7:
        if (this.f45863i.containsKey(r3) == true) goto L9;
        Map<View, Boolean> r4 = this.f45863i;
        Boolean r5 = Boolean.FALSE;
        r4.put(r3, r5);
        return r5;
    L9:
        return this.f45863i.get(r3);
    }

    public String b(String r3) {
        return this.f45861g.get(r3);
    }

    public HashSet<String> c() {
        return this.f45859e;
    }

    public void d() {
        this.f45864j = true;
    }

    public boolean e(View r3) {
        if (this.f45863i.containsKey(r3) == false) goto L6;
        this.f45863i.put(r3, Boolean.TRUE);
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
        this.f45858d.addAll(r5);
        return null;
    }

    public HashSet<String> b() {
        return this.f45860f;
    }

    @VisibleForTesting
    public boolean c(String r3) {
        return this.f45862h.contains(r3);
    }

    public void a() {
        this.f45855a.clear();
        this.f45856b.clear();
        this.f45857c.clear();
        this.f45858d.clear();
        this.f45859e.clear();
        this.f45860f.clear();
        this.f45861g.clear();
        this.f45864j = false;
        this.f45862h.clear();
    }

    private void a(com.iab.omid.library.mmadbridge.adsession.a r3) {
        Iterator<e> r4 = r3.d().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        a(r4.next(), r3);
        goto L4
    }

    private void a(e r4, com.iab.omid.library.mmadbridge.adsession.a r5) {
        View r3 = r4.c().get();
        if (r3 != null) goto L5;
        return;
    L5:
        C0206a r6 = this.f45856b.get(r3);
        if (r6 == null) goto L9;
        r6.a(r5.getAdSessionId());
        return;
    L9:
        this.f45856b.put(r3, new C0206a(r4, r5.getAdSessionId()));
    }
}

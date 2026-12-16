package com.iab.omid.library.unity3d.walking;

import android.view.View;
import com.iab.omid.library.unity3d.internal.e;
import com.iab.omid.library.unity3d.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<View, String> f45984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<View, C0210a> f45985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, View> f45986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<View> f45987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashSet<String> f45988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashSet<String> f45989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<String, String> f45990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<View, Boolean> f45991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45992i;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.walking.a$a, reason: collision with other inner class name */
    public static class C0210a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f45993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<String> f45994b;

        public C0210a(e r3, String r4) {
            this.f45994b = new ArrayList();
            this.f45993a = r3;
            a(r4);
        }

        public e a() {
            return this.f45993a;
        }

        public ArrayList<String> b() {
            return this.f45994b;
        }

        public void a(String r3) {
            this.f45994b.add(r3);
        }
    }

    public a() {
        this.f45984a = new HashMap();
        this.f45985b = new HashMap();
        this.f45986c = new HashMap();
        this.f45987d = new HashSet();
        this.f45988e = new HashSet();
        this.f45989f = new HashSet();
        this.f45990g = new HashMap();
        this.f45991h = new WeakHashMap();
    }

    private Boolean b(View r3) {
        if (r3.hasWindowFocus() == false) goto L7;
        this.f45991h.remove(r3);
        return Boolean.FALSE;
    L7:
        if (this.f45991h.containsKey(r3) == true) goto L9;
        Map<View, Boolean> r4 = this.f45991h;
        Boolean r5 = Boolean.FALSE;
        r4.put(r3, r5);
        return r5;
    L9:
        return this.f45991h.get(r3);
    }

    public View a(String r3) {
        return this.f45986c.get(r3);
    }

    public C0210a c(View r3) {
        C0210a r4 = this.f45985b.get(r3);
        if (r4 == null) goto L5;
        this.f45985b.remove(r3);
    L5:
        return r4;
    }

    public String d(View r3) {
        if (this.f45984a.size() != 0) goto L6;
        return null;
    L6:
        String r4 = this.f45984a.get(r3);
        if (r4 == null) goto L9;
        this.f45984a.remove(r3);
    L9:
        return r4;
    }

    public c e(View r3) {
        if (this.f45987d.contains(r3) == false) goto L7;
        return c.f46006a;
    L7:
        if (this.f45992i == false) goto L11;
        return c.f46007b;
    L11:
        return c.f46008c;
    }

    public boolean f(View r3) {
        if (this.f45991h.containsKey(r3) == false) goto L6;
        this.f45991h.put(r3, Boolean.TRUE);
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
        this.f45987d.addAll(r3);
        return null;
    }

    public String b(String r3) {
        return this.f45990g.get(r3);
    }

    public HashSet<String> c() {
        return this.f45988e;
    }

    public void d() {
        this.f45992i = true;
    }

    public void e() {
        com.iab.omid.library.unity3d.internal.c r3 = com.iab.omid.library.unity3d.internal.c.c();
        if (r3 == null) goto L18;
        Iterator<com.iab.omid.library.unity3d.adsession.a> r4 = r3.a().iterator();
    L6:
        if (r4.hasNext() == false) goto L32;
        com.iab.omid.library.unity3d.adsession.a r5 = r4.next();
        View r6 = r5.c();
        if (r5.f() == false) goto L6;
        String r7 = r5.getAdSessionId();
        if (r6 != null) goto L11;
        this.f45989f.add(r7);
        this.f45990g.put(r7, "noAdView");
        goto L6
    L11:
        String r8 = a(r6);
        if (r8 == null) goto L13;
        if (r8 == "noWindowFocus") goto L6;
        this.f45989f.add(r7);
        this.f45986c.put(r7, r6);
        this.f45990g.put(r7, r8);
        goto L6
    L13:
        this.f45988e.add(r7);
        this.f45984a.put(r6, r7);
        a(r5);
        goto L6
    L32:
        return;
    }

    public void a() {
        this.f45984a.clear();
        this.f45985b.clear();
        this.f45986c.clear();
        this.f45987d.clear();
        this.f45988e.clear();
        this.f45989f.clear();
        this.f45990g.clear();
        this.f45992i = false;
    }

    public HashSet<String> b() {
        return this.f45989f;
    }

    private void a(com.iab.omid.library.unity3d.adsession.a r3) {
        Iterator<e> r4 = r3.d().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        a(r4.next(), r3);
        goto L4
    }

    private void a(e r4, com.iab.omid.library.unity3d.adsession.a r5) {
        View r3 = r4.c().get();
        if (r3 != null) goto L5;
        return;
    L5:
        C0210a r6 = this.f45985b.get(r3);
        if (r6 == null) goto L9;
        r6.a(r5.getAdSessionId());
        return;
    L9:
        this.f45985b.put(r3, new C0210a(r4, r5.getAdSessionId()));
    }
}

package com.bumptech.glide.manager;

import android.util.Log;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class RequestTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f25347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f25348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25349c;

    public RequestTracker() {
        this.f25347a = Collections.newSetFromMap(new WeakHashMap());
        this.f25348b = new HashSet();
    }

    public boolean a(Request r4) {
        boolean r3 = true;
        if (r4 != null) goto L5;
        return true;
    L5:
        boolean r5 = this.f25347a.remove(r4);
        if (this.f25348b.remove(r4) == true) goto L10;
        if (r5 == true) goto L10;
        r3 = false;
    L10:
        if (r3 == false) goto L12;
        r4.clear();
    L12:
        return r3;
    }

    public void b() {
        Iterator r3 = Util.k(this.f25347a).iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        a((Request) r3.next());
        goto L4
    L6:
        this.f25348b.clear();
    }

    public void c() {
        this.f25349c = true;
        Iterator r3 = Util.k(this.f25347a).iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Request r4 = (Request) r3.next();
        if (r4.isRunning() == true) goto L9;
        if (r4.isComplete() == false) goto L4;
    L9:
        r4.clear();
        this.f25348b.add(r4);
        goto L4
    }

    public void d() {
        this.f25349c = true;
        Iterator r3 = Util.k(this.f25347a).iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        Request r4 = (Request) r3.next();
        if (r4.isRunning() == false) goto L4;
        r4.pause();
        this.f25348b.add(r4);
        goto L4
    }

    public void e() {
        Iterator r3 = Util.k(this.f25347a).iterator();
    L4:
        if (r3.hasNext() == false) goto L13;
        Request r4 = (Request) r3.next();
        if (r4.isComplete() == true) goto L4;
        if (r4.e() == true) goto L4;
        r4.clear();
        if (this.f25349c == false) goto L11;
        this.f25348b.add(r4);
        goto L4
    L11:
        r4.h();
        goto L4
    }

    public void f() {
        this.f25349c = false;
        Iterator r3 = Util.k(this.f25347a).iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Request r4 = (Request) r3.next();
        if (r4.isComplete() == true) goto L4;
        if (r4.isRunning() == true) goto L4;
        r4.h();
        goto L4
    L10:
        this.f25348b.clear();
    }

    public void g(Request r3) {
        this.f25347a.add(r3);
        if (this.f25349c == true) goto L6;
        r3.h();
        return;
    L6:
        r3.clear();
        if (Log.isLoggable("RequestTracker", 2) == false) goto L9;
        Log.v("RequestTracker", "Paused, delaying request");
    L9:
        this.f25348b.add(r3);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f25347a.size() + ", isPaused=" + this.f25349c + "}";
    }
}
